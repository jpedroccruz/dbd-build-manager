package dao;

import java.util.ArrayList;

import model.KillerPerk;

public interface KillerPerkDao {
  public ArrayList<KillerPerk> getByKillerId(int id);
  public ArrayList<KillerPerk> getAll();
  public KillerPerk getById(int id);
  public boolean create(KillerPerk perk);
  public boolean update(KillerPerk perk);
  public boolean delete(int id);
}
