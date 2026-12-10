
package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import model.base.Build;

public class KillerBuild extends Build {
  private static final int MAX_ADDONS = 2;
  private static final int MAX_PERKS = 4;

  private int killerId;
  private List<KillerPerk> perks;
  private List<PowerAddon> addons;

  public KillerBuild(
    String title,
    String description,
    int killerId,
    List<KillerPerk> perks,
    List<PowerAddon> addons
  ) {
    super(title, description);
    setKillerId(killerId);
    setPerks(perks);
    setAddons(addons);
  }

  public KillerBuild(
    int id,
    String title,
    String description,
    int killerId,
    List<KillerPerk> perks,
    List<PowerAddon> addons
  ) {
    this(title, description, killerId, perks, addons);
    setId(id);
  }

  public int getKillerId() {
    return killerId;
  }

  public void setKillerId(int killerId) {
    if (killerId <= 0)
      throw new IllegalArgumentException("Killer ID needs to be valid.");

    this.killerId = killerId;
  }

  public List<KillerPerk> getPerks() {
    return Collections.unmodifiableList(perks);
  }

  public void setPerks(List<KillerPerk> perks) {
    if (perks == null)
      throw new IllegalArgumentException("Perks need to be valid.");

    if (perks.size() > MAX_PERKS)
      throw new IllegalArgumentException("You can register until 4 perks for this build.");

    Set<Integer> ids = new HashSet<>();

    for (KillerPerk perk : perks) {
      if (perk == null || perk.getId() <= 0)
        throw new IllegalArgumentException("All perks need valid IDs.");

      if (!ids.add(perk.getId()))
        throw new IllegalArgumentException("Repeated perk not allowed.");
    }

    this.perks = new ArrayList<>(perks);
  }

  public List<PowerAddon> getAddons() {
    return Collections.unmodifiableList(addons);
  }

  public void setAddons(List<PowerAddon> addons) {
    if (addons == null)
      throw new IllegalArgumentException("Addons need to be valid.");

    if (addons.size() > MAX_ADDONS)
      throw new IllegalArgumentException("You can register until 2 addons for this build.");

    Set<Integer> ids = new HashSet<>();

    for (PowerAddon addon : addons) {
      if (addon == null || addon.getId() <= 0)
        throw new IllegalArgumentException("All addons need valid IDs.");

      if (!ids.add(addon.getId()))
        throw new IllegalArgumentException("Repeated addon not allowed.");
    }

    this.addons = new ArrayList<>(addons);
  }
}
