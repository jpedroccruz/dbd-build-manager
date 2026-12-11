package service;

import java.util.ArrayList;

import dao.KillerBuildDao;
import dao.KillerDao;
import dao.KillerPerkDao;
import dao.PowerAddonDao;
import model.Killer;
import model.KillerBuild;
import model.KillerPerk;
import model.PowerAddon;

public class KillerBuildService {
  private final KillerBuildDao dao;
  private final KillerDao killerDao;
  private final KillerPerkDao killerPerkDao;
  private final PowerAddonDao powerAddonDao;

  public KillerBuildService(
      KillerBuildDao dao,
      KillerDao killerDao,
      KillerPerkDao killerPerkDao,
      PowerAddonDao powerAddonDao) {
    this.dao = dao;
    this.killerDao = killerDao;
    this.killerPerkDao = killerPerkDao;
    this.powerAddonDao = powerAddonDao;
  }

  public ArrayList<KillerBuild> listAll() {
    return dao.getAll();
  }

  public ArrayList<KillerBuild> listByKillerId(int killerId) {
    if (killerId <= 0)
      throw new IllegalArgumentException("Killer ID needs to be valid.");
    return dao.getByKillerId(killerId);
  }

  public KillerBuild findById(int id) {
    if (id <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    return dao.findById(id);
  }

  public boolean create(KillerBuild build) {
    validateBuild(build);
    return dao.create(build);
  }

  public boolean update(KillerBuild build) {
    if (build == null)
      throw new IllegalArgumentException("Build needs to be valid.");
    if (build.getId() <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    validateBuild(build);
    return dao.update(build);
  }

  public boolean delete(int id) {
    if (id <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    return dao.delete(id);
  }

  private void validateBuild(KillerBuild build) {
    if (build == null)
      throw new IllegalArgumentException("Build needs to be valid.");

    // Killer associado deve existir
    Killer killer = killerDao.findById(build.getKillerId());
    if (killer == null)
      throw new IllegalArgumentException("Associated killer does not exist.");

    // Todas as perks devem existir
    for (KillerPerk perk : build.getPerks()) {
      if (killerPerkDao.findById(perk.getId()) == null)
        throw new IllegalArgumentException("Perk does not exist: " + perk.getId());
    }

    // Todos os PowerAddons devem existir
    for (PowerAddon addon : build.getAddons()) {
      if (powerAddonDao.findById(addon.getId()) == null)
        throw new IllegalArgumentException("Power addon does not exist: " + addon.getId());
    }

    // PowerAddons devem pertencer ao Power do Killer da build
    int powerId = (killer.getPower() != null) ? killer.getPower().getId() : -1;
    for (PowerAddon addon : build.getAddons()) {
      if (addon.getPowerId() != powerId)
        throw new IllegalArgumentException(
          "Power addon does not belong to the killer's power: " + addon.getId());
    }
  }
}
