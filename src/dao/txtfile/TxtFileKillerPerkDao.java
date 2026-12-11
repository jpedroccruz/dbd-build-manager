
package dao.txtfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import dao.KillerPerkDao;
import model.KillerPerk;
import util.ErrorHandler;
import util.TxtDataBasePath;
import util.TxtFileUtil;

public class TxtFileKillerPerkDao implements KillerPerkDao {
  private List<String> readFile() {
    return ErrorHandler.handle(() ->
      Files.readAllLines(
        Paths.get(TxtDataBasePath.KILLER_PERK),
        StandardCharsets.UTF_8
      )
    );
  }

  private int getNewId(ArrayList<KillerPerk> list) {
    int highestId = 0;

    for (KillerPerk perk : list) {
      if (perk.getId() > highestId) {
        highestId = perk.getId();
      }
    }

    return highestId + 1;
  }

  private boolean saveOnFile(ArrayList<KillerPerk> list) {
    return ErrorHandler.handle(() -> {
      try (PrintWriter pw = new PrintWriter(
        Files.newBufferedWriter(
          Paths.get(TxtDataBasePath.KILLER_PERK),
          StandardCharsets.UTF_8
        )
      )) {
        pw.println("id|name|description|killer_id|");

        for (KillerPerk perk : list) {
          pw.println(
            perk.getId() + "|" +
            TxtFileUtil.escape(perk.getName()) + "|" +
            TxtFileUtil.escape(perk.getDescription()) + "|" +
            (perk.getKillerId() == null ? "" : perk.getKillerId()) + "|"
          );
        }

        if (pw.checkError()) {
          throw new IOException("Failed to write on killer perks file.");
        }

        return true;
      }
    });
  }

  @Override
  public ArrayList<KillerPerk> getAll() {
    List<String> lines = readFile();
    ArrayList<KillerPerk> perks = new ArrayList<>();

    for (int i = 1; i < lines.size(); i++) {
      if (lines.get(i).isBlank())
        continue;

      String[] data = lines.get(i).split("\\|", -1);


      int id = Integer.parseInt(data[0]);
      String name = data[1];
      String description = data[2];
      Integer killerId = data[3].isBlank() ? null : Integer.parseInt(data[3].trim());

      KillerPerk perk = new KillerPerk(
        id, name, description, killerId
      );

      perks.add(perk);
    }

    return perks;
  }

  @Override
  public ArrayList<KillerPerk> getByKillerId(int id) {
    ArrayList<KillerPerk> perks = new ArrayList<>();

    for (KillerPerk perk : getAll()) {
      if (perk.getKillerId() != null && perk.getKillerId() == id) {
        perks.add(perk);
      }
    }

    return perks;
  }

  @Override
  public KillerPerk findById(int id) {
    for (KillerPerk perk : getAll()) {
      if (perk.getId() == id) {
        return perk;
      }
    }

    return null;
  }

  @Override
  public boolean create(KillerPerk perk) {
    ArrayList<KillerPerk> perks = getAll();

    perk.setId(getNewId(perks));
    perks.add(perk);

    return saveOnFile(perks);
  }

  @Override
  public boolean update(KillerPerk newPerk) {
    ArrayList<KillerPerk> perks = getAll();

    for (KillerPerk perk : perks) {
      if (perk.getId() == newPerk.getId()) {
        perk.setName(newPerk.getName());
        perk.setDescription(newPerk.getDescription());
        perk.setKillerId(newPerk.getKillerId());

        return saveOnFile(perks);
      }
    }

    return false;
  }

  @Override
  public boolean delete(int id) {
    ArrayList<KillerPerk> perks = getAll();

    for (int i = 0; i < perks.size(); i++) {
      if (perks.get(i).getId() == id) {
        perks.remove(i);
        return saveOnFile(perks);
      }
    }

    return false;
  }
}
