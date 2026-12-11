
package dao.txtfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import dao.ItemItemAddonDao;
import util.ErrorHandler;
import util.TxtDataBasePath;

public class TxtFileItemItemAddonDao implements ItemItemAddonDao {
  private List<String> readFile() {
    return ErrorHandler.handle(() ->
      Files.readAllLines(
        Paths.get(TxtDataBasePath.ITEM_ITEM_ADDON),
        StandardCharsets.UTF_8
      )
    );
  }

  private void saveOnFile(ArrayList<String[]> relations) {
    ErrorHandler.handle(() -> {
      try (PrintWriter pw = new PrintWriter(
        Files.newBufferedWriter(
          Paths.get(TxtDataBasePath.ITEM_ITEM_ADDON),
          StandardCharsets.UTF_8
        )
      )) {
        pw.println("item_id|item_addon_id|");

        for (String[] relation : relations) {
          pw.println(relation[0] + "|" + relation[1] + "|");
        }

        if (pw.checkError()) {
          throw new IOException("Error while saving item-addon relations.");
        }
      }

      return null;
    });
  }

  private ArrayList<String[]> getAllRelations() {
    List<String> lines = readFile();
    ArrayList<String[]> relations = new ArrayList<>();

    for (int i = 1; i < lines.size(); i++) {
      if (lines.get(i).isBlank()) {
        continue;
      }

      String[] data = lines.get(i).split("\\|", -1);


      relations.add(new String[] {
        data[0],
        data[1]
      });
    }

    return relations;
  }

  @Override
  public ArrayList<Integer> getAddonIdsByItemId(int itemId) {
    ArrayList<Integer> addonIds = new ArrayList<>();

    for (String[] relation : getAllRelations()) {
      if (Integer.parseInt(relation[0]) == itemId) {
        addonIds.add(Integer.parseInt(relation[1]));
      }
    }

    return addonIds;
  }

  @Override
  public ArrayList<Integer> getItemIdsByAddonId(int addonId) {
    ArrayList<Integer> itemIds = new ArrayList<>();

    for (String[] relation : getAllRelations()) {
      if (Integer.parseInt(relation[1]) == addonId) {
        itemIds.add(Integer.parseInt(relation[0]));
      }
    }

    return itemIds;
  }

  @Override
  public boolean create(int itemId, int addonId) {
    if (itemId <= 0 || addonId <= 0) {
      throw new IllegalArgumentException("IDs need to be valid.");
    }

    ArrayList<String[]> relations = getAllRelations();

    for (String[] relation : relations) {
      if (
        Integer.parseInt(relation[0]) == itemId &&
        Integer.parseInt(relation[1]) == addonId
      ) {
        return false;
      }
    }

    relations.add(new String[] {
      String.valueOf(itemId),
      String.valueOf(addonId)
    });

    saveOnFile(relations);
    return true;
  }

  @Override
  public boolean delete(int itemId, int addonId) {
    ArrayList<String[]> relations = getAllRelations();

    boolean removed = relations.removeIf(relation ->
      Integer.parseInt(relation[0]) == itemId &&
      Integer.parseInt(relation[1]) == addonId
    );

    if (removed) {
      saveOnFile(relations);
    }

    return removed;
  }

  @Override
  public boolean deleteByItemId(int itemId) {
    ArrayList<String[]> relations = getAllRelations();

    boolean removed = relations.removeIf(relation ->
      Integer.parseInt(relation[0]) == itemId
    );

    if (removed) {
      saveOnFile(relations);
    }

    return removed;
  }

  @Override
  public boolean deleteByAddonId(int addonId) {
    ArrayList<String[]> relations = getAllRelations();

    boolean removed = relations.removeIf(relation ->
      Integer.parseInt(relation[1]) == addonId
    );

    if (removed) {
      saveOnFile(relations);
    }

    return removed;
  }
}
