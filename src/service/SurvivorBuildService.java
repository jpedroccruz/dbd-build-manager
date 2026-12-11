package service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import dao.ItemAddonDao;
import dao.ItemDao;
import dao.SurvivorBuildDao;
import dao.SurvivorDao;
import dao.SurvivorPerkDao;
import model.Item;
import model.ItemAddon;
import model.SurvivorBuild;
import model.SurvivorPerk;

public class SurvivorBuildService {
  private final SurvivorBuildDao dao;
  private final SurvivorDao survivorDao;
  private final SurvivorPerkDao survivorPerkDao;
  private final ItemDao itemDao;
  private final ItemAddonDao itemAddonDao;

  public SurvivorBuildService(
      SurvivorBuildDao dao,
      SurvivorDao survivorDao,
      SurvivorPerkDao survivorPerkDao,
      ItemDao itemDao,
      ItemAddonDao itemAddonDao) {
    this.dao = dao;
    this.survivorDao = survivorDao;
    this.survivorPerkDao = survivorPerkDao;
    this.itemDao = itemDao;
    this.itemAddonDao = itemAddonDao;
  }

  public ArrayList<SurvivorBuild> listAll() {
    return dao.getAll();
  }

  public ArrayList<SurvivorBuild> listBySurvivorId(int survivorId) {
    if (survivorId <= 0)
      throw new IllegalArgumentException("Survivor ID needs to be valid.");
    return dao.getBySurvivorId(survivorId);
  }

  public SurvivorBuild findById(int id) {
    if (id <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    return dao.findById(id);
  }

  public boolean create(SurvivorBuild build) {
    validateBuild(build);
    return dao.create(build);
  }

  public boolean update(SurvivorBuild build) {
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

  private void validateBuild(SurvivorBuild build) {
    if (build == null)
      throw new IllegalArgumentException("Build needs to be valid.");

    // Survivor associado deve existir
    if (survivorDao.findById(build.getSurvivorId()) == null)
      throw new IllegalArgumentException("Associated survivor does not exist.");

    // Todas as perks devem existir
    for (SurvivorPerk perk : build.getPerks()) {
      if (survivorPerkDao.findById(perk.getId()) == null)
        throw new IllegalArgumentException("Perk does not exist: " + perk.getId());
    }

    // Todos os ItemAddons devem existir
    for (ItemAddon addon : build.getAddons()) {
      if (itemAddonDao.findById(addon.getId()) == null)
        throw new IllegalArgumentException("Item addon does not exist: " + addon.getId());
    }

    // Item associado deve existir (caso tenha sido informado)
    // e os ItemAddons devem pertencer ao Item da build
    if (build.getItemId() > 0) {
      Item item = itemDao.findById(build.getItemId());
      if (item == null)
        throw new IllegalArgumentException("Associated item does not exist.");

      Set<Integer> itemAddonIds = new HashSet<>();
      for (ItemAddon addon : item.getAddons()) {
        itemAddonIds.add(addon.getId());
      }

      for (ItemAddon addon : build.getAddons()) {
        if (!itemAddonIds.contains(addon.getId()))
          throw new IllegalArgumentException(
            "Item addon does not belong to the selected item: " + addon.getId());
      }
    }
  }
}
