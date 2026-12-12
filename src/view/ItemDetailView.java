package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.stream.Collectors;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import model.Item;
import model.ItemAddon;
import service.ItemService;
import util.ErrorHandler;

public class ItemDetailView extends JFrame {
  private final ItemService itemService;
  private final ItemListView listView;
  private Item item;

  private final JLabel lblId = new JLabel();
  private final JLabel lblName = new JLabel();
  private final JLabel lblDescription = new JLabel();
  private final JLabel lblCharges = new JLabel();
  private final JLabel lblRarity = new JLabel();
  private final JLabel lblAddons = new JLabel();

  public ItemDetailView(ItemService itemService, Item item, ItemListView listView) {
    super("Item Details");

    this.itemService = itemService;
    this.item = item;
    this.listView = listView;

    JPanel fieldsPanel = new JPanel(new GridLayout(0, 2, 10, 5));
    addRow(fieldsPanel, "ID:", lblId);
    addRow(fieldsPanel, "Name:", lblName);
    addRow(fieldsPanel, "Description:", lblDescription);
    addRow(fieldsPanel, "Charges:", lblCharges);
    addRow(fieldsPanel, "Rarity:", lblRarity);
    addRow(fieldsPanel, "Addons:", lblAddons);

    JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

    JButton btnEdit = new JButton("Edit");
    btnEdit.addActionListener(e -> openEditForm());

    JButton btnDelete = new JButton("Delete");
    btnDelete.addActionListener(e -> deleteItem());

    JButton btnBack = new JButton("Back");
    btnBack.addActionListener(e -> dispose());

    buttonsPanel.add(btnEdit);
    buttonsPanel.add(btnDelete);
    buttonsPanel.add(btnBack);

    setLayout(new BorderLayout());
    add(fieldsPanel, BorderLayout.CENTER);
    add(buttonsPanel, BorderLayout.SOUTH);

    setSize(600, 350);
    setLocationRelativeTo(null);

    refreshDetails();
  }

  private void addRow(JPanel panel, String label, JLabel valueLabel) {
    panel.add(new JLabel(label));
    panel.add(valueLabel);
  }

  public void refreshDetails() {
    try {
      Item fresh = itemService.findById(item.getId());
      if (fresh != null) {
        item = fresh;
      }

      lblId.setText(String.valueOf(item.getId()));
      lblName.setText(item.getName());
      lblDescription.setText(item.getDescription());
      lblCharges.setText(String.valueOf(item.getCharges()));
      lblRarity.setText(String.valueOf(item.getRarity()));

      String addons = item.getAddons().stream()
          .map(ItemAddon::getName)
          .collect(Collectors.joining(", "));
      lblAddons.setText(addons.isEmpty() ? "-" : addons);
    } catch (Exception ex) {
      showError(ErrorHandler.handle(ex));
    }
  }

  private void openEditForm() {
    new ItemFormView(itemService, item, () -> {
      refreshDetails();
      listView.refresh();
    }).setVisible(true);
  }

  private void deleteItem() {
    int confirm = JOptionPane.showConfirmDialog(
        this,
        "Do you really want to delete the item \"" + item.getName() + "\"?",
        "Confirm deletion",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE);

    if (confirm != JOptionPane.YES_OPTION) {
      return;
    }

    try {
      boolean deleted = itemService.delete(item.getId());
      if (deleted) {
        JOptionPane.showMessageDialog(
            this,
            "Item deleted successfully!",
            "Success",
            JOptionPane.INFORMATION_MESSAGE);
        listView.refresh();
        dispose();
      } else {
        JOptionPane.showMessageDialog(
            this,
            "Could not delete the item.",
            "Error",
            JOptionPane.ERROR_MESSAGE);
      }
    } catch (Exception ex) {
      JOptionPane.showMessageDialog(
          this,
          ErrorHandler.handle(ex),
          "Error",
          JOptionPane.ERROR_MESSAGE);
    }
  }

  private void showError(String message) {
    JOptionPane.showMessageDialog(
        this,
        message,
        "Error",
        JOptionPane.ERROR_MESSAGE);
  }
}
