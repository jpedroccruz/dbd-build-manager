package dao;

import java.util.ArrayList;

import model.Killer;

public interface KillerDao {
  public ArrayList<Killer> getAll();
  public Killer findById(int id);
  public boolean create(Killer killer);
  public boolean update(Killer killer);
  public boolean delete(int id);
}
