package dao;

import java.util.ArrayList;

public interface SurvivorBuildAddonDao {
  public ArrayList<Integer> getAddonIdsByBuildId(int buildId);
  public ArrayList<Integer> getBuildIdsByAddonId(int addonId);
  public boolean create(int buildId, int addonId);
  public boolean delete(int buildId, int addonId);
  public boolean deleteByBuildId(int buildId);
  public boolean deleteByAddonId(int addonId);
}
