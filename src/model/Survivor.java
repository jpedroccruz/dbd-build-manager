import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class Survivor extends Character {
  private final int MAX_PERKS = 3;

  private List<SurvivorPerk> perks;

  public Survivor(String name, String description, String lore, String chapter, boolean isDLCCharacter, List<SurvivorPerk> perks) {
    super(name, description, lore, chapter, isDLCCharacter);

    setPerks(perks);
  }

  public Survivor(int id, String name, String description, String lore, String chapter, boolean isDLCCharacter, List<SurvivorPerk> perks) {
    super(id, name, description, lore, chapter, isDLCCharacter);

    setPerks(perks);
  }

  public List<SurvivorPerk> getPerks() { return Collections.unmodifiableList(perks); }

  public void setPerks(List<SurvivorPerk> perks) {
    if (perks == null)
      throw new IllegalArgumentException("Perks need to be valid.");

    if (perks.size() > MAX_PERKS)
      throw new IllegalArgumentException("You can register until 3 perks for this survivor.");

    if (perks.contains(null))
      throw new IllegalArgumentException("All perks need to be valid.");

    if (new HashSet<>(perks).size() != perks.size())
      throw new IllegalArgumentException("Perks need to be different.");

    this.perks = new ArrayList<SurvivorPerk>(perks);
  }
}
