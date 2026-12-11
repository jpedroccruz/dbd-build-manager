package service;

import java.util.ArrayList;

import dao.KillerDao;
import dao.KillerPerkDao;
import model.KillerPerk;

public class KillerPerkService {
  private final KillerPerkDao dao;
  private final KillerDao killerDao;

  public KillerPerkService(KillerPerkDao dao, KillerDao killerDao) {
    this.dao = dao;
    this.killerDao = killerDao;
  }

  public ArrayList<KillerPerk> listAll() {
    return dao.getAll();
  }

  public ArrayList<KillerPerk> listByKillerId(int killerId) {
    if (killerId <= 0)
      throw new IllegalArgumentException("Killer ID needs to be valid.");
    return dao.getByKillerId(killerId);
  }

  public KillerPerk findById(int id) {
    if (id <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    return dao.findById(id);
  }

  public boolean create(KillerPerk perk) {
    validatePerk(perk);
    return dao.create(perk);
  }

  public boolean update(KillerPerk perk) {
    if (perk == null)
      throw new IllegalArgumentException("Perk needs to be valid.");
    if (perk.getId() <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    validatePerk(perk);
    return dao.update(perk);
  }

  public boolean delete(int id) {
    if (id <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    return dao.delete(id);
  }

  private void validatePerk(KillerPerk perk) {
    if (perk == null)
      throw new IllegalArgumentException("Perk needs to be valid.");

    // Se não for universal (killerId != null), o Killer associado deve existir
    if (perk.getKillerId() != null && killerDao.findById(perk.getKillerId()) == null)
      throw new IllegalArgumentException("Associated killer does not exist.");
  }
}
