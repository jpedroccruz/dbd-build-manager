package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.stream.Collectors;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import model.Item;
import model.ItemAddon;
import model.Power;
import model.PowerAddon;
import service.ItemAddonService;
import service.ItemService;
import service.PowerAddonService;
import service.PowerService;
import util.ErrorHandler;

public class AddonDetailView extends JFrame {
  private final PowerAddonService powerAddonService;
  private final ItemAddonService itemAddonService;
  private final PowerService powerService;
  private final ItemService itemService;
  private final boolean killerMode;
  private final int addonId;
  private final AddonListView listView;

  private final JLabel lblId = new JLabel();
  private final JLabel lblName = new JLabel();
  private final JLabel lblDescription = new JLabel();
  private final JLabel lblRarity = new JLabel();
  private final JLabel lblType = new JLabel();
  private final JLabel lblOwner = new JLabel();

  public AddonDetailView(PowerAddonService powerAddonService, ItemAddonService itemAddonService,
      PowerService powerService, ItemService itemService,
      boolean killerMode, int addonId, AddonListView listView) {
    super("Detalhes do Addon");

    this.powerAddonService = powerAddonService;
    this.itemAddonService = itemAddonService;
    this.powerService = powerService;
    this.itemService = itemService;
    this.killerMode = killerMode;
    this.addonId = addonId;
    this.listView = listView;

    JPanel fieldsPanel = new JPanel(new GridLayout(0, 2, 10, 5));
    addRow(fieldsPanel, "ID:", lblId);
    addRow(fieldsPanel, "Nome:", lblName);
    addRow(fieldsPanel, "Descrição:", lblDescription);
    addRow(fieldsPanel, "Raridade:", lblRarity);
    addRow(fieldsPanel, "Tipo:", lblType);
    addRow(fieldsPanel, killerMode ? "Power:" : "Items:", lblOwner);

    JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

    JButton btnEdit = new JButton("Editar");
    btnEdit.addActionListener(e -> openEditForm());

    JButton btnDelete = new JButton("Excluir");
    btnDelete.addActionListener(e -> deleteAddon());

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
        PowerAddon addon = powerAddonService.findById(addonId);
        if (addon == null) {
          setEmptyLabels();
          return;
        }

        lblId.setText(String.valueOf(addon.getId()));
        lblName.setText(addon.getName());
        lblDescription.setText(addon.getDescription());
        lblRarity.setText(String.valueOf(addon.getRarity()));

        Power owner = powerService.findById(addon.getPowerId());
        lblOwner.setText(owner == null ? "-" : owner.getName());
      } else {
        ItemAddon addon = itemAddonService.findById(addonId);
        if (addon == null) {
          setEmptyLabels();
          return;
        }

        lblId.setText(String.valueOf(addon.getId()));
        lblName.setText(addon.getName());
        lblDescription.setText(addon.getDescription());
        lblRarity.setText(String.valueOf(addon.getRarity()));
        lblOwner.setText(itemNamesOf(addonId));
      }
    } catch (Exception ex) {
      showError(ErrorHandler.handle(ex));
    }
  }

  private String itemNamesOf(int itemAddonId) {
    ArrayList<Integer> itemIds = itemAddonService.listItemIdsByAddonId(itemAddonId);
    if (itemIds.isEmpty())
      return "Nenhum";

    return itemIds.stream()
        .map(itemId -> {
          Item item = itemService.findById(itemId);
          return item == null ? "-" : item.getName();
        })
        .collect(Collectors.joining(", "));
  }

  private void setEmptyLabels() {
    lblId.setText("-");
    lblName.setText("-");
    lblDescription.setText("-");
    lblRarity.setText("-");
    lblOwner.setText("-");
  }

  private void openEditForm() {
    new AddonFormView(powerAddonService, itemAddonService, powerService, itemService,
        killerMode, addonId, () -> {
          refreshDetails();
          listView.refresh();
        }).setVisible(true);
  }

  private void deleteAddon() {
    String addonName = lblName.getText();

    int confirm = JOptionPane.showConfirmDialog(
        this,
        "Do you really want to delete the addon \"" + addonName + "\"?",
        "Confirm deletion",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE);

    if (confirm != JOptionPane.YES_OPTION) {
      return;
    }

    try {
      boolean deleted = killerMode
          ? powerAddonService.delete(addonId)
          : itemAddonService.delete(addonId);
      if (deleted) {
        JOptionPane.showMessageDialog(
            this,
            "Addon deleted successfully!",
            "Success",
            JOptionPane.INFORMATION_MESSAGE);
        listView.refresh();
        dispose();
      } else {
        JOptionPane.showMessageDialog(
            this,
            "Could not delete the addon.",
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
