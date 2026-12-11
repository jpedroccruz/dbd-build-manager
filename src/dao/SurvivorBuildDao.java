package dao;

import java.util.ArrayList;
import model.SurvivorBuild;

public interface SurvivorBuildDao {
  public ArrayList<SurvivorBuild> getAll();
  public ArrayList<SurvivorBuild> getBySurvivorId(int id);
  public SurvivorBuild findById(int id);
  public boolean create(SurvivorBuild build);
  public boolean update(SurvivorBuild build);
  public boolean delete(int id);
}
