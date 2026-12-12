package util;

import util.exceptions.BusinessException;
import util.exceptions.PersistenceException;

public class ErrorHandler {
  public static String handle(Exception exception) {
    exception.printStackTrace();

    if (exception instanceof BusinessException) {
      return exception.getMessage();
    }

    if (exception instanceof PersistenceException) {
      return exception.getMessage();
    }

    return "An unexpected error occurred.";
  }
}
