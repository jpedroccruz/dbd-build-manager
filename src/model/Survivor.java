package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.base.Character;
import util.exceptions.BusinessException;

public class Survivor extends Character {
  private final int MAX_PERKS = 3;

  private final List<SurvivorPerk> perks = new ArrayList<>();

  public Survivor(String name, String description, String lore, String chapter, boolean isDLCCharacter, List<SurvivorPerk> perks) {
    super(name, description, lore, chapter, isDLCCharacter);
    perks.forEach(this::addPerk);
  }

  public Survivor(int id, String name, String description, String lore, String chapter, boolean isDLCCharacter, List<SurvivorPerk> perks) {
    this(name, description, lore, chapter, isDLCCharacter, perks);
    setId(id);
  }

  public List<SurvivorPerk> getPerks() { return Collections.unmodifiableList(perks); }

  public void addPerk(SurvivorPerk newPerk) {
    if (newPerk == null)
      throw new BusinessException("Perks need to be valid.");

    if (perks.size() >= MAX_PERKS)
      throw new IllegalStateException("You can register until 3 perks for this Survivor.");

    for (SurvivorPerk perk : perks) {
      if (perk.getName().equalsIgnoreCase(newPerk.getName()))
        throw new BusinessException("You can't register the same perk for this Survivor.");
    }

    perks.add(newPerk);
  }

  public void removePerk(SurvivorPerk perk) {
    if (perk == null)
      throw new BusinessException("Perk needs to be valid.");

    if (!perks.remove(perk))
      throw new IllegalStateException("This perk is not registered for this Survivor.");
  }
}
