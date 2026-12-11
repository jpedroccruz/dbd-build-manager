package dao;

import java.util.ArrayList;

import model.Survivor;

public interface SurvivorDao {
  public ArrayList<Survivor> getAll();
  public Survivor findById(int id);
  public boolean create(Survivor survivor);
  public boolean update(Survivor survivor);
  public boolean delete(int id);
}
