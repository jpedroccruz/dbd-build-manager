
package dao.txtfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import dao.DaoFactory;
import dao.SurvivorBuildDao;
import dao.SurvivorBuildPerkDao;
import dao.SurvivorBuildAddonDao;
import dao.SurvivorPerkDao;
import dao.ItemAddonDao;
import model.SurvivorBuild;
import model.SurvivorPerk;
import model.ItemAddon;
import util.ErrorHandler;
import util.TxtDataBasePath;
import util.TxtFileUtil;

public class TxtFileSurvivorBuildDao implements SurvivorBuildDao {

  private List<String> readFile() {
    return ErrorHandler.handle(() ->
      Files.readAllLines(
        Paths.get(TxtDataBasePath.SURVIVOR_BUILD),
        StandardCharsets.UTF_8
      )
    );
  }

  private int getNewId(ArrayList<SurvivorBuild> builds) {
    int highestId = 0;

    for (SurvivorBuild build : builds) {
      if (build.getId() > highestId)
        highestId = build.getId();
    }

    return highestId + 1;
  }

  private boolean saveOnFile(ArrayList<SurvivorBuild> builds) {
    return ErrorHandler.handle(() -> {
      try (PrintWriter pw = new PrintWriter(
        Files.newBufferedWriter(
          Paths.get(TxtDataBasePath.SURVIVOR_BUILD),
          StandardCharsets.UTF_8
        )
      )) {
        pw.println("id|title|description|survivor_id|item_id|");

        for (SurvivorBuild build : builds) {
          pw.println(
            build.getId() + "|" +
            TxtFileUtil.escape(build.getTitle()) + "|" +
            TxtFileUtil.escape(build.getDescription()) + "|" +
            build.getSurvivorId() + "|" +
            build.getItemId() + "|"
          );
        }

        if (pw.checkError()) {
          throw new IOException("Failed to write on survivor builds file.");
        }

        return true;
      }
    });
  }

  private SurvivorBuild buildFromData(String[] data) {
    int id = Integer.parseInt(data[0]);
    String title = data[1];
    String description = data[2];
    int survivorId = Integer.parseInt(data[3]);
    int itemId = Integer.parseInt(data[4]);

    DaoFactory factory = DaoFactory.getDaoFactory();

    SurvivorBuildPerkDao buildPerkDao = factory.getSurvivorBuildPerkDao();
    SurvivorBuildAddonDao buildAddonDao = factory.getSurvivorBuildAddonDao();
    SurvivorPerkDao perkDao = factory.getSurvivorPerkDao();
    ItemAddonDao addonDao = factory.getItemAddonDao();

    ArrayList<SurvivorPerk> perks = new ArrayList<>();

    for (int perkId : buildPerkDao.getPerkIdsByBuildId(id)) {
      SurvivorPerk perk = perkDao.findById(perkId);

      if (perk == null)
        throw new IllegalStateException("Perk not found: " + perkId);

      perks.add(perk);
    }

    ArrayList<ItemAddon> addons = new ArrayList<>();

    for (int addonId : buildAddonDao.getAddonIdsByBuildId(id)) {
      ItemAddon addon = addonDao.findById(addonId);

      if (addon == null)
        throw new IllegalStateException("Addon not found: " + addonId);

      addons.add(addon);
    }

    return new SurvivorBuild(
      id,
      title,
      description,
      survivorId,
      itemId,
      perks,
      addons
    );
  }

  private boolean saveAssociations(SurvivorBuild build) {
    DaoFactory factory = DaoFactory.getDaoFactory();

    SurvivorBuildPerkDao buildPerkDao = factory.getSurvivorBuildPerkDao();
    SurvivorBuildAddonDao buildAddonDao = factory.getSurvivorBuildAddonDao();

    for (SurvivorPerk perk : build.getPerks()) {
      if (!buildPerkDao.create(build.getId(), perk.getId()))
        return false;
    }

    for (ItemAddon addon : build.getAddons()) {
      if (!buildAddonDao.create(build.getId(), addon.getId()))
        return false;
    }

    return true;
  }

  private void deleteAssociations(int buildId) {
    DaoFactory factory = DaoFactory.getDaoFactory();

    factory.getSurvivorBuildPerkDao().deleteByBuildId(buildId);
    factory.getSurvivorBuildAddonDao().deleteByBuildId(buildId);
  }

  @Override
  public ArrayList<SurvivorBuild> getAll() {
    List<String> lines = readFile();
    ArrayList<SurvivorBuild> builds = new ArrayList<>();

    for (int i = 1; i < lines.size(); i++) {
      if (lines.get(i).isBlank())
        continue;

      String[] data = lines.get(i).split("\\|", -1);

      builds.add(buildFromData(data));
    }

    return builds;
  }

  @Override
  public ArrayList<SurvivorBuild> getBySurvivorId(int survivorId) {
    ArrayList<SurvivorBuild> builds = new ArrayList<>();

    for (SurvivorBuild build : getAll()) {
      if (build.getSurvivorId() == survivorId)
        builds.add(build);
    }

    return builds;
  }

  @Override
  public SurvivorBuild findById(int id) {
    for (SurvivorBuild build : getAll()) {
      if (build.getId() == id)
        return build;
    }

    return null;
  }

  @Override
  public boolean create(SurvivorBuild build) {
    if (build == null)
      throw new IllegalArgumentException("Build needs to be valid.");

    ArrayList<SurvivorBuild> builds = getAll();

    build.setId(getNewId(builds));
    builds.add(build);

    if (!saveOnFile(builds))
      return false;

    if (!saveAssociations(build)) {
      deleteAssociations(build.getId());
      builds.remove(build);
      saveOnFile(builds);
      return false;
    }

    return true;
  }

  @Override
  public boolean update(SurvivorBuild newBuild) {
    if (newBuild == null)
      throw new IllegalArgumentException("Build needs to be valid.");

    ArrayList<SurvivorBuild> builds = getAll();

    for (int i = 0; i < builds.size(); i++) {
      if (builds.get(i).getId() == newBuild.getId()) {
        builds.set(i, newBuild);

        if (!saveOnFile(builds))
          return false;

        deleteAssociations(newBuild.getId());

        return saveAssociations(newBuild);
      }
    }

    return false;
  }

  @Override
  public boolean delete(int id) {
    ArrayList<SurvivorBuild> builds = getAll();

    for (int i = 0; i < builds.size(); i++) {
      if (builds.get(i).getId() == id) {
        deleteAssociations(id);
        builds.remove(i);

        return saveOnFile(builds);
      }
    }

    return false;
  }
}
