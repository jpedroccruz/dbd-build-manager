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

import model.Survivor;
import service.SurvivorService;
import util.ErrorHandler;

public class SurvivorListView extends JFrame {
  private final SurvivorService survivorService;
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

  public SurvivorListView(SurvivorService survivorService) {
    super("Survivors");

    this.survivorService = survivorService;

    tableModel = new DefaultTableModel(
        new Object[] { "ID", "Nome", "Capítulo", "DLC" }, 0) {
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

    JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

    JButton btnNew = new JButton("Novo Survivor");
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
    add(new JScrollPane(table), BorderLayout.CENTER);
    add(buttonsPanel, BorderLayout.SOUTH);

    setSize(700, 400);
    setLocationRelativeTo(null);

    refresh();
  }

  public void refresh() {
    try {
      tableModel.setRowCount(0);

      ArrayList<Survivor> survivors = survivorService.listAll();
      for (Survivor survivor : survivors) {
        tableModel.addRow(new Object[] {
            survivor.getId(),
            survivor.getName(),
            survivor.getChapter(),
            survivor.isDLCCharacter() ? "Sim" : "Não"
        });
      }
    } catch (Exception ex) {
      loadFailed = true;
      showError(ErrorHandler.handle(ex));
    }
  }

  private Survivor getSelectedSurvivor() {
    try {
      int row = table.getSelectedRow();
      if (row < 0) {
        JOptionPane.showMessageDialog(
            this,
            "Select a survivor from the list.",
            "Warning",
            JOptionPane.WARNING_MESSAGE);
        return null;
      }

      int id = (Integer) tableModel.getValueAt(row, 0);
      return survivorService.findById(id);
    } catch (Exception ex) {
      loadFailed = true;
      showError(ErrorHandler.handle(ex));
      return null;
    }
  }

  private void openCreateForm() {
    new SurvivorFormView(survivorService, null, () -> refresh()).setVisible(true);
  }

  private void openDetails() {
    Survivor survivor = getSelectedSurvivor();
    if (survivor != null) {
      new SurvivorDetailView(survivorService, survivor, this).setVisible(true);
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
