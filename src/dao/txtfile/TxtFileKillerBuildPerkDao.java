package dao.txtfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import dao.KillerBuildPerkDao;
import util.ErrorHandler;
import util.TxtDataBasePath;

public class TxtFileKillerBuildPerkDao implements KillerBuildPerkDao {
  private List<String> readFile() {
    return ErrorHandler.handle(() ->
      Files.readAllLines(
        Paths.get(TxtDataBasePath.KILLER_BUILD_PERK),
        StandardCharsets.UTF_8
      )
    );
  }

  private boolean saveOnFile(ArrayList<String[]> relations) {
    return ErrorHandler.handle(() -> {
      try (PrintWriter pw = new PrintWriter(
        Files.newBufferedWriter(
          Paths.get(TxtDataBasePath.KILLER_BUILD_PERK),
          StandardCharsets.UTF_8
        )
      )) {
        pw.println("build_id|perk_id|");

        for (String[] relation : relations) {
          pw.println(relation[0] + "|" + relation[1] + "|");
        }

        if (pw.checkError()) {
          throw new IOException("Failed to write on killer build perks file.");
        }

        return true;
      }
    });
  }

  private ArrayList<String[]> getAllRelations() {
    List<String> lines = readFile();
    ArrayList<String[]> relations = new ArrayList<>();

    for (int i = 1; i < lines.size(); i++) {
      if (lines.get(i).isBlank())
        continue;

      String[] data = lines.get(i).split("\\|", -1);


      relations.add(new String[] {
        data[0],
        data[1]
      });
    }

    return relations;
  }

  @Override
  public ArrayList<Integer> getPerkIdsByBuildId(int buildId) {
    ArrayList<Integer> perkIds = new ArrayList<>();

    for (String[] relation : getAllRelations()) {
      if (Integer.parseInt(relation[0]) == buildId) {
        perkIds.add(Integer.parseInt(relation[1]));
      }
    }

    return perkIds;
  }

  @Override
  public ArrayList<Integer> getBuildIdsByPerkId(int perkId) {
    ArrayList<Integer> buildIds = new ArrayList<>();

    for (String[] relation : getAllRelations()) {
      if (Integer.parseInt(relation[1]) == perkId) {
        buildIds.add(Integer.parseInt(relation[0]));
      }
    }

    return buildIds;
  }

  @Override
  public boolean create(int buildId, int perkId) {
    if (buildId <= 0 || perkId <= 0)
      throw new IllegalArgumentException("IDs need to be valid.");

    ArrayList<String[]> relations = getAllRelations();

    for (String[] relation : relations) {
      if (
        Integer.parseInt(relation[0]) == buildId &&
        Integer.parseInt(relation[1]) == perkId
      ) {
        return false;
      }
    }

    relations.add(new String[] {
      String.valueOf(buildId),
      String.valueOf(perkId)
    });

    return saveOnFile(relations);
  }

  @Override
  public boolean delete(int buildId, int perkId) {
    ArrayList<String[]> relations = getAllRelations();

    for (int i = 0; i < relations.size(); i++) {
      String[] relation = relations.get(i);

      if (
        Integer.parseInt(relation[0]) == buildId &&
        Integer.parseInt(relation[1]) == perkId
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
  public boolean deleteByPerkId(int perkId) {
    ArrayList<String[]> relations = getAllRelations();

    boolean removed = relations.removeIf(
      relation -> Integer.parseInt(relation[1]) == perkId
    );

    return removed && saveOnFile(relations);
  }
}
