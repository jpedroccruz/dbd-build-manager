package service;

import java.util.ArrayList;

import dao.ItemDao;
import model.Item;

public class ItemService {
  private final ItemDao dao;

  public ItemService(ItemDao dao) {
    this.dao = dao;
  }

  public ArrayList<Item> listAll() {
    return dao.getAll();
  }

  public Item findById(int id) {
    if (id <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    return dao.findById(id);
  }

  public boolean create(Item item) {
    validateItem(item, true);
    return dao.create(item);
  }

  public boolean update(Item item) {
    if (item == null)
      throw new IllegalArgumentException("Item needs to be valid.");
    if (item.getId() <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    validateItem(item, false);
    return dao.update(item);
  }

  public boolean delete(int id) {
    if (id <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    return dao.delete(id);
  }

  private void validateItem(Item item, boolean isCreate) {
    if (item == null)
      throw new IllegalArgumentException("Item needs to be valid.");

    // Nome único (no update, ignora o próprio item)
    for (Item existing : dao.getAll()) {
      if (!isCreate && existing.getId() == item.getId())
        continue;
      if (existing.getName().equalsIgnoreCase(item.getName().trim()))
        throw new IllegalArgumentException("An item with this name already exists.");
    }
  }
}
