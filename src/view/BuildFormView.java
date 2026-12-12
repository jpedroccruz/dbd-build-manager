package view;

import java.awt.*;
import java.util.*;
import java.util.List;
import javax.swing.*;

import model.*;
import model.base.Build;
import util.ErrorHandler;

public class BuildFormView extends JFrame {
  // Item de combo/lista: mostra o nome e guarda o objeto
  private record Option(int id, String name, Object value) {
    @Override
    public String toString() {
      return name;
    }
  }

  private final BuildListView listView;
  private final Build editing; // null = criação
  private final Runnable onSuccess;

  private final JComboBox<String> cmbType = new JComboBox<>(new String[] { "Killer", "Survivor" });
  private final JTextField txtTitle = new JTextField();
  private final JTextArea txtDescription = new JTextArea(3, 20);
  private final JComboBox<Option> cmbOwner = new JComboBox<>();
  private final JComboBox<Option> cmbItem = new JComboBox<>();
  private final DefaultListModel<Option> perkModel = new DefaultListModel<>();
  private final DefaultListModel<Option> addonModel = new DefaultListModel<>();
  private final JList<Option> lstPerks = new JList<>(perkModel);
  private final JList<Option> lstAddons = new JList<>(addonModel);

  public BuildFormView(BuildListView listView, Build build, boolean survivor, Runnable onSuccess) {
    super(build == null ? "Nova Build" : "Editar Build");
    this.listView = listView;
    this.editing = build;
    this.onSuccess = onSuccess;

    try {
      for (Item i : listView.itemService.listAll())
        cmbItem.addItem(new Option(i.getId(), i.getName(), i));
    } catch (Exception ex) {
      showError(ErrorHandler.handle(ex));
    }
    cmbType.setSelectedIndex(survivor ? 1 : 0);
    cmbType.setEnabled(editing == null); // o tipo não muda na edição

    cmbType.addActionListener(e -> loadType());
    cmbOwner.addActionListener(e -> {
      if (!isSurvivor()) loadAddons();
    });
    cmbItem.addActionListener(e -> {
      if (isSurvivor()) loadAddons();
    });
    loadType();
    if (editing != null) fillForm();

    JPanel top = new JPanel(new GridLayout(0, 2, 10, 5));
    top.add(new JLabel("Tipo:"));
    top.add(cmbType);
    top.add(new JLabel("Título:"));
    top.add(txtTitle);
    top.add(new JLabel("Descrição:"));
    top.add(new JScrollPane(txtDescription));
    top.add(new JLabel("Personagem:"));
    top.add(cmbOwner);
    top.add(new JLabel("Item (Survivor):"));
    top.add(cmbItem);

    JPanel lists = new JPanel(new GridLayout(2, 2, 10, 5));
    lists.add(new JLabel("Perks (até 4, Ctrl+clique):"));
    lists.add(new JScrollPane(lstPerks));
    lists.add(new JLabel("Addons (até 2, Ctrl+clique):"));
    lists.add(new JScrollPane(lstAddons));

    JButton btnSave = new JButton("Salvar");
    btnSave.addActionListener(e -> save());
    JButton btnCancel = new JButton("Cancelar");
    btnCancel.addActionListener(e -> dispose());
    JPanel buttons = new JPanel();
    buttons.add(btnSave);
    buttons.add(btnCancel);

    add(top, BorderLayout.NORTH);
    add(lists, BorderLayout.CENTER);
    add(buttons, BorderLayout.SOUTH);
    setSize(550, 580);
    setLocationRelativeTo(null);
  }

  private boolean isSurvivor() {
    return cmbType.getSelectedIndex() == 1;
  }

  // Recarrega personagens, perks e addons conforme o tipo
  private void loadType() {
    try {
      cmbOwner.removeAllItems();
      perkModel.clear();
      Map<Integer, Option> perks = new LinkedHashMap<>(); // sem repetição
      if (isSurvivor()) {
        for (Survivor s : listView.survivorService.listAll()) {
          cmbOwner.addItem(new Option(s.getId(), s.getName(), s));
          for (SurvivorPerk p : s.getPerks()) perks.put(p.getId(), new Option(p.getId(), p.getName(), p));
        }
      } else {
        for (Killer k : listView.killerService.listAll()) {
          cmbOwner.addItem(new Option(k.getId(), k.getName(), k));
          for (KillerPerk p : k.getPerks()) perks.put(p.getId(), new Option(p.getId(), p.getName(), p));
        }
      }
      perks.values().forEach(perkModel::addElement);
      cmbItem.setEnabled(isSurvivor());
      loadAddons();
    } catch (Exception ex) {
      showError(ErrorHandler.handle(ex));
    }
  }

  private void loadAddons() {
    addonModel.clear();
    Option source = (Option) (isSurvivor() ? cmbItem : cmbOwner).getSelectedItem();
    if (source == null) return;
    if (source.value() instanceof Item item) {
      for (ItemAddon a : item.getAddons()) addonModel.addElement(new Option(a.getId(), a.getName(), a));
    } else if (source.value() instanceof Killer killer && killer.getPower() != null) {
      for (PowerAddon a : killer.getPower().getAddons())
        addonModel.addElement(new Option(a.getId(), a.getName(), a));
    }
  }

  private void fillForm() {
    txtTitle.setText(editing.getTitle());
    txtDescription.setText(editing.getDescription());
    if (editing instanceof SurvivorBuild sb) {
      select(cmbOwner, sb.getSurvivorId());
      select(cmbItem, sb.getItemId());
      select(lstPerks, sb.getPerks().stream().map(p -> p.getId()).toList());
      select(lstAddons, sb.getAddons().stream().map(a -> a.getId()).toList());
    } else if (editing instanceof KillerBuild kb) {
      select(cmbOwner, kb.getKillerId());
      select(lstPerks, kb.getPerks().stream().map(p -> p.getId()).toList());
      select(lstAddons, kb.getAddons().stream().map(a -> a.getId()).toList());
    }
  }

  private void select(JComboBox<Option> combo, int id) {
    for (int i = 0; i < combo.getItemCount(); i++)
      if (combo.getItemAt(i).id() == id) combo.setSelectedIndex(i);
  }

  private void select(JList<Option> list, List<Integer> ids) {
    for (int i = 0; i < list.getModel().getSize(); i++)
      if (ids.contains(list.getModel().getElementAt(i).id())) list.addSelectionInterval(i, i);
  }

  private void save() {
    Option owner = (Option) cmbOwner.getSelectedItem();
    Option item = (Option) cmbItem.getSelectedItem();
    if (owner == null || (isSurvivor() && item == null)) {
      showError(isSurvivor() ? "Select a survivor and an item." : "Select a killer.");
      return;
    }

    try {
      String title = txtTitle.getText();
      String description = txtDescription.getText();
      boolean saved;

      if (isSurvivor()) {
        List<SurvivorPerk> perks = lstPerks.getSelectedValuesList().stream()
            .map(o -> (SurvivorPerk) o.value()).toList();
        List<ItemAddon> addons = lstAddons.getSelectedValuesList().stream()
            .map(o -> (ItemAddon) o.value()).toList();
        SurvivorBuild b = editing == null
            ? new SurvivorBuild(title, description, owner.id(), item.id(), perks, addons)
            : new SurvivorBuild(editing.getId(), title, description, owner.id(), item.id(), perks, addons);
        saved = editing == null
            ? listView.survivorBuildService.create(b)
            : listView.survivorBuildService.update(b);
      } else {
        List<KillerPerk> perks = lstPerks.getSelectedValuesList().stream()
            .map(o -> (KillerPerk) o.value()).toList();
        List<PowerAddon> addons = lstAddons.getSelectedValuesList().stream()
            .map(o -> (PowerAddon) o.value()).toList();
        KillerBuild b = editing == null
            ? new KillerBuild(title, description, owner.id(), perks, addons)
            : new KillerBuild(editing.getId(), title, description, owner.id(), perks, addons);
        saved = editing == null
            ? listView.killerBuildService.create(b)
            : listView.killerBuildService.update(b);
      }

      if (!saved) {
        showError("Could not save the build.");
        return;
      }
      JOptionPane.showMessageDialog(this, "Build saved successfully!");
      onSuccess.run();
      dispose();
    } catch (Exception ex) {
      showError(ErrorHandler.handle(ex));
    }
  }

  private void showError(String message) {
    JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
  }
}
