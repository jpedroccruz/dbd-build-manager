package dao;

import java.util.ArrayList;

public interface GenericDao<T> {
  public ArrayList<T> getAll();
  public T findById(int id);
  public boolean create(T t);
  public boolean update(T t);
  public boolean delete(int id);
}
