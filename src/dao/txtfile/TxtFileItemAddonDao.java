
package dao.txtfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import dao.DaoFactory;
import dao.ItemAddonDao;
import model.ItemAddon;
import model.enums.Rarity;
import util.DbWrapper;
import util.TxtDataBasePath;
import util.TxtFileUtil;
import util.exceptions.BusinessException;

public class TxtFileItemAddonDao extends TxtFileGenericDao implements ItemAddonDao {
  public TxtFileItemAddonDao(String FILE_PATH) {
    super(FILE_PATH);
  }

  private boolean saveOnFile(ArrayList<ItemAddon> addons) {
    return DbWrapper.handle(() -> {
      try (PrintWriter pw = new PrintWriter(
        Files.newBufferedWriter(
          Paths.get(TxtDataBasePath.ITEM_ADDON),
          StandardCharsets.UTF_8
        )
      )) {
        pw.println("id|name|description|rarity|");

        for (ItemAddon addon : addons) {
          pw.println(
            addon.getId() + "|" +
            TxtFileUtil.escape(addon.getName()) + "|" +
            TxtFileUtil.escape(addon.getDescription()) + "|" +
            addon.getRarity().name() + "|"
          );
        }

        if (pw.checkError()) {
          throw new IOException("Error while saving item addons.");
        }

        return true;
      }
    });
  }

  private int getNewId(ArrayList<ItemAddon> addons) {
    int newId = 1;

    for (ItemAddon addon : addons) {
      if (addon.getId() >= newId) {
        newId = addon.getId() + 1;
      }
    }

    return newId;
  }

  @Override
  public ArrayList<ItemAddon> getAll() {
    List<String> lines = readFile();
    ArrayList<ItemAddon> addons = new ArrayList<>();

    for (int i = 1; i < lines.size(); i++) {
      if (lines.get(i).isBlank()) {
        continue;
      }

      String[] data = lines.get(i).split("\\|", -1);

      addons.add(new ItemAddon(
        Integer.parseInt(data[0]),
        data[1],
        data[2],
        Rarity.valueOf(data[3])
      ));
    }

    return addons;
  }

  @Override
  public ItemAddon findById(int id) {
    for (ItemAddon addon : getAll()) {
      if (addon.getId() == id) {
        return addon;
      }
    }

    return null;
  }

  @Override
  public ArrayList<ItemAddon> getByItemId(int itemId) {
    ArrayList<ItemAddon> addons = new ArrayList<>();

    ArrayList<Integer> addonIds = DaoFactory.getDaoFactory()
      .getItemItemAddonDao()
      .getAddonIdsByItemId(itemId);

    for (int addonId : addonIds) {
      ItemAddon addon = findById(addonId);

      if (addon != null) {
        addons.add(addon);
      }
    }

    return addons;
  }

  @Override
  public boolean create(ItemAddon addon) {
    if (addon == null) {
      throw new BusinessException("Addon needs to be valid.");
    }

    ArrayList<ItemAddon> addons = getAll();

    addon.setId(getNewId(addons));
    addons.add(addon);

    return saveOnFile(addons);
  }

  @Override
  public boolean update(ItemAddon updatedAddon) {
    if (updatedAddon == null) {
      throw new BusinessException("Addon needs to be valid.");
    }

    ArrayList<ItemAddon> addons = getAll();

    for (int i = 0; i < addons.size(); i++) {
      if (addons.get(i).getId() == updatedAddon.getId()) {
        addons.set(i, updatedAddon);
        return saveOnFile(addons);
      }
    }

    return false;
  }

  @Override
  public boolean delete(int id) {
    ArrayList<ItemAddon> addons = getAll();

    boolean removed = addons.removeIf(addon -> addon.getId() == id);

    if (removed) {
      if (!saveOnFile(addons)) {
        return false;
      }

      DaoFactory.getDaoFactory()
        .getItemItemAddonDao()
        .deleteByAddonId(id);
    }

    return removed;
  }
}
