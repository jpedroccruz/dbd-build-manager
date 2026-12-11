package app;
import javax.swing.SwingUtilities;

import dao.DaoFactory;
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
import view.MainView;

public class Main {
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
      DaoFactory factory = DaoFactory.getDaoFactory();

      PowerService powerService = new PowerService(factory.getPowerDao());

      KillerService killerService = new KillerService(
          factory.getKillerDao(),
          powerService,
          factory.getKillerPerkDao(),
          factory.getKillerBuildDao(),
          factory.getPowerAddonDao());

      SurvivorService survivorService = new SurvivorService(
          factory.getSurvivorDao(), factory.getSurvivorPerkDao(), factory.getSurvivorBuildDao());
      ItemService itemService = new ItemService(factory.getItemDao());

      KillerPerkService killerPerkService = new KillerPerkService(
          factory.getKillerPerkDao(), factory.getKillerDao());

      SurvivorPerkService survivorPerkService = new SurvivorPerkService(
          factory.getSurvivorPerkDao(), factory.getSurvivorDao());

      PowerAddonService powerAddonService = new PowerAddonService(
          factory.getPowerAddonDao(), factory.getPowerDao());

      ItemAddonService itemAddonService = new ItemAddonService(
          factory.getItemAddonDao(), factory.getItemDao(), factory.getItemItemAddonDao());

      KillerBuildService killerBuildService = new KillerBuildService(
          factory.getKillerBuildDao(), factory.getKillerDao(),
          factory.getKillerPerkDao(), factory.getPowerAddonDao());

      SurvivorBuildService survivorBuildService = new SurvivorBuildService(
          factory.getSurvivorBuildDao(), factory.getSurvivorDao(),
          factory.getSurvivorPerkDao(), factory.getItemDao(), factory.getItemAddonDao());

      MainView view = new MainView(
          killerService, survivorService,
          killerPerkService, survivorPerkService,
          itemService, itemAddonService, powerAddonService,
          killerBuildService, survivorBuildService, powerService);
      view.setVisible(true);
    });
  }
}
