package dao;

import java.util.ArrayList;
import model.Item;

public interface ItemDao {
  public ArrayList<Item> getAll();
  public Item getById(int id);
  public boolean create(Item item);
  public boolean update(Item item);
  public boolean delete(int id);
  public boolean deleteByItemId(int id);
}
