package dao;

import java.util.ArrayList;

import model.PowerAddon;

public interface PowerAddonDao {
  public ArrayList<PowerAddon> getByPowerId(int id);
  public ArrayList<PowerAddon> getAll();
  public PowerAddon findById(int id);
  public boolean create(PowerAddon addon);
  public boolean update(PowerAddon addon);
  public boolean delete(int id);
}
