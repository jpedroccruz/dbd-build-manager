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

import model.Killer;
import model.KillerPerk;
import service.KillerService;
import util.ErrorHandler;

public class KillerDetailView extends JFrame {
  private final KillerService killerService;
  private final KillerListView listView;
  private Killer killer;

  private final JLabel lblId = new JLabel();
  private final JLabel lblName = new JLabel();
  private final JLabel lblDescription = new JLabel();
  private final JLabel lblLore = new JLabel();
  private final JLabel lblChapter = new JLabel();
  private final JLabel lblDlc = new JLabel();
  private final JLabel lblDifficulty = new JLabel();
  private final JLabel lblSpeed = new JLabel();
  private final JLabel lblPowerName = new JLabel();
  private final JLabel lblPowerDescription = new JLabel();
  private final JLabel lblPowerCooldown = new JLabel();
  private final JLabel lblPerks = new JLabel();

  public KillerDetailView(KillerService killerService, Killer killer, KillerListView listView) {
    super("Detalhes do Killer");

    this.killerService = killerService;
    this.killer = killer;
    this.listView = listView;

    JPanel fieldsPanel = new JPanel(new GridLayout(0, 2, 10, 5));
    addRow(fieldsPanel, "ID:", lblId);
    addRow(fieldsPanel, "Nome:", lblName);
    addRow(fieldsPanel, "Descrição:", lblDescription);
    addRow(fieldsPanel, "Lore:", lblLore);
    addRow(fieldsPanel, "Capítulo:", lblChapter);
    addRow(fieldsPanel, "DLC:", lblDlc);
    addRow(fieldsPanel, "Dificuldade:", lblDifficulty);
    addRow(fieldsPanel, "Velocidade:", lblSpeed);
    addRow(fieldsPanel, "Power:", lblPowerName);
    addRow(fieldsPanel, "Descrição do Power:", lblPowerDescription);
    addRow(fieldsPanel, "Cooldown do Power:", lblPowerCooldown);
    addRow(fieldsPanel, "Perks:", lblPerks);

    JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

    JButton btnEdit = new JButton("Editar");
    btnEdit.addActionListener(e -> openEditForm());

    JButton btnDelete = new JButton("Excluir");
    btnDelete.addActionListener(e -> deleteKiller());

    JButton btnBack = new JButton("Voltar");
    btnBack.addActionListener(e -> dispose());

    buttonsPanel.add(btnEdit);
    buttonsPanel.add(btnDelete);
    buttonsPanel.add(btnBack);

    setLayout(new BorderLayout());
    add(fieldsPanel, BorderLayout.CENTER);
    add(buttonsPanel, BorderLayout.SOUTH);

    setSize(600, 450);
    setLocationRelativeTo(null);

    refreshDetails();
  }

  private void addRow(JPanel panel, String label, JLabel valueLabel) {
    panel.add(new JLabel(label));
    panel.add(valueLabel);
  }

  public void refreshDetails() {
    try {
      Killer fresh = killerService.findById(killer.getId());
      if (fresh != null) {
        killer = fresh;
      }

      lblId.setText(String.valueOf(killer.getId()));
      lblName.setText(killer.getName());
      lblDescription.setText(killer.getDescription());
      lblLore.setText(killer.getLore());
      lblChapter.setText(killer.getChapter());
      lblDlc.setText(killer.isDLCCharacter() ? "Sim" : "Não");
      lblDifficulty.setText(String.valueOf(killer.getDifficulty()));
      lblSpeed.setText(String.valueOf(killer.getSpeed()));

      if (killer.getPower() != null) {
        lblPowerName.setText(killer.getPower().getName());
        lblPowerDescription.setText(killer.getPower().getDescription());
        lblPowerCooldown.setText(
            killer.getPower().getCooldown() == null
                ? "-"
                : String.valueOf(killer.getPower().getCooldown()));
      } else {
        lblPowerName.setText("-");
        lblPowerDescription.setText("-");
        lblPowerCooldown.setText("-");
      }

      String perks = killer.getPerks().stream()
          .map(KillerPerk::getName)
          .collect(Collectors.joining(", "));
      lblPerks.setText(perks.isEmpty() ? "-" : perks);
    } catch (Exception ex) {
      showError(ErrorHandler.handle(ex));
    }
  }

  private void openEditForm() {
    new KillerFormView(killerService, killer, () -> {
      refreshDetails();
      listView.refresh();
    }).setVisible(true);
  }

  private void deleteKiller() {
    int confirm = JOptionPane.showConfirmDialog(
        this,
        "Do you really want to delete the killer \"" + killer.getName() + "\"?",
        "Confirm deletion",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE);

    if (confirm != JOptionPane.YES_OPTION) {
      return;
    }

    try {
      boolean deleted = killerService.delete(killer.getId());
      if (deleted) {
        JOptionPane.showMessageDialog(
            this,
            "Killer deleted successfully!",
            "Success",
            JOptionPane.INFORMATION_MESSAGE);
        listView.refresh();
        dispose();
      } else {
        JOptionPane.showMessageDialog(
            this,
            "Could not delete the killer.",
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
