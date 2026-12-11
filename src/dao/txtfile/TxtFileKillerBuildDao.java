package dao.txtfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import dao.DaoFactory;
import dao.KillerBuildDao;
import dao.KillerBuildPerkDao;
import dao.KillerBuildAddonDao;
import dao.KillerPerkDao;
import dao.PowerAddonDao;
import model.KillerBuild;
import model.KillerPerk;
import model.PowerAddon;
import util.ErrorHandler;
import util.TxtDataBasePath;
import util.TxtFileUtil;

public class TxtFileKillerBuildDao implements KillerBuildDao {

  private List<String> readFile() {
    return ErrorHandler.handle(() ->
      Files.readAllLines(
        Paths.get(TxtDataBasePath.KILLER_BUILD),
        StandardCharsets.UTF_8
      )
    );
  }

  private int getNewId(ArrayList<KillerBuild> builds) {
    int highestId = 0;

    for (KillerBuild build : builds) {
      if (build.getId() > highestId)
        highestId = build.getId();
    }

    return highestId + 1;
  }

  private boolean saveOnFile(ArrayList<KillerBuild> builds) {
    return ErrorHandler.handle(() -> {
      try (PrintWriter pw = new PrintWriter(
        Files.newBufferedWriter(
          Paths.get(TxtDataBasePath.KILLER_BUILD),
          StandardCharsets.UTF_8
        )
      )) {
        pw.println("id|title|description|killer_id|");

        for (KillerBuild build : builds) {
          pw.println(
            build.getId() + "|" +
            TxtFileUtil.escape(build.getTitle()) + "|" +
            TxtFileUtil.escape(build.getDescription()) + "|" +
            build.getKillerId() + "|"
          );
        }

        if (pw.checkError()) {
          throw new IOException("Failed to write on killer builds file.");
        }

        return true;
      }
    });
  }

  private KillerBuild buildFromData(String[] data) {
    int id = Integer.parseInt(data[0]);
    String title = data[1];
    String description = data[2];
    int killerId = Integer.parseInt(data[3]);

    DaoFactory factory = DaoFactory.getDaoFactory();

    KillerBuildPerkDao buildPerkDao = factory.getKillerBuildPerkDao();
    KillerBuildAddonDao buildAddonDao = factory.getKillerBuildAddonDao();
    KillerPerkDao perkDao = factory.getKillerPerkDao();
    PowerAddonDao addonDao = factory.getPowerAddonDao();

    ArrayList<KillerPerk> perks = new ArrayList<>();

    for (int perkId : buildPerkDao.getPerkIdsByBuildId(id)) {
      KillerPerk perk = perkDao.findById(perkId);

      if (perk == null)
        throw new IllegalStateException("Perk not found: " + perkId);

      perks.add(perk);
    }

    ArrayList<PowerAddon> addons = new ArrayList<>();

    for (int addonId : buildAddonDao.getAddonIdsByBuildId(id)) {
      PowerAddon addon = addonDao.findById(addonId);

      if (addon == null)
        throw new IllegalStateException("Power addon not found: " + addonId);

      addons.add(addon);
    }

    return new KillerBuild(
      id,
      title,
      description,
      killerId,
      perks,
      addons
    );
  }

  private boolean saveAssociations(KillerBuild build) {
    DaoFactory factory = DaoFactory.getDaoFactory();

    KillerBuildPerkDao buildPerkDao = factory.getKillerBuildPerkDao();
    KillerBuildAddonDao buildAddonDao = factory.getKillerBuildAddonDao();

    for (KillerPerk perk : build.getPerks()) {
      if (!buildPerkDao.create(build.getId(), perk.getId()))
        return false;
    }

    for (PowerAddon addon : build.getAddons()) {
      if (!buildAddonDao.create(build.getId(), addon.getId()))
        return false;
    }

    return true;
  }

  private void deleteAssociations(int buildId) {
    DaoFactory factory = DaoFactory.getDaoFactory();

    factory.getKillerBuildPerkDao().deleteByBuildId(buildId);
    factory.getKillerBuildAddonDao().deleteByBuildId(buildId);
  }

  @Override
  public ArrayList<KillerBuild> getAll() {
    List<String> lines = readFile();
    ArrayList<KillerBuild> builds = new ArrayList<>();

    for (int i = 1; i < lines.size(); i++) {
      if (lines.get(i).isBlank())
        continue;

      String[] data = lines.get(i).split("\\|", -1);
      builds.add(buildFromData(data));
    }

    return builds;
  }

  @Override
  public ArrayList<KillerBuild> getByKillerId(int killerId) {
    ArrayList<KillerBuild> builds = new ArrayList<>();

    for (KillerBuild build : getAll()) {
      if (build.getKillerId() == killerId)
        builds.add(build);
    }

    return builds;
  }

  @Override
  public KillerBuild findById(int id) {
    for (KillerBuild build : getAll()) {
      if (build.getId() == id)
        return build;
    }

    return null;
  }

  @Override
  public boolean create(KillerBuild build) {
    if (build == null)
      throw new IllegalArgumentException("Build needs to be valid.");

    ArrayList<KillerBuild> builds = getAll();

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
  public boolean update(KillerBuild newBuild) {
    if (newBuild == null)
      throw new IllegalArgumentException("Build needs to be valid.");

    ArrayList<KillerBuild> builds = getAll();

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
    ArrayList<KillerBuild> builds = getAll();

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
