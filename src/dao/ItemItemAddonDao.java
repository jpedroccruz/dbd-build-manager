
package dao;

import java.util.ArrayList;

public interface ItemItemAddonDao {
  public ArrayList<Integer> getAddonIdsByItemId(int itemId);
  public ArrayList<Integer> getItemIdsByAddonId(int addonId);
  public boolean create(int itemId, int addonId);
  public boolean delete(int itemId, int addonId);
  public boolean deleteByItemId(int itemId);
  public boolean deleteByAddonId(int addonId);
}
