package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import model.Killer;
import model.Power;
import model.enums.Difficulty;
import service.KillerService;
import util.exceptions.BusinessException;

public class KillerFormView extends JFrame {
  private final KillerService killerService;
  private final Killer editingKiller; // null = criação
  private final Runnable onSuccess;

  private final JTextField txtName = new JTextField();
  private final JTextArea txtDescription = new JTextArea(3, 20);
  private final JTextArea txtLore = new JTextArea(3, 20);
  private final JTextField txtChapter = new JTextField();
  private final JCheckBox chkDlc = new JCheckBox();
  private final JComboBox<Difficulty> cmbDifficulty = new JComboBox<>(Difficulty.values());
  private final JTextField txtSpeed = new JTextField();
  private final JTextField txtPowerName = new JTextField();
  private final JTextArea txtPowerDescription = new JTextArea(3, 20);
  private final JTextField txtPowerCooldown = new JTextField();

  public KillerFormView(KillerService killerService, Killer killer, Runnable onSuccess) {
    super(killer == null ? "Novo Killer" : "Editar Killer");

    this.killerService = killerService;
    this.editingKiller = killer;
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
    formPanel.add(new JLabel("Dificuldade:"));
    formPanel.add(cmbDifficulty);
    formPanel.add(new JLabel("Velocidade:"));
    formPanel.add(txtSpeed);
    formPanel.add(new JLabel("Nome do Power:"));
    formPanel.add(txtPowerName);
    formPanel.add(new JLabel("Descrição do Power:"));
    formPanel.add(new JScrollPane(txtPowerDescription));
    formPanel.add(new JLabel("Cooldown do Power (vazio = sem cooldown):"));
    formPanel.add(txtPowerCooldown);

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

    setSize(550, 500);
    setLocationRelativeTo(null);

    if (editingKiller != null) {
      fillForm(editingKiller);
    }
  }

  private void fillForm(Killer killer) {
    txtName.setText(killer.getName());
    txtDescription.setText(killer.getDescription());
    txtLore.setText(killer.getLore());
    txtChapter.setText(killer.getChapter());
    chkDlc.setSelected(killer.isDLCCharacter());
    cmbDifficulty.setSelectedItem(killer.getDifficulty());
    txtSpeed.setText(String.valueOf(killer.getSpeed()));

    if (killer.getPower() != null) {
      txtPowerName.setText(killer.getPower().getName());
      txtPowerDescription.setText(killer.getPower().getDescription());
      txtPowerCooldown.setText(
          killer.getPower().getCooldown() == null
              ? ""
              : String.valueOf(killer.getPower().getCooldown()));
    }
  }

  private void save() {
    float speed;
    Float cooldown;
    try {
      speed = parseFloat(txtSpeed.getText());
      String cooldownText = txtPowerCooldown.getText().trim();
      cooldown = cooldownText.isEmpty() ? null : parseFloat(cooldownText);
    } catch (NumberFormatException ex) {
      showError("Speed and Cooldown must be valid numbers (e.g. 4.6 or 4,6). Leave Cooldown empty for no cooldown.");
      return;
    }

    try {
      String name = txtName.getText();
      String description = txtDescription.getText();
      String lore = txtLore.getText();
      String chapter = txtChapter.getText();
      boolean isDlc = chkDlc.isSelected();
      Difficulty difficulty = (Difficulty) cmbDifficulty.getSelectedItem();

      String powerName = txtPowerName.getText();
      String powerDescription = txtPowerDescription.getText();

      Power power;
      Killer killer;

      if (editingKiller != null) {
        Power oldPower = editingKiller.getPower();
        power = new Power(
            oldPower.getId(),
            powerName,
            powerDescription,
            cooldown,
            editingKiller.getId(),
            oldPower.getAddons());

        killer = new Killer(
            editingKiller.getId(),
            name, description, lore, chapter, isDlc,
            difficulty, speed, power,
            editingKiller.getPerks());

        boolean updated = killerService.update(killer);
        if (!updated) {
          showError("Could not update the killer.");
          return;
        }
      } else {
        // killerId temporário (1): o KillerService corrige após criar o Killer
        power = new Power(powerName, powerDescription, cooldown, 1);

        killer = new Killer(
            name, description, lore, chapter, isDlc,
            difficulty, speed, power);

        boolean created = killerService.create(killer);
        if (!created) {
          showError("Could not create the killer.");
          return;
        }
      }

      JOptionPane.showMessageDialog(
          this,
          "Killer saved successfully!",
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

  // Aceita ponto ou vírgula como separador decimal (ex: 4.6 ou 4,6)
  private float parseFloat(String text) {
    return Float.parseFloat(text.trim().replace(',', '.'));
  }

  private void showError(String message) {
    JOptionPane.showMessageDialog(
        this,
        message,
        "Error",
        JOptionPane.ERROR_MESSAGE);
  }
}
