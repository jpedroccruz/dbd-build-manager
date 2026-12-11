package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.Objects;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import model.Killer;
import model.KillerPerk;
import model.Survivor;
import model.SurvivorPerk;
import service.KillerPerkService;
import service.KillerService;
import service.SurvivorPerkService;
import service.SurvivorService;
import util.exceptions.BusinessException;

public class PerkFormView extends JFrame {
  private final KillerPerkService killerPerkService;
  private final SurvivorPerkService survivorPerkService;
  private final boolean killerMode;
  private final int editingId; // 0 = criação
  private final Runnable onSuccess;

  private final JTextField txtName = new JTextField();
  private final JTextArea txtDescription = new JTextArea(5, 20);
  private final JComboBox<OwnerItem> cmbOwner = new JComboBox<>();

  private static class OwnerItem {
    private final Integer id;
    private final String name;

    OwnerItem(Integer id, String name) {
      this.id = id;
      this.name = name;
    }

    @Override
    public String toString() {
      return name;
    }
  }

  public PerkFormView(KillerPerkService killerPerkService, SurvivorPerkService survivorPerkService,
      KillerService killerService, SurvivorService survivorService,
      boolean killerMode, int editingId, Runnable onSuccess) {
    super(editingId == 0
        ? (killerMode ? "Nova Perk de Killer" : "Nova Perk de Survivor")
        : (killerMode ? "Editar Perk de Killer" : "Editar Perk de Survivor"));

    this.killerPerkService = killerPerkService;
    this.survivorPerkService = survivorPerkService;
    this.killerMode = killerMode;
    this.editingId = editingId;
    this.onSuccess = onSuccess;

    // Opcao de nao vincular a nenhum personagem (perk universal, id null)
    cmbOwner.addItem(new OwnerItem(null, "Nenhum"));

    // O combo so lista donos do tipo selecionado na lista de perks
    if (killerMode) {
      for (Killer killer : killerService.listAll()) {
        cmbOwner.addItem(new OwnerItem(killer.getId(), killer.getName()));
      }
    } else {
      for (Survivor survivor : survivorService.listAll()) {
        cmbOwner.addItem(new OwnerItem(survivor.getId(), survivor.getName()));
      }
    }

    JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 5));
    formPanel.add(new JLabel("Tipo:"));
    formPanel.add(new JLabel(killerMode ? "Killer" : "Survivor"));
    formPanel.add(new JLabel("Nome:"));
    formPanel.add(txtName);
    formPanel.add(new JLabel("Descrição:"));
    formPanel.add(new JScrollPane(txtDescription));
    formPanel.add(new JLabel(killerMode ? "Killer:" : "Survivor:"));
    formPanel.add(cmbOwner);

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

    setSize(550, 350);
    setLocationRelativeTo(null);

    if (editingId > 0) {
      fillForm();
    }
  }

  private void fillForm() {
    if (killerMode) {
      KillerPerk perk = killerPerkService.findById(editingId);
      if (perk == null)
        return;

      txtName.setText(perk.getName());
      txtDescription.setText(perk.getDescription());
      selectOwner(perk.getKillerId());
    } else {
      SurvivorPerk perk = survivorPerkService.findById(editingId);
      if (perk == null)
        return;

      txtName.setText(perk.getName());
      txtDescription.setText(perk.getDescription());
      selectOwner(perk.getSurvivorId());
    }
  }

  private void selectOwner(Integer ownerId) {
    for (int i = 0; i < cmbOwner.getItemCount(); i++) {
      if (Objects.equals(cmbOwner.getItemAt(i).id, ownerId)) {
        cmbOwner.setSelectedIndex(i);
        break;
      }
    }
  }

  private void save() {
    try {
      String name = txtName.getText();
      String description = txtDescription.getText();

      OwnerItem owner = cmbOwner.getItemAt(cmbOwner.getSelectedIndex());
      if (owner == null)
        throw new BusinessException(killerMode ? "Select a killer." : "Select a survivor.");

      boolean saved;
      if (killerMode) {
        KillerPerk perk = editingId > 0
            ? new KillerPerk(editingId, name, description, owner.id)
            : new KillerPerk(name, description, owner.id);
        saved = editingId > 0 ? killerPerkService.update(perk) : killerPerkService.create(perk);
      } else {
        SurvivorPerk perk = editingId > 0
            ? new SurvivorPerk(editingId, name, description, owner.id)
            : new SurvivorPerk(name, description, owner.id);
        saved = editingId > 0 ? survivorPerkService.update(perk) : survivorPerkService.create(perk);
      }

      if (!saved) {
        showError("Could not save the perk.");
        return;
      }

      JOptionPane.showMessageDialog(
          this,
          "Perk saved successfully!",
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
