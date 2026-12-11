package dao;

import java.util.ArrayList;
import model.SurvivorBuild;

public interface SurvivorBuildDao extends GenericDao<SurvivorBuild> {
  public ArrayList<SurvivorBuild> getBySurvivorId(int id);
}
