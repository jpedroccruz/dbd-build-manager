
package dao;

import dao.txtfile.TxtFileDaoFactory;

public abstract class DaoFactory {
  private static DaoFactory instance;

  public static DaoFactory getDaoFactory() {
    if (instance == null)
      instance = new TxtFileDaoFactory();
    return instance;
  }

  public abstract ItemDao getItemDao();
  public abstract ItemAddonDao getItemAddonDao();
  public abstract ItemItemAddonDao getItemItemAddonDao();

  public abstract KillerDao getKillerDao();
  public abstract KillerBuildDao getKillerBuildDao();
  public abstract KillerBuildPerkDao getKillerBuildPerkDao();
  public abstract KillerBuildAddonDao getKillerBuildAddonDao();
  public abstract KillerPerkDao getKillerPerkDao();
  public abstract PowerDao getPowerDao();
  public abstract PowerAddonDao getPowerAddonDao();

  public abstract SurvivorDao getSurvivorDao();
  public abstract SurvivorBuildDao getSurvivorBuildDao();
  public abstract SurvivorBuildPerkDao getSurvivorBuildPerkDao();
  public abstract SurvivorBuildAddonDao getSurvivorBuildAddonDao();
  public abstract SurvivorPerkDao getSurvivorPerkDao();
}
