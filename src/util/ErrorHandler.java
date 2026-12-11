package util;

import util.exceptions.BusinessException;
import util.exceptions.PersistenceException;

public class ErrorHandler {
  public static String handle(Exception exception) {
    if (exception instanceof BusinessException) {
      return exception.getMessage();
    }

    if (exception instanceof PersistenceException) {
      return "An error occurred while accessing the data.";
    }

    return "An unexpected error occurred.";
  }
}
