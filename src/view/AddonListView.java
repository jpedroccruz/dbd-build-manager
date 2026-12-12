package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import model.Item;
import model.ItemAddon;
import model.Power;
import model.PowerAddon;
import service.ItemAddonService;
import service.ItemService;
import service.PowerAddonService;
import service.PowerService;
import util.ErrorHandler;

public class AddonListView extends JFrame {
  private final PowerAddonService powerAddonService;
  private final ItemAddonService itemAddonService;
  private final PowerService powerService;
  private final ItemService itemService;
  private final DefaultTableModel tableModel;
  private final JTable table;
  private boolean killerMode = true;

  private boolean loadFailed = false;

  @Override
  public void setVisible(boolean visible) {
    if (visible && loadFailed) {
      return;
    }
    super.setVisible(visible);
  }

  public AddonListView(PowerAddonService powerAddonService, ItemAddonService itemAddonService,
      PowerService powerService, ItemService itemService) {
    super("Addons");

    this.powerAddonService = powerAddonService;
    this.itemAddonService = itemAddonService;
    this.powerService = powerService;
    this.itemService = itemService;

    tableModel = new DefaultTableModel(
        new Object[] { "ID", "Nome", "Raridade", "Power" }, 0) {
      @Override
      public boolean isCellEditable(int row, int column) {
        return false;
      }
    };

    table = new JTable(tableModel);
    table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    // Duplo clique abre os detalhes
    table.addMouseListener(new MouseAdapter() {
      @Override
      public void mouseClicked(MouseEvent e) {
        if (e.getClickCount() == 2) {
          openDetails();
        }
      }
    });

    // Seletor de tipo no topo: diferencia addon de killer (power) e de survivor (item)
    JRadioButton rbKiller = new JRadioButton("Killer", true);
    JRadioButton rbSurvivor = new JRadioButton("Survivor");
    ButtonGroup typeGroup = new ButtonGroup();
    typeGroup.add(rbKiller);
    typeGroup.add(rbSurvivor);
    rbKiller.addActionListener(e -> {
      killerMode = true;
      refresh();
    });
    rbSurvivor.addActionListener(e -> {
      killerMode = false;
      refresh();
    });

    JPanel typePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
    typePanel.add(new JLabel("Tipo:"));
    typePanel.add(rbKiller);
    typePanel.add(rbSurvivor);

    JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

    JButton btnNew = new JButton("Novo Addon");
    btnNew.addActionListener(e -> openCreateForm());

    JButton btnDetails = new JButton("Ver Detalhes");
    btnDetails.addActionListener(e -> openDetails());

    JButton btnRefresh = new JButton("Atualizar");
    btnRefresh.addActionListener(e -> refresh());

    JButton btnClose = new JButton("Fechar");
    btnClose.addActionListener(e -> dispose());

    buttonsPanel.add(btnNew);
    buttonsPanel.add(btnDetails);
    buttonsPanel.add(btnRefresh);
    buttonsPanel.add(btnClose);

    setLayout(new BorderLayout());
    add(typePanel, BorderLayout.NORTH);
    add(new JScrollPane(table), BorderLayout.CENTER);
    add(buttonsPanel, BorderLayout.SOUTH);

    setSize(700, 400);
    setLocationRelativeTo(null);

    refresh();
  }

  public void refresh() {
    try {
      tableModel.setRowCount(0);
      table.getColumnModel().getColumn(3).setHeaderValue(killerMode ? "Power" : "Items");
      table.getTableHeader().repaint();

      if (killerMode) {
        Map<Integer, String> owners = new HashMap<>();
        for (Power power : powerService.listAll()) {
          owners.put(power.getId(), power.getName());
        }
        for (PowerAddon addon : powerAddonService.listAll()) {
          tableModel.addRow(new Object[] {
              addon.getId(),
              addon.getName(),
              addon.getRarity(),
              owners.getOrDefault(addon.getPowerId(), "-")
          });
        }
      } else {
        Map<Integer, String> owners = new HashMap<>();
        for (Item item : itemService.listAll()) {
          owners.put(item.getId(), item.getName());
        }
        for (ItemAddon addon : itemAddonService.listAll()) {
          ArrayList<Integer> itemIds = itemAddonService.listItemIdsByAddonId(addon.getId());
          String ownerNames = itemIds.isEmpty()
              ? "Nenhum"
              : itemIds.stream()
                  .map(id -> owners.getOrDefault(id, "-"))
                  .collect(Collectors.joining(", "));
          tableModel.addRow(new Object[] {
              addon.getId(),
              addon.getName(),
              addon.getRarity(),
              ownerNames
          });
        }
      }
    } catch (Exception ex) {
      loadFailed = true;
      showError(ErrorHandler.handle(ex));
    }
  }

  private int getSelectedAddonId() {
    int row = table.getSelectedRow();
    if (row < 0) {
      JOptionPane.showMessageDialog(
          this,
          "Select an addon from the list.",
          "Warning",
          JOptionPane.WARNING_MESSAGE);
      return -1;
    }

    return (Integer) tableModel.getValueAt(row, 0);
  }

  private void openCreateForm() {
    new AddonFormView(powerAddonService, itemAddonService, powerService, itemService,
        killerMode, 0, () -> refresh()).setVisible(true);
  }

  private void openDetails() {
    int addonId = getSelectedAddonId();
    if (addonId > 0) {
      new AddonDetailView(powerAddonService, itemAddonService, powerService, itemService,
          killerMode, addonId, this).setVisible(true);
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
