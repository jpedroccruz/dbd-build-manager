package dao;

import java.util.ArrayList;

import model.PowerAddon;

public interface PowerAddonDao extends GenericDao<PowerAddon> {
  public ArrayList<PowerAddon> getByPowerId(int id);
}
