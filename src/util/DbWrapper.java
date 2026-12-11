package util;

import util.exceptions.PersistenceException;

public class DbWrapper {
  public static <T> T handle(ThrowingSupplier<T> action) {
    try {
      return action.get();
    } catch (Exception ex) {
      System.err.println("Error: " + ex.getMessage());
      throw new PersistenceException("Operation failed.", ex);
    }
  }
}
