package dao;

import java.util.ArrayList;

import model.KillerPerk;

public interface KillerPerkDao extends GenericDao<KillerPerk> {
  public ArrayList<KillerPerk> getByKillerId(int id);
}
