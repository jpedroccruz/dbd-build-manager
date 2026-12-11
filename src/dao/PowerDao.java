package dao;

import model.Power;

public interface PowerDao extends GenericDao<Power> {
  public Power getByKillerId(int id);
}
