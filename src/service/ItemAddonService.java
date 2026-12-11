package service;

import java.util.ArrayList;

import dao.ItemAddonDao;
import dao.ItemDao;
import dao.ItemItemAddonDao;
import model.ItemAddon;

public class ItemAddonService {
  private final ItemAddonDao dao;
  private final ItemDao itemDao;
  private final ItemItemAddonDao itemItemAddonDao;

  public ItemAddonService(
      ItemAddonDao dao,
      ItemDao itemDao,
      ItemItemAddonDao itemItemAddonDao) {
    this.dao = dao;
    this.itemDao = itemDao;
    this.itemItemAddonDao = itemItemAddonDao;
  }

  public ArrayList<ItemAddon> listAll() {
    return dao.getAll();
  }

  public ArrayList<ItemAddon> listByItemId(int itemId) {
    if (itemId <= 0)
      throw new IllegalArgumentException("Item ID needs to be valid.");
    return dao.getByItemId(itemId);
  }

  public ItemAddon findById(int id) {
    if (id <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    return dao.findById(id);
  }

  public boolean create(ItemAddon addon) {
    validateAddon(addon);
    return dao.create(addon);
  }

  public boolean update(ItemAddon addon) {
    if (addon == null)
      throw new IllegalArgumentException("Addon needs to be valid.");
    if (addon.getId() <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    validateAddon(addon);
    return dao.update(addon);
  }

  public boolean delete(int id) {
    if (id <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    return dao.delete(id);
  }

  public ArrayList<Integer> listItemIdsByAddonId(int addonId) {
    if (addonId <= 0)
      throw new IllegalArgumentException("Addon ID needs to be valid.");
    return itemItemAddonDao.getItemIdsByAddonId(addonId);
  }

  // Substitui os Items vinculados ao addon pelos informados (vazio = nenhum)
  public boolean setItemLinks(int addonId, ArrayList<Integer> itemIds) {
    if (addonId <= 0)
      throw new IllegalArgumentException("Addon ID needs to be valid.");
    if (findById(addonId) == null)
      throw new IllegalArgumentException("Associated addon does not exist.");

    for (int itemId : itemIds) {
      if (itemDao.findById(itemId) == null)
        throw new IllegalArgumentException("Associated item does not exist: " + itemId);
    }

    itemItemAddonDao.deleteByAddonId(addonId);
    for (int itemId : itemIds) {
      if (!itemItemAddonDao.create(itemId, addonId))
        return false;
    }
    return true;
  }

  private void validateAddon(ItemAddon addon) {
    if (addon == null)
      throw new IllegalArgumentException("Addon needs to be valid.");

    // Todos os Items associados devem existir
    // (associações ficam na tabela de junção item-item_addon)
    if (addon.getId() > 0) {
      for (int itemId : itemItemAddonDao.getItemIdsByAddonId(addon.getId())) {
        if (itemDao.findById(itemId) == null)
          throw new IllegalArgumentException("Associated item does not exist: " + itemId);
      }
    }
  }
}
