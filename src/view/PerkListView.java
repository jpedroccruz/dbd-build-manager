package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import java.util.Map;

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

import model.Killer;
import model.KillerPerk;
import model.Survivor;
import model.SurvivorPerk;
import service.KillerPerkService;
import service.KillerService;
import service.SurvivorPerkService;
import service.SurvivorService;
import util.ErrorHandler;

public class PerkListView extends JFrame {
  private final KillerPerkService killerPerkService;
  private final SurvivorPerkService survivorPerkService;
  private final KillerService killerService;
  private final SurvivorService survivorService;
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

  public PerkListView(KillerPerkService killerPerkService, SurvivorPerkService survivorPerkService,
      KillerService killerService, SurvivorService survivorService) {
    super("Perks");

    this.killerPerkService = killerPerkService;
    this.survivorPerkService = survivorPerkService;
    this.killerService = killerService;
    this.survivorService = survivorService;

    tableModel = new DefaultTableModel(
        new Object[] { "ID", "Nome", "Killer" }, 0) {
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

    // Seletor de tipo no topo: diferencia perk de killer e de survivor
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

    JButton btnNew = new JButton("Novo Perk");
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
      table.getColumnModel().getColumn(2).setHeaderValue(killerMode ? "Killer" : "Survivor");
      table.getTableHeader().repaint();

      if (killerMode) {
        Map<Integer, String> owners = new HashMap<>();
        for (Killer killer : killerService.listAll()) {
          owners.put(killer.getId(), killer.getName());
        }
        for (KillerPerk perk : killerPerkService.listAll()) {
          tableModel.addRow(new Object[] {
              perk.getId(),
              perk.getName(),
              perk.getKillerId() == null ? "Nenhum" : owners.getOrDefault(perk.getKillerId(), "-")
          });
        }
      } else {
        Map<Integer, String> owners = new HashMap<>();
        for (Survivor survivor : survivorService.listAll()) {
          owners.put(survivor.getId(), survivor.getName());
        }
        for (SurvivorPerk perk : survivorPerkService.listAll()) {
          tableModel.addRow(new Object[] {
              perk.getId(),
              perk.getName(),
              perk.getSurvivorId() == null ? "Nenhum" : owners.getOrDefault(perk.getSurvivorId(), "-")
          });
        }
      }
    } catch (Exception ex) {
      loadFailed = true;
      showError(ErrorHandler.handle(ex));
    }
  }

  private int getSelectedPerkId() {
    int row = table.getSelectedRow();
    if (row < 0) {
      JOptionPane.showMessageDialog(
          this,
          "Select a perk from the list.",
          "Warning",
          JOptionPane.WARNING_MESSAGE);
      return -1;
    }

    return (Integer) tableModel.getValueAt(row, 0);
  }

  private void openCreateForm() {
    new PerkFormView(killerPerkService, survivorPerkService, killerService, survivorService,
        killerMode, 0, () -> refresh()).setVisible(true);
  }

  private void openDetails() {
    int perkId = getSelectedPerkId();
    if (perkId > 0) {
      new PerkDetailView(killerPerkService, survivorPerkService, killerService, survivorService,
          killerMode, perkId, this).setVisible(true);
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
