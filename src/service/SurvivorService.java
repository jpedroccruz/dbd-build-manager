package service;

import java.util.ArrayList;

import dao.SurvivorBuildDao;
import dao.SurvivorDao;
import dao.SurvivorPerkDao;
import model.Survivor;
import model.SurvivorBuild;
import model.SurvivorPerk;
import util.exceptions.BusinessException;

public class SurvivorService {
  private final SurvivorDao dao;
  private final SurvivorPerkDao survivorPerkDao;
  private final SurvivorBuildDao survivorBuildDao;

  public SurvivorService(SurvivorDao dao, SurvivorPerkDao survivorPerkDao, SurvivorBuildDao survivorBuildDao) {
    this.dao = dao;
    this.survivorPerkDao = survivorPerkDao;
    this.survivorBuildDao = survivorBuildDao;
  }

  public ArrayList<Survivor> listAll() {
    return dao.getAll();
  }

  public Survivor findById(int id) {
    if (id <= 0)
      throw new BusinessException("ID needs to be valid.");
    return dao.findById(id);
  }

  public boolean create(Survivor survivor) {
    validateSurvivor(survivor, true);
    return dao.create(survivor);
  }

  public boolean update(Survivor survivor) {
    if (survivor == null)
      throw new BusinessException("Survivor needs to be valid.");
    if (survivor.getId() <= 0)
      throw new BusinessException("ID needs to be valid.");
    validateSurvivor(survivor, false);
    return dao.update(survivor);
  }

  public boolean delete(int id) {
    if (id <= 0)
      throw new BusinessException("ID needs to be valid.");

    Survivor survivor = dao.findById(id);
    if (survivor == null)
      return false;

    // 1. Apaga Builds primeiro (isso limpa os vínculos de perks/addons no SurvivorBuildDao)
    for (SurvivorBuild build : survivorBuildDao.getBySurvivorId(id)) {
      survivorBuildDao.delete(build.getId());
    }

    // 2. Apaga Perks vinculadas ao survivor
    for (SurvivorPerk perk : survivorPerkDao.getBySurvivorId(id)) {
      survivorPerkDao.delete(perk.getId());
    }

    // 3. Apaga o Survivor por último
    return dao.delete(id);
  }

  private void validateSurvivor(Survivor survivor, boolean isCreate) {
    if (survivor == null)
      throw new BusinessException("Survivor needs to be valid.");

    // Nome único (no update, ignora o próprio survivor)
    for (Survivor existing : dao.getAll()) {
      if (!isCreate && existing.getId() == survivor.getId())
        continue;
      if (existing.getName().equalsIgnoreCase(survivor.getName().trim()))
        throw new BusinessException("A survivor with this name already exists.");
    }
  }
}
