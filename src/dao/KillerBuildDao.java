package dao;

import java.util.ArrayList;
import model.KillerBuild;

public interface KillerBuildDao {
  public ArrayList<KillerBuild> getAll();
  public ArrayList<KillerBuild> getByKillerId(int killerId);
  public KillerBuild findById(int id);
  public boolean create(KillerBuild build);
  public boolean update(KillerBuild build);
  public boolean delete(int id);
}
