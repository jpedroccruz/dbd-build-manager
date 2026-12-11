package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import model.Survivor;
import service.SurvivorService;
import util.exceptions.BusinessException;

public class SurvivorFormView extends JFrame {
  private final SurvivorService survivorService;
  private final Survivor editingSurvivor; // null = criação
  private final Runnable onSuccess;

  private final JTextField txtName = new JTextField();
  private final JTextArea txtDescription = new JTextArea(3, 20);
  private final JTextArea txtLore = new JTextArea(3, 20);
  private final JTextField txtChapter = new JTextField();
  private final JCheckBox chkDlc = new JCheckBox();

  public SurvivorFormView(SurvivorService survivorService, Survivor survivor, Runnable onSuccess) {
    super(survivor == null ? "Novo Survivor" : "Editar Survivor");

    this.survivorService = survivorService;
    this.editingSurvivor = survivor;
    this.onSuccess = onSuccess;

    JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 5));
    formPanel.add(new JLabel("Nome:"));
    formPanel.add(txtName);
    formPanel.add(new JLabel("Descrição:"));
    formPanel.add(new JScrollPane(txtDescription));
    formPanel.add(new JLabel("Lore:"));
    formPanel.add(new JScrollPane(txtLore));
    formPanel.add(new JLabel("Capítulo:"));
    formPanel.add(txtChapter);
    formPanel.add(new JLabel("DLC:"));
    formPanel.add(chkDlc);

    JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

    JButton btnSave = new JButton("Salvar");
    btnSave.addActionListener(e -> save());

    JButton btnCancel = new JButton("Cancelar");
    btnCancel.addActionListener(e -> dispose());

    buttonsPanel.add(btnSave);
    buttonsPanel.add(btnCancel);

    setLayout(new BorderLayout());
    add(formPanel, BorderLayout.CENTER);
    add(buttonsPanel, BorderLayout.SOUTH);

    setSize(550, 400);
    setLocationRelativeTo(null);

    if (editingSurvivor != null) {
      fillForm(editingSurvivor);
    }
  }

  private void fillForm(Survivor survivor) {
    txtName.setText(survivor.getName());
    txtDescription.setText(survivor.getDescription());
    txtLore.setText(survivor.getLore());
    txtChapter.setText(survivor.getChapter());
    chkDlc.setSelected(survivor.isDLCCharacter());
  }

  private void save() {
    try {
      String name = txtName.getText();
      String description = txtDescription.getText();
      String lore = txtLore.getText();
      String chapter = txtChapter.getText();
      boolean isDlc = chkDlc.isSelected();

      Survivor survivor;
      boolean saved;

      if (editingSurvivor != null) {
        survivor = new Survivor(
            editingSurvivor.getId(),
            name, description, lore, chapter, isDlc,
            editingSurvivor.getPerks());
        saved = survivorService.update(survivor);
        if (!saved) {
          showError("Could not update the survivor.");
          return;
        }
      } else {
        survivor = new Survivor(
            name, description, lore, chapter, isDlc,
            List.of());
        saved = survivorService.create(survivor);
        if (!saved) {
          showError("Could not create the survivor.");
          return;
        }
      }

      JOptionPane.showMessageDialog(
          this,
          "Survivor saved successfully!",
          "Success",
          JOptionPane.INFORMATION_MESSAGE);

      if (onSuccess != null) {
        onSuccess.run();
      }
      dispose();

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
