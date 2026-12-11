
package dao.txtfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import dao.SurvivorBuildAddonDao;
import util.ErrorHandler;
import util.TxtDataBasePath;

public class TxtFileSurvivorBuildAddonDao implements SurvivorBuildAddonDao {
  private List<String> readFile() {
    return ErrorHandler.handle(() ->
      Files.readAllLines(
        Paths.get(TxtDataBasePath.SURVIVOR_BUILD_ADDON),
        StandardCharsets.UTF_8
      )
    );
  }

  private boolean saveOnFile(ArrayList<String[]> relations) {
    return ErrorHandler.handle(() -> {
      try (PrintWriter pw = new PrintWriter(
        Files.newBufferedWriter(
          Paths.get(TxtDataBasePath.SURVIVOR_BUILD_ADDON),
          StandardCharsets.UTF_8
        )
      )) {
        pw.println("build_id|addon_id|");

        for (String[] relation : relations) {
          pw.println(relation[0] + "|" + relation[1] + "|");
        }

        if (pw.checkError()) {
          throw new IOException("Failed to write on survivor build addons file.");
        }

        return true;
      }
    });
  }

  private ArrayList<String[]> getAllRelations() {
    List<String> lines = readFile();
    ArrayList<String[]> relations = new ArrayList<>();

    for (int i = 1; i < lines.size(); i++) {
      String[] data = lines.get(i).split("\\|", -1);


      relations.add(new String[] {
        data[0],
        data[1]
      });
    }

    return relations;
  }

  @Override
  public ArrayList<Integer> getAddonIdsByBuildId(int buildId) {
    ArrayList<Integer> addonIds = new ArrayList<>();

    for (String[] relation : getAllRelations()) {
      if (Integer.parseInt(relation[0]) == buildId) {
        addonIds.add(Integer.parseInt(relation[1]));
      }
    }

    return addonIds;
  }

  @Override
  public ArrayList<Integer> getBuildIdsByAddonId(int addonId) {
    ArrayList<Integer> buildIds = new ArrayList<>();

    for (String[] relation : getAllRelations()) {
      if (Integer.parseInt(relation[1]) == addonId) {
        buildIds.add(Integer.parseInt(relation[0]));
      }
    }

    return buildIds;
  }

  @Override
  public boolean create(int buildId, int addonId) {
    if (buildId <= 0 || addonId <= 0)
      throw new IllegalArgumentException("IDs need to be valid.");

    ArrayList<String[]> relations = getAllRelations();

    for (String[] relation : relations) {
      if (
        Integer.parseInt(relation[0]) == buildId &&
        Integer.parseInt(relation[1]) == addonId
      ) {
        return false;
      }
    }

    relations.add(new String[] {
      String.valueOf(buildId),
      String.valueOf(addonId)
    });

    return saveOnFile(relations);
  }

  @Override
  public boolean delete(int buildId, int addonId) {
    ArrayList<String[]> relations = getAllRelations();

    for (int i = 0; i < relations.size(); i++) {
      String[] relation = relations.get(i);

      if (
        Integer.parseInt(relation[0]) == buildId &&
        Integer.parseInt(relation[1]) == addonId
      ) {
        relations.remove(i);
        return saveOnFile(relations);
      }
    }

    return false;
  }

  @Override
  public boolean deleteByBuildId(int buildId) {
    ArrayList<String[]> relations = getAllRelations();

    boolean removed = relations.removeIf(
      relation -> Integer.parseInt(relation[0]) == buildId
    );

    return removed && saveOnFile(relations);
  }

  @Override
  public boolean deleteByAddonId(int addonId) {
    ArrayList<String[]> relations = getAllRelations();

    boolean removed = relations.removeIf(
      relation -> Integer.parseInt(relation[1]) == addonId
    );

    return removed && saveOnFile(relations);
  }
}
