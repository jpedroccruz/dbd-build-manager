
package dao.txtfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import dao.SurvivorPerkDao;
import model.SurvivorPerk;
import util.ErrorHandler;
import util.TxtDataBasePath;
import util.TxtFileUtil;

public class TxtFileSurvivorPerkDao implements SurvivorPerkDao {
  private List<String> readFile() {
    return ErrorHandler.handle(() ->
      Files.readAllLines(
        Paths.get(TxtDataBasePath.SURVIVOR_PERK),
        StandardCharsets.UTF_8
      )
    );
  }

  private int getNewId(ArrayList<SurvivorPerk> list) {
    int highestId = 0;

    for (SurvivorPerk perk : list) {
      if (perk.getId() > highestId) {
        highestId = perk.getId();
      }
    }

    return highestId + 1;
  }

  private boolean saveOnFile(ArrayList<SurvivorPerk> list) {
    return ErrorHandler.handle(() -> {
      try (PrintWriter pw = new PrintWriter(
        Files.newBufferedWriter(
          Paths.get(TxtDataBasePath.SURVIVOR_PERK),
          StandardCharsets.UTF_8
        )
      )) {
        pw.println("id|name|description|survivor_id|");

        for (SurvivorPerk perk : list) {
          pw.println(
            perk.getId() + "|" +
            TxtFileUtil.escape(perk.getName()) + "|" +
            TxtFileUtil.escape(perk.getDescription()) + "|" +
            (perk.getSurvivorId() == null ? "" : perk.getSurvivorId()) + "|"
          );
        }

        if (pw.checkError()) {
          throw new IOException("Failed to write on survivor perks file.");
        }

        return true;
      }
    });
  }

  @Override
  public ArrayList<SurvivorPerk> getAll() {
    List<String> lines = readFile();
    ArrayList<SurvivorPerk> perks = new ArrayList<>();

    for (int i = 1; i < lines.size(); i++) {
      if (lines.get(i).isBlank())
        continue;

      String[] data = lines.get(i).split("\\|", -1);


      int id = Integer.parseInt(data[0]);
      String name = data[1];
      String description = data[2];
      Integer survivorId = data[3].isBlank() ? null : Integer.parseInt(data[3].trim());

      SurvivorPerk perk = new SurvivorPerk(
        id, name, description, survivorId
      );

      perks.add(perk);
    }

    return perks;
  }

  @Override
  public ArrayList<SurvivorPerk> getBySurvivorId(int id) {
    ArrayList<SurvivorPerk> perks = new ArrayList<>();

    for (SurvivorPerk perk : getAll()) {
      if (perk.getSurvivorId() != null && perk.getSurvivorId() == id) {
        perks.add(perk);
      }
    }

    return perks;
  }

  @Override
  public SurvivorPerk findById(int id) {
    for (SurvivorPerk perk : getAll()) {
      if (perk.getId() == id) {
        return perk;
      }
    }

    return null;
  }

  @Override
  public boolean create(SurvivorPerk perk) {
    ArrayList<SurvivorPerk> perks = getAll();

    perk.setId(getNewId(perks));
    perks.add(perk);

    return saveOnFile(perks);
  }

  @Override
  public boolean update(SurvivorPerk newPerk) {
    ArrayList<SurvivorPerk> perks = getAll();

    for (SurvivorPerk perk : perks) {
      if (perk.getId() == newPerk.getId()) {
        perk.setName(newPerk.getName());
        perk.setDescription(newPerk.getDescription());
        perk.setSurvivorId(newPerk.getSurvivorId());

        return saveOnFile(perks);
      }
    }

    return false;
  }

  @Override
  public boolean delete(int id) {
    ArrayList<SurvivorPerk> perks = getAll();

    for (int i = 0; i < perks.size(); i++) {
      if (perks.get(i).getId() == id) {
        perks.remove(i);
        return saveOnFile(perks);
      }
    }

    return false;
  }
}
