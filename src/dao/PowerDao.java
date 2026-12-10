package dao;

import model.Power;

public interface PowerDao {
  public Power getByKillerId(int id);
  public Power getById(int id);
  public boolean create(Power power);
  public boolean update(Power power);
  public boolean delete(int id);
}
