package dao;

import java.util.ArrayList;

public interface SurvivorBuildPerkDao {
  public ArrayList<Integer> getPerkIdsByBuildId(int buildId);
  public ArrayList<Integer> getBuildIdsByPerkId(int perkId);
  public boolean create(int buildId, int perkId);
  public boolean delete(int buildId, int perkId);
  public boolean deleteByBuildId(int buildId);
  public boolean deleteByPerkId(int perkId);
}
