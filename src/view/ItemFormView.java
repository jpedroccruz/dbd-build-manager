package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import model.Item;
import model.enums.Rarity;
import service.ItemService;
import util.exceptions.BusinessException;

public class ItemFormView extends JFrame {
  private final ItemService itemService;
  private final Item editingItem;
  private final Runnable onSuccess;

  private final JTextField txtName = new JTextField();
  private final JTextArea txtDescription = new JTextArea(3, 20);
  private final JTextField txtCharges = new JTextField();
  private final JComboBox<Rarity> cmbRarity = new JComboBox<>(Rarity.values());

  public ItemFormView(ItemService itemService, Item item, Runnable onSuccess) {
    super(item == null ? "New Item" : "Edit Item");

    this.itemService = itemService;
    this.editingItem = item;
    this.onSuccess = onSuccess;

    JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 5));
    formPanel.add(new JLabel("Name:"));
    formPanel.add(txtName);
    formPanel.add(new JLabel("Description:"));
    formPanel.add(new JScrollPane(txtDescription));
    formPanel.add(new JLabel("Charges:"));
    formPanel.add(txtCharges);
    formPanel.add(new JLabel("Rarity:"));
    formPanel.add(cmbRarity);

    JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

    JButton btnSave = new JButton("Save");
    btnSave.addActionListener(e -> save());

    JButton btnCancel = new JButton("Cancel");
    btnCancel.addActionListener(e -> dispose());

    buttonsPanel.add(btnSave);
    buttonsPanel.add(btnCancel);

    setLayout(new BorderLayout());
    add(formPanel, BorderLayout.CENTER);
    add(buttonsPanel, BorderLayout.SOUTH);

    setSize(500, 350);
    setLocationRelativeTo(null);

    if (editingItem != null) {
      fillForm(editingItem);
    }
  }

  private void fillForm(Item item) {
    txtName.setText(item.getName());
    txtDescription.setText(item.getDescription());
    txtCharges.setText(String.valueOf(item.getCharges()));
    cmbRarity.setSelectedItem(item.getRarity());
  }

  private void save() {
    try {
      String name = txtName.getText();
      String description = txtDescription.getText();
      int charges = Integer.parseInt(txtCharges.getText().trim());
      Rarity rarity = (Rarity) cmbRarity.getSelectedItem();

      boolean saved;
      if (editingItem != null) {
        Item item = new Item(
            editingItem.getId(),
            name, description, charges, rarity,
            editingItem.getAddons());
        saved = itemService.update(item);
        if (!saved) {
          showError("Could not update the item.");
          return;
        }
      } else {
        Item item = new Item(
            name, description, charges, rarity,
            new ArrayList<>());
        saved = itemService.create(item);
        if (!saved) {
          showError("Could not create the item.");
          return;
        }
      }

      JOptionPane.showMessageDialog(
          this,
          "Item saved successfully!",
          "Success",
          JOptionPane.INFORMATION_MESSAGE);

      if (onSuccess != null) {
        onSuccess.run();
      }
      dispose();

    } catch (NumberFormatException ex) {
      showError("Charges must be a valid number.");
    } catch (BusinessException ex) {
      showError(ex.getMessage());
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
