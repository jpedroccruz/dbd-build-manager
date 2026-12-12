package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.BoxLayout;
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

import model.Item;
import model.ItemAddon;
import model.Power;
import model.PowerAddon;
import model.enums.Rarity;
import service.ItemAddonService;
import service.ItemService;
import service.PowerAddonService;
import service.PowerService;
import util.ErrorHandler;
import util.exceptions.BusinessException;

public class AddonFormView extends JFrame {
  private final PowerAddonService powerAddonService;
  private final ItemAddonService itemAddonService;
  private final boolean killerMode;
  private final int editingId; // 0 = criação
  private final Runnable onSuccess;

  private final JTextField txtName = new JTextField();
  private final JTextArea txtDescription = new JTextArea(5, 20);
  private final JComboBox<Rarity> cmbRarity = new JComboBox<>(Rarity.values());
  private final JComboBox<PowerItem> cmbPower = new JComboBox<>();
  private final ArrayList<ItemCheck> itemChecks = new ArrayList<>();

  private static class PowerItem {
    private final int id;
    private final String name;

    PowerItem(int id, String name) {
      this.id = id;
      this.name = name;
    }

    @Override
    public String toString() {
      return name;
    }
  }

  private static class ItemCheck {
    private final int itemId;
    private final JCheckBox checkBox;

    ItemCheck(int itemId, JCheckBox checkBox) {
      this.itemId = itemId;
      this.checkBox = checkBox;
    }
  }

  public AddonFormView(PowerAddonService powerAddonService, ItemAddonService itemAddonService,
      PowerService powerService, ItemService itemService,
      boolean killerMode, int editingId, Runnable onSuccess) {
    super(editingId == 0
        ? (killerMode ? "Novo Addon de Killer" : "Novo Addon de Survivor")
        : (killerMode ? "Editar Addon de Killer" : "Editar Addon de Survivor"));

    this.powerAddonService = powerAddonService;
    this.itemAddonService = itemAddonService;
    this.killerMode = killerMode;
    this.editingId = editingId;
    this.onSuccess = onSuccess;

    JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 5));
    formPanel.add(new JLabel("Tipo:"));
    formPanel.add(new JLabel(killerMode ? "Killer" : "Survivor"));
    formPanel.add(new JLabel("Nome:"));
    formPanel.add(txtName);
    formPanel.add(new JLabel("Descrição:"));
    formPanel.add(new JScrollPane(txtDescription));
    formPanel.add(new JLabel("Raridade:"));
    formPanel.add(cmbRarity);

    try {
      if (killerMode) {
        // Todo addon de killer pertence obrigatoriamente a um power: sem opcao "Nenhum"
        for (Power power : powerService.listAll()) {
          cmbPower.addItem(new PowerItem(power.getId(), power.getName()));
        }
        formPanel.add(new JLabel("Power:"));
        formPanel.add(cmbPower);
      } else {
        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        ArrayList<Item> items = itemService.listAll();
        if (items.isEmpty()) {
          itemsPanel.add(new JLabel("Nenhum item cadastrado"));
        }
        for (Item item : items) {
          JCheckBox checkBox = new JCheckBox(item.getName());
          itemsPanel.add(checkBox);
          itemChecks.add(new ItemCheck(item.getId(), checkBox));
        }
        formPanel.add(new JLabel("Items:"));
        formPanel.add(new JScrollPane(itemsPanel));
      }
    } catch (Exception ex) {
      showError(ErrorHandler.handle(ex));
    }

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

    if (editingId > 0) {
      fillForm();
    }
  }

  private void fillForm() {
    try {
      if (killerMode) {
        PowerAddon addon = powerAddonService.findById(editingId);
        if (addon == null)
          return;

        txtName.setText(addon.getName());
        txtDescription.setText(addon.getDescription());
        cmbRarity.setSelectedItem(addon.getRarity());
        selectPower(addon.getPowerId());
      } else {
        ItemAddon addon = itemAddonService.findById(editingId);
        if (addon == null)
          return;

        txtName.setText(addon.getName());
        txtDescription.setText(addon.getDescription());
        cmbRarity.setSelectedItem(addon.getRarity());

        ArrayList<Integer> linkedItemIds = itemAddonService.listItemIdsByAddonId(editingId);
        for (ItemCheck itemCheck : itemChecks) {
          itemCheck.checkBox.setSelected(linkedItemIds.contains(itemCheck.itemId));
        }
      }
    } catch (Exception ex) {
      showError(ErrorHandler.handle(ex));
    }
  }

  private void selectPower(int powerId) {
    for (int i = 0; i < cmbPower.getItemCount(); i++) {
      if (cmbPower.getItemAt(i).id == powerId) {
        cmbPower.setSelectedIndex(i);
        break;
      }
    }
  }

  private void save() {
    try {
      String name = txtName.getText();
      String description = txtDescription.getText();
      Rarity rarity = (Rarity) cmbRarity.getSelectedItem();

      boolean saved;
      if (killerMode) {
        PowerItem power = cmbPower.getItemAt(cmbPower.getSelectedIndex());
        if (power == null)
          throw new BusinessException("Select a power.");

        PowerAddon addon = editingId > 0
            ? new PowerAddon(editingId, name, description, rarity, power.id)
            : new PowerAddon(name, description, rarity, power.id);
        saved = editingId > 0 ? powerAddonService.update(addon) : powerAddonService.create(addon);
      } else {
        ItemAddon addon = editingId > 0
            ? new ItemAddon(editingId, name, description, rarity)
            : new ItemAddon(name, description, rarity);
        saved = editingId > 0 ? itemAddonService.update(addon) : itemAddonService.create(addon);

        if (saved) {
          ArrayList<Integer> checkedItemIds = new ArrayList<>();
          for (ItemCheck itemCheck : itemChecks) {
            if (itemCheck.checkBox.isSelected()) {
              checkedItemIds.add(itemCheck.itemId);
            }
          }
          saved = itemAddonService.setItemLinks(addon.getId(), checkedItemIds);
        }
      }

      if (!saved) {
        showError("Could not save the addon.");
        return;
      }

      JOptionPane.showMessageDialog(
          this,
          "Addon saved successfully!",
          "Success",
          JOptionPane.INFORMATION_MESSAGE);

      if (onSuccess != null) {
        onSuccess.run();
      }
      dispose();

    } catch (Exception ex) {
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
