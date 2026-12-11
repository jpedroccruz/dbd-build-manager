package dao;

import java.util.ArrayList;
import model.KillerBuild;

public interface KillerBuildDao extends GenericDao<KillerBuild> {
  public ArrayList<KillerBuild> getByKillerId(int killerId);
}
