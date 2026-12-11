
package dao.txtfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import dao.DaoFactory;
import dao.PowerDao;
import model.Power;
import model.PowerAddon;
import util.ErrorHandler;
import util.TxtDataBasePath;
import util.TxtFileUtil;

public class TxtFilePowerDao implements PowerDao {
  private List<String> readFile() {
    return ErrorHandler.handle(() ->
      Files.readAllLines(
        Paths.get(TxtDataBasePath.POWER),
        StandardCharsets.UTF_8
      )
    );
  }

  private int getNewId(ArrayList<Power> list) {
    int highestId = 0;

    for (Power power : list) {
      if (power.getId() > highestId) {
        highestId = power.getId();
      }
    }

    return highestId + 1;
  }

  private boolean saveOnFile(ArrayList<Power> list) {
    return ErrorHandler.handle(() -> {
      try (PrintWriter pw = new PrintWriter(
        Files.newBufferedWriter(
          Paths.get(TxtDataBasePath.POWER),
          StandardCharsets.UTF_8
        )
      )) {
        pw.println("id|name|description|cooldown|killer_id|");

        for (Power power : list) {
          pw.println(
            power.getId() + "|" +
            TxtFileUtil.escape(power.getName()) + "|" +
            TxtFileUtil.escape(power.getDescription()) + "|" +
            (power.getCooldown() == null ? "" : power.getCooldown()) + "|" +
            power.getKillerId() + "|"
          );
        }

        if (pw.checkError()) {
          throw new IOException("Failed to write on powers file.");
        }

        return true;
      }
    });
  }

  public ArrayList<Power> getAll() {
    List<String> lines = readFile();
    ArrayList<Power> powers = new ArrayList<>();

    for (int i = 1; i < lines.size(); i++) {
      if (lines.get(i).isBlank())
        continue;

      String[] data = lines.get(i).split("\\|", -1);

      int id = Integer.parseInt(data[0]);
      String name = data[1];
      String description = data[2];
      Float cooldown = data[3].isBlank() ? null : Float.parseFloat(data[3].trim());
      int killerId = Integer.parseInt(data[4]);

      ArrayList<PowerAddon> addons = DaoFactory.getDaoFactory()
        .getPowerAddonDao()
        .getByPowerId(id);

      Power power = new Power(
        id, name, description, cooldown, killerId, addons
      );

      powers.add(power);
    }

    return powers;
  }

  @Override
  public Power getByKillerId(int id) {
    for (Power power : getAll()) {
      if (power.getKillerId() == id) {
        return power;
      }
    }

    return null;
  }

  @Override
  public Power findById(int id) {
    for (Power power : getAll()) {
      if (power.getId() == id) {
        return power;
      }
    }

    return null;
  }

  @Override
  public boolean create(Power power) {
    ArrayList<Power> powers = getAll();

    power.setId(getNewId(powers));
    powers.add(power);

    return saveOnFile(powers);
  }

  @Override
  public boolean update(Power newPower) {
    ArrayList<Power> powers = getAll();

    for (Power power : powers) {
      if (power.getId() == newPower.getId()) {
        power.setName(newPower.getName());
        power.setDescription(newPower.getDescription());
        power.setCooldown(newPower.getCooldown());
        power.setKillerId(newPower.getKillerId());

        return saveOnFile(powers);
      }
    }

    return false;
  }

  @Override
  public boolean delete(int id) {
    ArrayList<Power> powers = getAll();

    for (int i = 0; i < powers.size(); i++) {
      if (powers.get(i).getId() == id) {
        powers.remove(i);
        return saveOnFile(powers);
      }
    }

    return false;
  }
}
