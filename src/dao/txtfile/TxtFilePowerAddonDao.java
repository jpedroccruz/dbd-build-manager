
package dao.txtfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import dao.PowerAddonDao;
import model.PowerAddon;
import model.enums.Rarity;
import util.ErrorHandler;
import util.TxtDataBasePath;
import util.TxtFileUtil;

public class TxtFilePowerAddonDao implements PowerAddonDao {
  private List<String> readFile() {
    return ErrorHandler.handle(() ->
      Files.readAllLines(
        Paths.get(TxtDataBasePath.POWER_ADDON),
        StandardCharsets.UTF_8
      )
    );
  }

  private int getNewId(ArrayList<PowerAddon> list) {
    int highestId = 0;

    for (PowerAddon addon : list) {
      if (addon.getId() > highestId) {
        highestId = addon.getId();
      }
    }

    return highestId + 1;
  }

  private boolean saveOnFile(ArrayList<PowerAddon> list) {
    return ErrorHandler.handle(() -> {
      try (PrintWriter pw = new PrintWriter(
        Files.newBufferedWriter(
          Paths.get(TxtDataBasePath.POWER_ADDON),
          StandardCharsets.UTF_8
        )
      )) {
        pw.println("id|name|description|rarity|power_id|");

        for (PowerAddon addon : list) {
          pw.println(
            addon.getId() + "|" +
            TxtFileUtil.escape(addon.getName()) + "|" +
            TxtFileUtil.escape(addon.getDescription()) + "|" +
            addon.getRarity() + "|" +
            addon.getPowerId() + "|"
          );
        }

        if (pw.checkError()) {
          throw new IOException("Failed to write on power addons file.");
        }

        return true;
      }
    });
  }

  @Override
  public ArrayList<PowerAddon> getAll() {
    List<String> lines = readFile();
    ArrayList<PowerAddon> addons = new ArrayList<>();

    for (int i = 1; i < lines.size(); i++) {
      if (lines.get(i).isBlank())
        continue;

      String[] data = lines.get(i).split("\\|", -1);


      int id = Integer.parseInt(data[0]);
      String name = data[1];
      String description = data[2];
      Rarity rarity = Rarity.valueOf(data[3]);
      int powerId = Integer.parseInt(data[4]);

      PowerAddon addon = new PowerAddon(
        id, name, description, rarity, powerId
      );

      addons.add(addon);
    }

    return addons;
  }

  @Override
  public ArrayList<PowerAddon> getByPowerId(int id) {
    ArrayList<PowerAddon> addons = new ArrayList<>();

    for (PowerAddon addon : getAll()) {
      if (addon.getPowerId() == id) {
        addons.add(addon);
      }
    }

    return addons;
  }

  @Override
  public PowerAddon findById(int id) {
    for (PowerAddon addon : getAll()) {
      if (addon.getId() == id) {
        return addon;
      }
    }

    return null;
  }

  @Override
  public boolean create(PowerAddon addon) {
    ArrayList<PowerAddon> addons = getAll();

    addon.setId(getNewId(addons));
    addons.add(addon);

    return saveOnFile(addons);
  }

  @Override
  public boolean update(PowerAddon newAddon) {
    ArrayList<PowerAddon> addons = getAll();

    for (PowerAddon addon : addons) {
      if (addon.getId() == newAddon.getId()) {
        addon.setName(newAddon.getName());
        addon.setDescription(newAddon.getDescription());
        addon.setRarity(newAddon.getRarity());
        addon.setPowerId(newAddon.getPowerId());

        return saveOnFile(addons);
      }
    }

    return false;
  }

  @Override
  public boolean delete(int id) {
    ArrayList<PowerAddon> addons = getAll();

    for (int i = 0; i < addons.size(); i++) {
      if (addons.get(i).getId() == id) {
        addons.remove(i);
        return saveOnFile(addons);
      }
    }

    return false;
  }
}
