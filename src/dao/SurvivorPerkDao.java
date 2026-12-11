package dao;

import java.util.ArrayList;

import model.SurvivorPerk;

public interface SurvivorPerkDao extends GenericDao<SurvivorPerk> {
  public ArrayList<SurvivorPerk> getBySurvivorId(int id);
}
