package view;

import java.awt.*;
import javax.swing.*;

import model.*;
import model.base.Build;
import util.ErrorHandler;

public class BuildDetailView extends JFrame {
  private final BuildListView listView;
  private Build build;
  private final JPanel fields = new JPanel(new GridLayout(0, 2, 10, 5));

  public BuildDetailView(BuildListView listView, Build build) {
    super("Detalhes da Build");
    this.listView = listView;
    this.build = build;

    JButton btnEdit = new JButton("Editar");
    btnEdit.addActionListener(e -> new BuildFormView(
        listView, this.build, this.build instanceof SurvivorBuild, () -> {
          refreshDetails();
          listView.refresh();
        }).setVisible(true));
    JButton btnDelete = new JButton("Excluir");
    btnDelete.addActionListener(e -> deleteBuild());
    JButton btnBack = new JButton("Voltar");
    btnBack.addActionListener(e -> dispose());

    JPanel buttons = new JPanel();
    buttons.add(btnEdit);
    buttons.add(btnDelete);
    buttons.add(btnBack);

    add(fields, BorderLayout.CENTER);
    add(buttons, BorderLayout.SOUTH);
    setSize(600, 350);
    setLocationRelativeTo(null);
    refreshDetails();
  }

  private void addRow(String label, String value) {
    fields.add(new JLabel(label));
    fields.add(new JLabel(value == null || value.isEmpty() ? "-" : value));
  }

  private void refreshDetails() {
    try {
      Build fresh = build instanceof SurvivorBuild
          ? listView.survivorBuildService.findById(build.getId())
          : listView.killerBuildService.findById(build.getId());
      if (fresh != null) build = fresh;

      fields.removeAll();
      addRow("ID:", String.valueOf(build.getId()));
      addRow("Título:", build.getTitle());
      addRow("Descrição:", build.getDescription());

      if (build instanceof SurvivorBuild sb) {
        Survivor s = listView.survivorService.findById(sb.getSurvivorId());
        Item item = listView.itemService.findById(sb.getItemId());
        addRow("Survivor:", s == null ? "-" : s.getName());
        addRow("Item:", item == null ? "-" : item.getName());
        addRow("Perks:", String.join(", ", sb.getPerks().stream().map(p -> p.getName()).toList()));
        addRow("Addons:", String.join(", ", sb.getAddons().stream().map(a -> a.getName()).toList()));
      } else if (build instanceof KillerBuild kb) {
        Killer k = listView.killerService.findById(kb.getKillerId());
        addRow("Killer:", k == null ? "-" : k.getName());
        addRow("Perks:", String.join(", ", kb.getPerks().stream().map(p -> p.getName()).toList()));
        addRow("Addons:", String.join(", ", kb.getAddons().stream().map(a -> a.getName()).toList()));
      }
      fields.revalidate();
      fields.repaint();
    } catch (Exception ex) {
      showError(ErrorHandler.handle(ex));
    }
  }

  private void deleteBuild() {
    int confirm = JOptionPane.showConfirmDialog(this,
        "Do you really want to delete the build \"" + build.getTitle() + "\"?",
        "Confirm deletion", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
    if (confirm != JOptionPane.YES_OPTION) return;

    try {
      boolean deleted = build instanceof SurvivorBuild
          ? listView.survivorBuildService.delete(build.getId())
          : listView.killerBuildService.delete(build.getId());
      if (deleted) {
        JOptionPane.showMessageDialog(this, "Build deleted successfully!");
        listView.refresh();
        dispose();
      } else {
        JOptionPane.showMessageDialog(this, "Could not delete the build.",
            "Error", JOptionPane.ERROR_MESSAGE);
      }
    } catch (Exception ex) {
      JOptionPane.showMessageDialog(this, ErrorHandler.handle(ex), "Error", JOptionPane.ERROR_MESSAGE);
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
