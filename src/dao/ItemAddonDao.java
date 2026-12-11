package dao;

import java.util.ArrayList;
import model.ItemAddon;

public interface ItemAddonDao {
  public ArrayList<ItemAddon> getByItemId(int itemId);
  public ArrayList<ItemAddon> getAll();
  public ItemAddon findById(int id);
  public boolean create(ItemAddon addon);
  public boolean update(ItemAddon addon);
  public boolean delete(int id);
}
