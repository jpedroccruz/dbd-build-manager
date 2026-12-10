package util;

public class ErrorHandler {
  public static <T> T handle(ThrowingSupplier<T> action) {
    try {
      return action.get();
    } catch (Exception ex) {
      System.err.println("Error: " + ex.getMessage());
      throw new RuntimeException("Operation failed.", ex);
    }
  }
}
