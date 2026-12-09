package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import model.base.Build;

public class SurvivorBuild extends Build {
  private final int MAX_ADDONS = 2;
  private final int MAX_PERKS = 4;

  private Survivor survivor;
  private List<SurvivorPerk> perks;
  private List<ItemModifier> addons;

  public SurvivorBuild(String title, String description, Survivor survivor, List<SurvivorPerk> perks, List<ItemModifier> addons) {
    super(title, description);
    setSurvivor(survivor);
    setPerks(perks);
    setAddons(addons);
  }

  public SurvivorBuild(int id, String title, String description, Survivor survivor, List<SurvivorPerk> perks, List<ItemModifier> addons) {
    this(title, description, survivor, perks, addons);
    setId(id);
  }

  public Survivor getSurvivor() { return survivor; }

  public void setSurvivor(Survivor survivor) {
    if (survivor == null)
      throw new IllegalArgumentException("Survivor needs to be valid.");

    this.survivor = survivor;
  }

  public List<SurvivorPerk> getPerks() { return Collections.unmodifiableList(perks); }

  public void setPerks(List<SurvivorPerk> perks) {
    if (perks == null)
      throw new IllegalArgumentException("Perks need to be valid.");

    if (perks.size() >= MAX_PERKS)
      throw new IllegalArgumentException("You can register until 4 perks for this build.");

    Set<Integer> ids = new HashSet<>();
    for (SurvivorPerk perk : perks) {
      if (perk == null)
        throw new IllegalArgumentException("All perks need to be valid.");

      if (!ids.add(perk.getId()))
        throw new IllegalArgumentException("Repeated perk not allowed.");
    }

    this.perks = new ArrayList<SurvivorPerk>(perks);
  }

  public List<ItemModifier> getAddons() {
    return Collections.unmodifiableList(addons);
  }

  public void setAddons(List<ItemModifier> addons) {
    if (addons == null)
      throw new IllegalArgumentException("Addons need to be valid.");

    if (addons.size() >= MAX_ADDONS)
      throw new IllegalArgumentException("You can register until 2 addons for this build.");

    Set<Integer> ids = new HashSet<>();
    for (ItemModifier addon : addons) {
      if (addon == null)
        throw new IllegalArgumentException("All addons need to be valid.");

      if (!ids.add(addon.getId()))
        throw new IllegalArgumentException("Repeated addon not allowed.");
    }

    this.addons = new ArrayList<ItemModifier>(addons);
  }
}
