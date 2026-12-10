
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

  private int survivorId;
  private int itemId;
  private List<SurvivorPerk> perks;
  private List<ItemAddon> addons;

  public SurvivorBuild(
    String title,
    String description,
    int survivorId,
    int itemId,
    List<SurvivorPerk> perks,
    List<ItemAddon> addons
  ) {
    super(title, description);
    setSurvivorId(survivorId);
    setItemId(itemId);
    setPerks(perks);
    setAddons(addons);
  }

  public SurvivorBuild(
    int id,
    String title,
    String description,
    int survivorId,
    int itemId,
    List<SurvivorPerk> perks,
    List<ItemAddon> addons
  ) {
    this(title, description, survivorId, itemId, perks, addons);
    setId(id);
  }

  public int getSurvivorId() {
    return survivorId;
  }

  public void setSurvivorId(int survivorId) {
    if (survivorId <= 0)
      throw new IllegalArgumentException("Survivor ID needs to be valid.");

    this.survivorId = survivorId;
  }

  public int getItemId() {
    return itemId;
  }

  public void setItemId(int itemId) {
    if (itemId <= 0)
      throw new IllegalArgumentException("Item ID needs to be valid.");

    this.itemId = itemId;
  }

  public List<SurvivorPerk> getPerks() {
    return Collections.unmodifiableList(perks);
  }

  public void setPerks(List<SurvivorPerk> perks) {
    if (perks == null)
      throw new IllegalArgumentException("Perks need to be valid.");

    if (perks.size() > MAX_PERKS)
      throw new IllegalArgumentException("You can register until 4 perks for this build.");

    Set<Integer> ids = new HashSet<>();

    for (SurvivorPerk perk : perks) {
      if (perk == null || perk.getId() <= 0)
        throw new IllegalArgumentException("All perks need valid IDs.");

      if (!ids.add(perk.getId()))
        throw new IllegalArgumentException("Repeated perk not allowed.");
    }

    this.perks = new ArrayList<>(perks);
  }

  public List<ItemAddon> getAddons() {
    return Collections.unmodifiableList(addons);
  }

  public void setAddons(List<ItemAddon> addons) {
    if (addons == null)
      throw new IllegalArgumentException("Addons need to be valid.");

    if (addons.size() > MAX_ADDONS)
      throw new IllegalArgumentException("You can register until 2 addons for this build.");

    Set<Integer> ids = new HashSet<>();

    for (ItemAddon addon : addons) {
      if (addon == null || addon.getId() <= 0)
        throw new IllegalArgumentException("All addons need valid IDs.");

      if (!ids.add(addon.getId()))
        throw new IllegalArgumentException("Repeated addon not allowed.");
    }

    this.addons = new ArrayList<>(addons);
  }
}
