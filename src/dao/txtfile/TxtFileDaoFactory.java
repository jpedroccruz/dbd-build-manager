
package dao.txtfile;

import dao.DaoFactory;
import dao.ItemDao;
import dao.ItemAddonDao;
import dao.ItemItemAddonDao;
import dao.KillerBuildAddonDao;
import dao.KillerBuildDao;
import dao.KillerBuildPerkDao;
import dao.KillerDao;
import dao.KillerPerkDao;
import dao.PowerDao;
import dao.PowerAddonDao;
import dao.SurvivorBuildDao;
import dao.SurvivorBuildPerkDao;
import dao.SurvivorBuildAddonDao;
import dao.SurvivorDao;
import dao.SurvivorPerkDao;
import util.TxtDataBasePath;

public class TxtFileDaoFactory extends DaoFactory {
  private final ItemDao itemDao = new TxtFileItemDao(TxtDataBasePath.ITEM);
  private final ItemAddonDao itemAddonDao = new TxtFileItemAddonDao(TxtDataBasePath.ITEM_ADDON);
  private final ItemItemAddonDao itemItemAddonDao = new TxtFileItemItemAddonDao(TxtDataBasePath.ITEM_ITEM_ADDON);

  private final KillerDao killerDao = new TxtFileKillerDao(TxtDataBasePath.KILLER);
  private final KillerPerkDao killerPerkDao = new TxtFileKillerPerkDao(TxtDataBasePath.KILLER_PERK);

  private final KillerBuildDao killerBuildDao = new TxtFileKillerBuildDao(TxtDataBasePath.KILLER_BUILD);
  private final KillerBuildPerkDao killerBuildPerkDao = new TxtFileKillerBuildPerkDao(TxtDataBasePath.KILLER_BUILD_PERK);
  private final KillerBuildAddonDao killerBuildAddonDao = new TxtFileKillerBuildAddonDao(TxtDataBasePath.KILLER_BUILD_ADDON);

  private final PowerDao powerDao = new TxtFilePowerDao(TxtDataBasePath.POWER);
  private final PowerAddonDao powerAddonDao = new TxtFilePowerAddonDao(TxtDataBasePath.POWER_ADDON);

  private final SurvivorDao survivorDao = new TxtFileSurvivorDao(TxtDataBasePath.SURVIVOR);
  private final SurvivorPerkDao survivorPerkDao = new TxtFileSurvivorPerkDao(TxtDataBasePath.SURVIVOR_PERK);

  private final SurvivorBuildDao survivorBuildDao = new TxtFileSurvivorBuildDao(TxtDataBasePath.SURVIVOR_BUILD);
  private final SurvivorBuildPerkDao survivorBuildPerkDao = new TxtFileSurvivorBuildPerkDao(TxtDataBasePath.SURVIVOR_BUILD_PERK);
  private final SurvivorBuildAddonDao survivorBuildAddonDao = new TxtFileSurvivorBuildAddonDao(TxtDataBasePath.SURVIVOR_BUILD_ADDON);

  @Override
  public ItemDao getItemDao() {
    return itemDao;
  }

  @Override
  public ItemAddonDao getItemAddonDao() {
    return itemAddonDao;
  }

  @Override
  public ItemItemAddonDao getItemItemAddonDao() {
    return itemItemAddonDao;
  }

  @Override
  public KillerBuildDao getKillerBuildDao() {
    return killerBuildDao;
  }

  @Override
  public KillerBuildPerkDao getKillerBuildPerkDao() {
    return killerBuildPerkDao;
  }

  @Override
  public KillerBuildAddonDao getKillerBuildAddonDao() {
    return killerBuildAddonDao;
  }

  @Override
  public KillerDao getKillerDao() {
    return killerDao;
  }

  @Override
  public KillerPerkDao getKillerPerkDao() {
    return killerPerkDao;
  }

  @Override
  public PowerDao getPowerDao() {
    return powerDao;
  }

  @Override
  public PowerAddonDao getPowerAddonDao() {
    return powerAddonDao;
  }

  @Override
  public SurvivorBuildDao getSurvivorBuildDao() {
    return survivorBuildDao;
  }

  @Override
  public SurvivorBuildPerkDao getSurvivorBuildPerkDao() {
    return survivorBuildPerkDao;
  }

  @Override
  public SurvivorBuildAddonDao getSurvivorBuildAddonDao() {
    return survivorBuildAddonDao;
  }

  @Override
  public SurvivorDao getSurvivorDao() {
    return survivorDao;
  }

  @Override
  public SurvivorPerkDao getSurvivorPerkDao() {
    return survivorPerkDao;
  }
}
