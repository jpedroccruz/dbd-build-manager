package util;

import util.exceptions.PersistenceException;

public class DbWrapper {
  public static <T> T handle(ThrowingSupplier<T> action) {
    try {
      return action.get();
    } catch (Exception exception) {
      throw new PersistenceException("Database problem found: " + exception.getMessage());
    }
  }
}
