
package dao;

import dao.txtfile.TxtFileDaoFactory;

public abstract class DaoFactory {

  public static DaoFactory getDaoFactory() {
    return new TxtFileDaoFactory();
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
