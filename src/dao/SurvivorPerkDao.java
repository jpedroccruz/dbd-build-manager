package dao;

import java.util.ArrayList;

import model.SurvivorPerk;

public interface SurvivorPerkDao {
  public ArrayList<SurvivorPerk> getBySurvivorId(int id);
  public ArrayList<SurvivorPerk> getAll();
  public SurvivorPerk findById(int id);
  public boolean create(SurvivorPerk perk);
  public boolean update(SurvivorPerk perk);
  public boolean delete(int id);
}
