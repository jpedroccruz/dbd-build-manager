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

import model.Survivor;
import model.SurvivorPerk;
import service.SurvivorService;
import util.ErrorHandler;

public class SurvivorDetailView extends JFrame {
  private final SurvivorService survivorService;
  private final SurvivorListView listView;
  private Survivor survivor;

  private final JLabel lblId = new JLabel();
  private final JLabel lblName = new JLabel();
  private final JLabel lblDescription = new JLabel();
  private final JLabel lblLore = new JLabel();
  private final JLabel lblChapter = new JLabel();
  private final JLabel lblDlc = new JLabel();
  private final JLabel lblPerks = new JLabel();

  public SurvivorDetailView(SurvivorService survivorService, Survivor survivor, SurvivorListView listView) {
    super("Detalhes do Survivor");

    this.survivorService = survivorService;
    this.survivor = survivor;
    this.listView = listView;

    JPanel fieldsPanel = new JPanel(new GridLayout(0, 2, 10, 5));
    addRow(fieldsPanel, "ID:", lblId);
    addRow(fieldsPanel, "Nome:", lblName);
    addRow(fieldsPanel, "Descrição:", lblDescription);
    addRow(fieldsPanel, "Lore:", lblLore);
    addRow(fieldsPanel, "Capítulo:", lblChapter);
    addRow(fieldsPanel, "DLC:", lblDlc);
    addRow(fieldsPanel, "Perks:", lblPerks);

    JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

    JButton btnEdit = new JButton("Editar");
    btnEdit.addActionListener(e -> openEditForm());

    JButton btnDelete = new JButton("Excluir");
    btnDelete.addActionListener(e -> deleteSurvivor());

    JButton btnBack = new JButton("Voltar");
    btnBack.addActionListener(e -> dispose());

    buttonsPanel.add(btnEdit);
    buttonsPanel.add(btnDelete);
    buttonsPanel.add(btnBack);

    setLayout(new BorderLayout());
    add(fieldsPanel, BorderLayout.CENTER);
    add(buttonsPanel, BorderLayout.SOUTH);

    setSize(600, 400);
    setLocationRelativeTo(null);

    refreshDetails();
  }

  private void addRow(JPanel panel, String label, JLabel valueLabel) {
    panel.add(new JLabel(label));
    panel.add(valueLabel);
  }

  public void refreshDetails() {
    try {
      Survivor fresh = survivorService.findById(survivor.getId());
      if (fresh != null) {
        survivor = fresh;
      }

      lblId.setText(String.valueOf(survivor.getId()));
      lblName.setText(survivor.getName());
      lblDescription.setText(survivor.getDescription());
      lblLore.setText(survivor.getLore());
      lblChapter.setText(survivor.getChapter());
      lblDlc.setText(survivor.isDLCCharacter() ? "Sim" : "Não");

      String perks = survivor.getPerks().stream()
          .map(SurvivorPerk::getName)
          .collect(Collectors.joining(", "));
      lblPerks.setText(perks.isEmpty() ? "-" : perks);
    } catch (Exception ex) {
      showError(ErrorHandler.handle(ex));
    }
  }

  private void openEditForm() {
    new SurvivorFormView(survivorService, survivor, () -> {
      refreshDetails();
      listView.refresh();
    }).setVisible(true);
  }

  private void deleteSurvivor() {
    int confirm = JOptionPane.showConfirmDialog(
        this,
        "Do you really want to delete the survivor \"" + survivor.getName() + "\"?",
        "Confirm deletion",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE);

    if (confirm != JOptionPane.YES_OPTION) {
      return;
    }

    try {
      boolean deleted = survivorService.delete(survivor.getId());
      if (deleted) {
        JOptionPane.showMessageDialog(
            this,
            "Survivor deleted successfully!",
            "Success",
            JOptionPane.INFORMATION_MESSAGE);
        listView.refresh();
        dispose();
      } else {
        JOptionPane.showMessageDialog(
            this,
            "Could not delete the survivor.",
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
