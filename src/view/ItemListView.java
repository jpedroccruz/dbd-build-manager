package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import model.Item;
import service.ItemService;
import util.ErrorHandler;

public class ItemListView extends JFrame {
  private final ItemService itemService;
  private final DefaultTableModel tableModel;
  private final JTable table;

  private boolean loadFailed = false;

  @Override
  public void setVisible(boolean visible) {
    if (visible && loadFailed) {
      return;
    }
    super.setVisible(visible);
  }

  public ItemListView(ItemService itemService) {
    super("Items");

    this.itemService = itemService;

    tableModel = new DefaultTableModel(
        new Object[] { "ID", "Name", "Charges", "Rarity" }, 0) {
      @Override
      public boolean isCellEditable(int row, int column) {
        return false;
      }
    };

    table = new JTable(tableModel);
    table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    table.addMouseListener(new MouseAdapter() {
      @Override
      public void mouseClicked(MouseEvent e) {
        if (e.getClickCount() == 2) {
          openDetails();
        }
      }
    });

    JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

    JButton btnNew = new JButton("New Item");
    btnNew.addActionListener(e -> openCreateForm());

    JButton btnDetails = new JButton("View Details");
    btnDetails.addActionListener(e -> openDetails());

    JButton btnRefresh = new JButton("Refresh");
    btnRefresh.addActionListener(e -> refresh());

    JButton btnClose = new JButton("Close");
    btnClose.addActionListener(e -> dispose());

    buttonsPanel.add(btnNew);
    buttonsPanel.add(btnDetails);
    buttonsPanel.add(btnRefresh);
    buttonsPanel.add(btnClose);

    setLayout(new BorderLayout());
    add(new JScrollPane(table), BorderLayout.CENTER);
    add(buttonsPanel, BorderLayout.SOUTH);

    setSize(700, 400);
    setLocationRelativeTo(null);

    refresh();
  }

  public void refresh() {
    try {
      tableModel.setRowCount(0);

      ArrayList<Item> items = itemService.listAll();
      for (Item item : items) {
        tableModel.addRow(new Object[] {
            item.getId(),
            item.getName(),
            item.getCharges(),
            item.getRarity()
        });
      }
    } catch (Exception ex) {
      loadFailed = true;
      showError(ErrorHandler.handle(ex));
    }
  }

  private Item getSelectedItem() {
    try {
      int row = table.getSelectedRow();
      if (row < 0) {
        JOptionPane.showMessageDialog(
            this,
            "Select an item from the list.",
            "Warning",
            JOptionPane.WARNING_MESSAGE);
        return null;
      }

      int id = (Integer) tableModel.getValueAt(row, 0);
      return itemService.findById(id);
    } catch (Exception ex) {
      loadFailed = true;
      showError(ErrorHandler.handle(ex));
      return null;
    }
  }

  private void openCreateForm() {
    new ItemFormView(itemService, null, () -> refresh()).setVisible(true);
  }

  private void openDetails() {
    Item item = getSelectedItem();
    if (item != null) {
      new ItemDetailView(itemService, item, this).setVisible(true);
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
