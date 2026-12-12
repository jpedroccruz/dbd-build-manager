package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import model.Killer;
import model.KillerPerk;
import model.Survivor;
import model.SurvivorPerk;
import service.KillerPerkService;
import service.KillerService;
import service.SurvivorPerkService;
import service.SurvivorService;
import util.ErrorHandler;

public class PerkDetailView extends JFrame {
  private final KillerPerkService killerPerkService;
  private final SurvivorPerkService survivorPerkService;
  private final KillerService killerService;
  private final SurvivorService survivorService;
  private final boolean killerMode;
  private final int perkId;
  private final PerkListView listView;

  private final JLabel lblId = new JLabel();
  private final JLabel lblName = new JLabel();
  private final JLabel lblDescription = new JLabel();
  private final JLabel lblType = new JLabel();
  private final JLabel lblOwner = new JLabel();

  public PerkDetailView(KillerPerkService killerPerkService, SurvivorPerkService survivorPerkService,
      KillerService killerService, SurvivorService survivorService,
      boolean killerMode, int perkId, PerkListView listView) {
    super("Detalhes da Perk");

    this.killerPerkService = killerPerkService;
    this.survivorPerkService = survivorPerkService;
    this.killerService = killerService;
    this.survivorService = survivorService;
    this.killerMode = killerMode;
    this.perkId = perkId;
    this.listView = listView;

    JPanel fieldsPanel = new JPanel(new GridLayout(0, 2, 10, 5));
    addRow(fieldsPanel, "ID:", lblId);
    addRow(fieldsPanel, "Nome:", lblName);
    addRow(fieldsPanel, "Descrição:", lblDescription);
    addRow(fieldsPanel, "Tipo:", lblType);
    addRow(fieldsPanel, killerMode ? "Killer:" : "Survivor:", lblOwner);

    JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

    JButton btnEdit = new JButton("Editar");
    btnEdit.addActionListener(e -> openEditForm());

    JButton btnDelete = new JButton("Excluir");
    btnDelete.addActionListener(e -> deletePerk());

    JButton btnBack = new JButton("Voltar");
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
      lblType.setText(killerMode ? "Killer" : "Survivor");

      if (killerMode) {
        KillerPerk perk = killerPerkService.findById(perkId);
        if (perk == null) {
          setEmptyLabels();
          return;
        }

        lblId.setText(String.valueOf(perk.getId()));
        lblName.setText(perk.getName());
        lblDescription.setText(perk.getDescription());

        if (perk.getKillerId() == null) {
          lblOwner.setText("Nenhum");
        } else {
          Killer owner = killerService.findById(perk.getKillerId());
          lblOwner.setText(owner == null ? "-" : owner.getName());
        }
      } else {
        SurvivorPerk perk = survivorPerkService.findById(perkId);
        if (perk == null) {
          setEmptyLabels();
          return;
        }

        lblId.setText(String.valueOf(perk.getId()));
        lblName.setText(perk.getName());
        lblDescription.setText(perk.getDescription());

        if (perk.getSurvivorId() == null) {
          lblOwner.setText("Nenhum");
        } else {
          Survivor owner = survivorService.findById(perk.getSurvivorId());
          lblOwner.setText(owner == null ? "-" : owner.getName());
        }
      }
    } catch (Exception ex) {
      showError(ErrorHandler.handle(ex));
    }
  }

  private void setEmptyLabels() {
    lblId.setText("-");
    lblName.setText("-");
    lblDescription.setText("-");
    lblOwner.setText("-");
  }

  private void openEditForm() {
    new PerkFormView(killerPerkService, survivorPerkService, killerService, survivorService,
        killerMode, perkId, () -> {
          refreshDetails();
          listView.refresh();
        }).setVisible(true);
  }

  private void deletePerk() {
    String perkName = lblName.getText();

    int confirm = JOptionPane.showConfirmDialog(
        this,
        "Do you really want to delete the perk \"" + perkName + "\"?",
        "Confirm deletion",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE);

    if (confirm != JOptionPane.YES_OPTION) {
      return;
    }

    try {
      boolean deleted = killerMode
          ? killerPerkService.delete(perkId)
          : survivorPerkService.delete(perkId);
      if (deleted) {
        JOptionPane.showMessageDialog(
            this,
            "Perk deleted successfully!",
            "Success",
            JOptionPane.INFORMATION_MESSAGE);
        listView.refresh();
        dispose();
      } else {
        JOptionPane.showMessageDialog(
            this,
            "Could not delete the perk.",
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
