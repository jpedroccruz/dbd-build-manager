package dao;

import java.util.ArrayList;
import model.ItemAddon;

public interface ItemAddonDao extends GenericDao<ItemAddon> {
  public ArrayList<ItemAddon> getByItemId(int itemId);
}
