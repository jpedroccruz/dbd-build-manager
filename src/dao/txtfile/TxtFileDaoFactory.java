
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

public class TxtFileDaoFactory extends DaoFactory {
  private final ItemDao itemDao = new TxtFileItemDao();
  private final ItemAddonDao itemAddonDao = new TxtFileItemAddonDao();
  private final ItemItemAddonDao itemItemAddonDao = new TxtFileItemItemAddonDao();

  private final KillerDao killerDao = new TxtFileKillerDao();
  private final KillerBuildDao killerBuildDao = new TxtFileKillerBuildDao();
  private final KillerBuildPerkDao killerBuildPerkDao = new TxtFileKillerBuildPerkDao();
  private final KillerBuildAddonDao killerBuildAddonDao = new TxtFileKillerBuildAddonDao();
  private final KillerPerkDao killerPerkDao = new TxtFileKillerPerkDao();
  private final PowerDao powerDao = new TxtFilePowerDao();
  private final PowerAddonDao powerAddonDao = new TxtFilePowerAddonDao();

  private final SurvivorDao survivorDao = new TxtFileSurvivorDao();
  private final SurvivorPerkDao survivorPerkDao = new TxtFileSurvivorPerkDao();
  private final SurvivorBuildDao survivorBuildDao = new TxtFileSurvivorBuildDao();
  private final SurvivorBuildPerkDao survivorBuildPerkDao = new TxtFileSurvivorBuildPerkDao();
  private final SurvivorBuildAddonDao survivorBuildAddonDao = new TxtFileSurvivorBuildAddonDao();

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
