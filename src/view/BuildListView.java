package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import model.*;
import model.base.Build;
import service.*;
import util.ErrorHandler;

public class BuildListView extends JFrame {
  final KillerBuildService killerBuildService;
  final SurvivorBuildService survivorBuildService;
  final KillerService killerService;
  final SurvivorService survivorService;
  final ItemService itemService;

  private boolean loadFailed = false;

  @Override
  public void setVisible(boolean visible) {
    if (visible && loadFailed) {
      return;
    }
    super.setVisible(visible);
  }

  private final JComboBox<String> cmbType = new JComboBox<>(new String[] { "Killer", "Survivor" });
  private final DefaultTableModel tableModel = new DefaultTableModel(
      new Object[] { "ID", "Título", "Personagem" }, 0) {
    @Override
    public boolean isCellEditable(int row, int column) {
      return false;
    }
  };
  private final JTable table = new JTable(tableModel);

  public BuildListView(KillerBuildService killerBuildService, SurvivorBuildService survivorBuildService,
      KillerService killerService, SurvivorService survivorService, ItemService itemService) {
    super("Builds");
    this.killerBuildService = killerBuildService;
    this.survivorBuildService = survivorBuildService;
    this.killerService = killerService;
    this.survivorService = survivorService;
    this.itemService = itemService;

    table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    table.addMouseListener(new java.awt.event.MouseAdapter() {
      @Override
      public void mouseClicked(java.awt.event.MouseEvent e) {
        if (e.getClickCount() == 2) openDetails();
      }
    });
    cmbType.addActionListener(e -> refresh());

    JPanel top = new JPanel();
    top.add(new JLabel("Tipo:"));
    top.add(cmbType);

    JButton btnNew = new JButton("Nova Build");
    btnNew.addActionListener(e -> new BuildFormView(this, null, isSurvivor(), this::refresh).setVisible(true));
    JButton btnDetails = new JButton("Ver Detalhes");
    btnDetails.addActionListener(e -> openDetails());
    JButton btnRefresh = new JButton("Atualizar");
    btnRefresh.addActionListener(e -> refresh());
    JButton btnClose = new JButton("Fechar");
    btnClose.addActionListener(e -> dispose());

    JPanel buttons = new JPanel();
    buttons.add(btnNew);
    buttons.add(btnDetails);
    buttons.add(btnRefresh);
    buttons.add(btnClose);

    add(top, BorderLayout.NORTH);
    add(new JScrollPane(table), BorderLayout.CENTER);
    add(buttons, BorderLayout.SOUTH);
    setSize(700, 400);
    setLocationRelativeTo(null);
    refresh();
  }

  private boolean isSurvivor() {
    return cmbType.getSelectedIndex() == 1;
  }

  public void refresh() {
    try {
      tableModel.setRowCount(0);
      if (isSurvivor()) {
        for (SurvivorBuild b : survivorBuildService.listAll()) {
          Survivor s = survivorService.findById(b.getSurvivorId());
          addRow(b, s == null ? "-" : s.getName());
        }
      } else {
        for (KillerBuild b : killerBuildService.listAll()) {
          Killer k = killerService.findById(b.getKillerId());
          addRow(b, k == null ? "-" : k.getName());
        }
      }
    } catch (Exception ex) {
      loadFailed = true;
      showError(ErrorHandler.handle(ex));
    }
  }

  private void addRow(Build build, String owner) {
    tableModel.addRow(new Object[] { build.getId(), build.getTitle(), owner });
  }

  private void openDetails() {
    try {
      int row = table.getSelectedRow();
      if (row < 0) {
        JOptionPane.showMessageDialog(this, "Select a build from the list.",
            "Warning", JOptionPane.WARNING_MESSAGE);
        return;
      }
      int id = (Integer) tableModel.getValueAt(row, 0);
      Build build = isSurvivor() ? survivorBuildService.findById(id) : killerBuildService.findById(id);
      if (build != null) new BuildDetailView(this, build).setVisible(true);
    } catch (Exception ex) {
      loadFailed = true;
      showError(ErrorHandler.handle(ex));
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
