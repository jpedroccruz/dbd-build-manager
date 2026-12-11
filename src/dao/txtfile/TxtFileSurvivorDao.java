
package dao.txtfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import dao.DaoFactory;
import dao.SurvivorDao;
import model.Survivor;
import model.SurvivorPerk;
import util.ErrorHandler;
import util.TxtDataBasePath;
import util.TxtFileUtil;

public class TxtFileSurvivorDao implements SurvivorDao {
  private List<String> readFile() {
    return ErrorHandler.handle(() ->
      Files.readAllLines(
        Paths.get(TxtDataBasePath.SURVIVOR),
        StandardCharsets.UTF_8
      )
    );
  }

  private int getNewId(ArrayList<Survivor> list) {
    int highestId = 0;

    for (Survivor survivor : list) {
      if (survivor.getId() > highestId) {
        highestId = survivor.getId();
      }
    }

    return highestId + 1;
  }

  private boolean saveOnFile(ArrayList<Survivor> list) {
    return ErrorHandler.handle(() -> {
      try (PrintWriter pw = new PrintWriter(
        Files.newBufferedWriter(
          Paths.get(TxtDataBasePath.SURVIVOR),
          StandardCharsets.UTF_8
        )
      )) {
        pw.println("id|name|description|lore|chapter|isDLCCharacter|");

        for (Survivor survivor : list) {
          pw.println(
            survivor.getId() + "|" +
            TxtFileUtil.escape(survivor.getName()) + "|" +
            TxtFileUtil.escape(survivor.getDescription()) + "|" +
            TxtFileUtil.escape(survivor.getLore()) + "|" +
            TxtFileUtil.escape(survivor.getChapter()) + "|" +
            survivor.isDLCCharacter() + "|"
          );
        }

        if (pw.checkError()) {
          throw new IOException("Failed to write on survivors file.");
        }

        return true;
      }
    });
  }

  @Override
  public ArrayList<Survivor> getAll() {
    List<String> lines = readFile();
    ArrayList<Survivor> survivors = new ArrayList<>();

    for (int i = 1; i < lines.size(); i++) {
      if (lines.get(i).isBlank())
        continue;

      String[] data = lines.get(i).split("\\|", -1);


      int id = Integer.parseInt(data[0]);
      String name = data[1];
      String description = data[2];
      String lore = data[3];
      String chapter = data[4];
      boolean isDLCCharacter = Boolean.parseBoolean(data[5]);

      ArrayList<SurvivorPerk> perks = DaoFactory.getDaoFactory()
        .getSurvivorPerkDao()
        .getBySurvivorId(id);

      Survivor survivor = new Survivor(
        id, name, description, lore, chapter,
        isDLCCharacter, perks
      );

      survivors.add(survivor);
    }

    return survivors;
  }

  @Override
  public Survivor findById(int id) {
    for (Survivor survivor : getAll()) {
      if (survivor.getId() == id) {
        return survivor;
      }
    }

    return null;
  }

  @Override
  public boolean create(Survivor survivor) {
    ArrayList<Survivor> survivors = getAll();

    survivor.setId(getNewId(survivors));
    survivors.add(survivor);

    return saveOnFile(survivors);
  }

  @Override
  public boolean update(Survivor newSurvivor) {
    ArrayList<Survivor> survivors = getAll();

    for (Survivor survivor : survivors) {
      if (survivor.getId() == newSurvivor.getId()) {
        survivor.setName(newSurvivor.getName());
        survivor.setDescription(newSurvivor.getDescription());
        survivor.setLore(newSurvivor.getLore());
        survivor.setChapter(newSurvivor.getChapter());
        survivor.setDLCCharacter(newSurvivor.isDLCCharacter());

        return saveOnFile(survivors);
      }
    }

    return false;
  }

  @Override
  public boolean delete(int id) {
    ArrayList<Survivor> survivors = getAll();

    for (int i = 0; i < survivors.size(); i++) {
      if (survivors.get(i).getId() == id) {
        survivors.remove(i);
        return saveOnFile(survivors);
      }
    }

    return false;
  }
}
