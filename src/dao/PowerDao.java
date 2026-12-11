package dao;

import java.util.ArrayList;

import model.Power;

public interface PowerDao {
  public Power getByKillerId(int id);
  public Power findById(int id);
  public ArrayList<Power> getAll();
  public boolean create(Power power);
  public boolean update(Power power);
  public boolean delete(int id);
}
