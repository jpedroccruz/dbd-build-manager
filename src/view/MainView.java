package view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import service.ItemAddonService;
import service.ItemService;
import service.KillerBuildService;
import service.KillerPerkService;
import service.KillerService;
import service.PowerAddonService;
import service.PowerService;
import service.SurvivorBuildService;
import service.SurvivorPerkService;
import service.SurvivorService;

public class MainView extends JFrame {
  private final KillerService killerService;
  private final SurvivorService survivorService;
  private final KillerPerkService killerPerkService;
  private final SurvivorPerkService survivorPerkService;
  private final ItemService itemService;
  private final ItemAddonService itemAddonService;
  private final PowerAddonService powerAddonService;
  private final KillerBuildService killerBuildService;
  private final SurvivorBuildService survivorBuildService;
  private final PowerService powerService;

  public MainView(
      KillerService killerService,
      SurvivorService survivorService,
      KillerPerkService killerPerkService,
      SurvivorPerkService survivorPerkService,
      ItemService itemService,
      ItemAddonService itemAddonService,
      PowerAddonService powerAddonService,
      KillerBuildService killerBuildService,
      SurvivorBuildService survivorBuildService,
      PowerService powerService) {
    super("DBD Build Manager");

    this.killerService = killerService;
    this.survivorService = survivorService;
    this.killerPerkService = killerPerkService;
    this.survivorPerkService = survivorPerkService;
    this.itemService = itemService;
    this.itemAddonService = itemAddonService;
    this.powerAddonService = powerAddonService;
    this.killerBuildService = killerBuildService;
    this.survivorBuildService = survivorBuildService;
    this.powerService = powerService;

    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new BorderLayout());

    // Barra superior com os botões de navegação
    JPanel topPanel = new JPanel(new GridLayout(1, 6, 5, 5));
    topPanel.add(createButton("Killers", e -> new KillerListView(killerService).setVisible(true)));
    topPanel.add(createButton("Survivors", e -> new SurvivorListView(survivorService).setVisible(true)));
    topPanel.add(createButton("Perks", e -> new PerkListView(killerPerkService, survivorPerkService, killerService, survivorService).setVisible(true)));
    topPanel.add(createButton("Items", e -> new ItemListView(itemService).setVisible(true)));
    topPanel.add(createButton("Addons", e -> new AddonListView(powerAddonService, itemAddonService, powerService, itemService).setVisible(true)));
    topPanel.add(createButton("Builds", e -> showTodo("Builds")));
    add(topPanel, BorderLayout.NORTH);

    // Área central (conteúdo será exibido aqui futuramente)
    JPanel centerPanel = new JPanel();
    centerPanel.add(new JLabel("Select an option from the menu above."));
    add(centerPanel, BorderLayout.CENTER);

    setSize(800, 500);
    setLocationRelativeTo(null);
  }

  private JButton createButton(String text, ActionListener action) {
    JButton button = new JButton(text);
    button.addActionListener(action);
    return button;
  }

  private void showTodo(String module) {
    JOptionPane.showMessageDialog(
        this,
        "TODO: open the " + module + " list",
        "Coming soon",
        JOptionPane.INFORMATION_MESSAGE);
  }
}
