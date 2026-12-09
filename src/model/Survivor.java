package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import model.base.Character;

public class Survivor extends Character {
  private final int MAX_PERKS = 3;

  private List<SurvivorPerk> perks;

  public Survivor(String name, String description, String lore, String chapter, boolean isDLCCharacter, List<SurvivorPerk> perks) {
    super(name, description, lore, chapter, isDLCCharacter);
    setPerks(perks);
  }

  public Survivor(int id, String name, String description, String lore, String chapter, boolean isDLCCharacter, List<SurvivorPerk> perks) {
    this(name, description, lore, chapter, isDLCCharacter, perks);
    setId(id);
  }

  public List<SurvivorPerk> getPerks() { return Collections.unmodifiableList(perks); }

  public void setPerks(List<SurvivorPerk> perks) {
    if (perks == null)
      throw new IllegalArgumentException("Perks need to be valid.");

    if (perks.size() > MAX_PERKS)
      throw new IllegalArgumentException("You can register until 3 perks for this survivor.");

    Set<Integer> ids = new HashSet<>();
    for (SurvivorPerk perk : perks) {
      if (perk == null)
        throw new IllegalArgumentException("All Perks need to be valid.");

      if (!ids.add((perk.getId())))
        throw new IllegalArgumentException("Perk repeated not allowed.");
    }

    this.perks = new ArrayList<SurvivorPerk>(perks);
  }

  public void addPerk(SurvivorPerk newPerk) {
    if (newPerk == null)
      throw new IllegalArgumentException("Perks need to be valid.");

    if (perks.size() >= MAX_PERKS)
      throw new IllegalStateException("You can register until 3 perks for this Survivor.");

    for (SurvivorPerk perk : perks) {
      if (perk.getName().equalsIgnoreCase(newPerk.getName()))
        throw new IllegalArgumentException("You can't register the same perk for this Survivor.");
    }

    perks.add(newPerk);
  }

  public void removePerk(SurvivorPerk perk) {
    if (perk == null)
      throw new IllegalCallerException("Perk needs to be valid.");

    if (!perks.remove(perk))
      throw new IllegalStateException("This perk is not registered for this Survivor.");
  }
}
