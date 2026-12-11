package service;

import java.util.ArrayList;

import dao.SurvivorDao;
import dao.SurvivorPerkDao;
import model.SurvivorPerk;

public class SurvivorPerkService {
  private final SurvivorPerkDao dao;
  private final SurvivorDao survivorDao;

  public SurvivorPerkService(SurvivorPerkDao dao, SurvivorDao survivorDao) {
    this.dao = dao;
    this.survivorDao = survivorDao;
  }

  public ArrayList<SurvivorPerk> listAll() {
    return dao.getAll();
  }

  public ArrayList<SurvivorPerk> listBySurvivorId(int survivorId) {
    if (survivorId <= 0)
      throw new IllegalArgumentException("Survivor ID needs to be valid.");
    return dao.getBySurvivorId(survivorId);
  }

  public SurvivorPerk findById(int id) {
    if (id <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    return dao.findById(id);
  }

  public boolean create(SurvivorPerk perk) {
    validatePerk(perk);
    return dao.create(perk);
  }

  public boolean update(SurvivorPerk perk) {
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

  private void validatePerk(SurvivorPerk perk) {
    if (perk == null)
      throw new IllegalArgumentException("Perk needs to be valid.");

    // Se não for universal (survivorId != null), o Survivor associado deve existir
    if (perk.getSurvivorId() != null && survivorDao.findById(perk.getSurvivorId()) == null)
      throw new IllegalArgumentException("Associated survivor does not exist.");
  }
}
