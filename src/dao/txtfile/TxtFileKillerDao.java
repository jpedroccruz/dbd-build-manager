
package dao.txtfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import dao.DaoFactory;
import dao.KillerDao;
import model.Killer;
import model.KillerPerk;
import model.Power;
import model.enums.Difficulty;
import util.ErrorHandler;
import util.TxtDataBasePath;
import util.TxtFileUtil;

public class TxtFileKillerDao implements KillerDao {
  private List<String> readFile() {
    return ErrorHandler.handle(() ->
      Files.readAllLines(
        Paths.get(TxtDataBasePath.KILLER),
        StandardCharsets.UTF_8
      )
    );
  }

  private int getNewId(ArrayList<Killer> list) {
    int highestId = 0;

    for (Killer killer : list) {
      if (killer.getId() > highestId) {
        highestId = killer.getId();
      }
    }

    return highestId + 1;
  }

  private boolean saveOnFile(ArrayList<Killer> lista) {
    return ErrorHandler.handle(() -> {
      try (PrintWriter pw = new PrintWriter(
        Files.newBufferedWriter(
          Paths.get(TxtDataBasePath.KILLER),
          StandardCharsets.UTF_8
        )
      )) {
        pw.println("id|name|description|lore|chapter|isDLCCharacter|difficulty|speed|powerId|");

        for (Killer killer : lista) {
          pw.println(
            killer.getId() + "|" +
            TxtFileUtil.escape(killer.getName()) + "|" +
            TxtFileUtil.escape(killer.getDescription()) + "|" +
            TxtFileUtil.escape(killer.getLore()) + "|" +
            TxtFileUtil.escape(killer.getChapter()) + "|" +
            killer.isDLCCharacter() + "|" +
            killer.getDifficulty() + "|" +
            killer.getSpeed() + "|" +
            killer.getPower().getId() + "|"
          );
        }

        if (pw.checkError()) {
          throw new IOException("Failed to write on killers file.");
        }

        return true;
      }
    });
  }

  @Override
  public ArrayList<Killer> getAll() {
    List<String> lines = readFile();
    ArrayList<Killer> killers = new ArrayList<>();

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
      Difficulty difficulty = Difficulty.valueOf(data[6]);
      float speed = Float.parseFloat(data[7]);
      int powerId = Integer.parseInt(data[8]);

      Power power = DaoFactory.getDaoFactory()
        .getPowerDao()
        .findById(powerId);

      ArrayList<KillerPerk> perks = DaoFactory.getDaoFactory()
        .getKillerPerkDao()
        .getByKillerId(id);

      Killer killer = new Killer(
        id, name, description, lore, chapter,
        isDLCCharacter, difficulty, speed, power, perks
      );

      killers.add(killer);
    }

    return killers;
  }

  @Override
  public Killer findById(int killerId) {
    for (Killer killer : getAll()) {
      if (killer.getId() == killerId) {
        return killer;
      }
    }

    return null;
  }

  @Override
  public boolean create(Killer killer) {
    ArrayList<Killer> killers = getAll();

    killer.setId(getNewId(killers));
    killers.add(killer);

    return saveOnFile(killers);
  }

  @Override
  public boolean update(Killer newKiller) {
    ArrayList<Killer> killers = getAll();

    for (Killer killer : killers) {
      if (killer.getId() == newKiller.getId()) {
        killer.setName(newKiller.getName());
        killer.setDescription(newKiller.getDescription());
        killer.setLore(newKiller.getLore());
        killer.setChapter(newKiller.getChapter());
        killer.setDLCCharacter(newKiller.isDLCCharacter());
        killer.setDifficulty(newKiller.getDifficulty());
        killer.setSpeed(newKiller.getSpeed());
        killer.setPower(newKiller.getPower());

        return saveOnFile(killers);
      }
    }

    return false;
  }

  @Override
  public boolean delete(int id) {
    ArrayList<Killer> killers = getAll();

    for (int i = 0; i < killers.size(); i++) {
      if (killers.get(i).getId() == id) {
        killers.remove(i);
        return saveOnFile(killers);
      }
    }

    return false;
  }
}
