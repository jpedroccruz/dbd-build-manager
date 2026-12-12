
package dao.txtfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import dao.DaoFactory;
import dao.ItemDao;
import model.Item;
import model.ItemAddon;
import model.enums.Rarity;
import util.DbWrapper;
import util.TxtDataBasePath;
import util.TxtFileUtil;
import util.exceptions.BusinessException;

public class TxtFileItemDao extends TxtFileGenericDao implements ItemDao {
  public TxtFileItemDao(String FILE_PATH) {
    super(FILE_PATH);
  }

  private boolean saveOnFile(ArrayList<Item> items) {
    return DbWrapper.handle(() -> {
      try (PrintWriter pw = new PrintWriter(
        Files.newBufferedWriter(
          Paths.get(TxtDataBasePath.ITEM),
          StandardCharsets.UTF_8
        )
      )) {
        pw.println("id|name|description|charges|rarity|");

        for (Item item : items) {
          pw.println(
            item.getId() + "|" +
            TxtFileUtil.escape(item.getName()) + "|" +
            TxtFileUtil.escape(item.getDescription()) + "|" +
            item.getCharges() + "|" +
            item.getRarity().name() + "|"
          );
        }

        if (pw.checkError()) {
          throw new IOException("Error while saving items.");
        }

        return true;
      }
    });
  }

  private int getNewId(ArrayList<Item> items) {
    int newId = 1;

    for (Item item : items) {
      if (item.getId() >= newId) {
        newId = item.getId() + 1;
      }
    }

    return newId;
  }

  @Override
  public ArrayList<Item> getAll() {
    List<String> lines = readFile();
    ArrayList<Item> items = new ArrayList<>();

    for (int i = 1; i < lines.size(); i++) {
      if (lines.get(i).isBlank()) {
        continue;
      }

      String[] data = lines.get(i).split("\\|", -1);

      int id = Integer.parseInt(data[0]);

      ArrayList<Integer> addonIds = DaoFactory.getDaoFactory()
        .getItemItemAddonDao()
        .getAddonIdsByItemId(id);

      ArrayList<ItemAddon> addons = new ArrayList<>();

      for (int addonId : addonIds) {
        ItemAddon addon = DaoFactory.getDaoFactory()
          .getItemAddonDao()
          .findById(addonId);

        if (addon != null) {
          addons.add(addon);
        }
      }

      items.add(new Item(
        id,
        data[1],
        data[2],
        Integer.parseInt(data[3]),
        Rarity.valueOf(data[4]),
        addons
      ));
    }

    return items;
  }

  @Override
  public Item findById(int id) {
    for (Item item : getAll()) {
      if (item.getId() == id) {
        return item;
      }
    }

    return null;
  }

  @Override
  public boolean create(Item item) {
    if (item == null) {
      throw new BusinessException("Item needs to be valid.");
    }

    ArrayList<Item> items = getAll();

    item.setId(getNewId(items));
    items.add(item);

    if (!saveOnFile(items)) {
      return false;
    }

    DaoFactory.getDaoFactory()
      .getItemItemAddonDao()
      .deleteByItemId(item.getId());

    for (ItemAddon addon : item.getAddons()) {
      DaoFactory.getDaoFactory()
        .getItemItemAddonDao()
        .create(item.getId(), addon.getId());
    }

    return true;
  }

  @Override
  public boolean update(Item updatedItem) {
    if (updatedItem == null) {
      throw new BusinessException("Item needs to be valid.");
    }

    ArrayList<Item> items = getAll();

    for (int i = 0; i < items.size(); i++) {
      if (items.get(i).getId() == updatedItem.getId()) {
        items.set(i, updatedItem);

        if (!saveOnFile(items)) {
          return false;
        }

        DaoFactory.getDaoFactory()
          .getItemItemAddonDao()
          .deleteByItemId(updatedItem.getId());

        for (ItemAddon addon : updatedItem.getAddons()) {
          DaoFactory.getDaoFactory()
            .getItemItemAddonDao()
            .create(updatedItem.getId(), addon.getId());
        }

        return true;
      }
    }

    return false;
  }

  @Override
  public boolean delete(int id) {
    ArrayList<Item> items = getAll();

    boolean removed = items.removeIf(item -> item.getId() == id);

    if (removed) {
      if (!saveOnFile(items)) {
        return false;
      }

      DaoFactory.getDaoFactory()
        .getItemItemAddonDao()
        .deleteByItemId(id);
    }

    return removed;
  }
}
