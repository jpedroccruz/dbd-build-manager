package service;

import java.util.ArrayList;

import dao.KillerBuildDao;
import dao.KillerDao;
import dao.KillerPerkDao;
import dao.PowerAddonDao;
import model.Killer;
import model.KillerBuild;
import model.KillerPerk;
import model.Power;
import model.PowerAddon;

public class KillerService {
  private final KillerDao killerDao;
  private final PowerService powerService;
  private final KillerPerkDao killerPerkDao;
  private final KillerBuildDao killerBuildDao;
  private final PowerAddonDao powerAddonDao;

  public KillerService(
      KillerDao killerDao,
      PowerService powerService,
      KillerPerkDao killerPerkDao,
      KillerBuildDao killerBuildDao,
      PowerAddonDao powerAddonDao) {
    this.killerDao = killerDao;
    this.powerService = powerService;
    this.killerPerkDao = killerPerkDao;
    this.killerBuildDao = killerBuildDao;
    this.powerAddonDao = powerAddonDao;
  }

  public ArrayList<Killer> listAll() {
    return killerDao.getAll();
  }

  public Killer findById(int id) {
    if (id <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    return killerDao.findById(id);
  }

  public boolean create(Killer killer) {
    validateKiller(killer, true);

    if (!powerService.create(killer.getPower()))
      return false;

    boolean created = killerDao.create(killer);
    if (!created) {
      powerService.delete(killer.getPower().getId());
      return false;
    }

    killer.getPower().setKillerId(killer.getId());
    powerService.update(killer.getPower());

    return true;
  }

  public boolean update(Killer killer) {
    if (killer == null)
      throw new IllegalArgumentException("Killer needs to be valid.");

    validateKiller(killer, false);

    killer.getPower().setKillerId(killer.getId());

    if (!powerService.update(killer.getPower()))
      return false;

    return killerDao.update(killer);
  }

  public boolean delete(int id) {
    if (id <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");

    Killer killer = killerDao.findById(id);
    if (killer == null)
      return false;

    for (KillerBuild build : killerBuildDao.getByKillerId(id)) {
      killerBuildDao.delete(build.getId());
    }

    for (KillerPerk perk : killerPerkDao.getByKillerId(id)) {
      killerPerkDao.delete(perk.getId());
    }

    Power power = killer.getPower();
    if (power != null) {
      for (PowerAddon addon : powerAddonDao.getByPowerId(power.getId())) {
        powerAddonDao.delete(addon.getId());
      }
    }

    // Killer antes do Power: TxtFileKillerDao.getAll() monta cada Killer com
    // seu Power, entao o Power so pode ser apagado depois do Killer.
    if (!killerDao.delete(id))
      return false;

    if (power != null)
      powerService.delete(power.getId());

    return true;
  }

  private void validateKiller(Killer killer, boolean isCreate) {
    if (killer == null)
      throw new IllegalArgumentException("Killer needs to be valid.");

    if (killer.getPower() == null)
      throw new IllegalArgumentException("Killer must have an associated power.");

    if (!isCreate && killer.getPower().getId() <= 0)
      throw new IllegalArgumentException("Killer must have an associated power.");

    for (Killer existing : killerDao.getAll()) {
      if (!isCreate && existing.getId() == killer.getId())
        continue;
      if (existing.getName().equalsIgnoreCase(killer.getName().trim()))
        throw new IllegalArgumentException("A killer with this name already exists.");
    }
  }
}
