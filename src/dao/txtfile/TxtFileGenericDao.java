
package dao.txtfile;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import util.ErrorHandler;

public abstract class TxtFileGenericDao {
  public final String FILE_PATH;

  public TxtFileGenericDao(String FILE_PATH) {
    this.FILE_PATH = FILE_PATH;
  }

  public List<String> readFile() {
    return ErrorHandler.handle(() ->
      Files.readAllLines(
        Paths.get(FILE_PATH),
        StandardCharsets.UTF_8
      )
    );
  }
}
