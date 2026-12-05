import java.util.ArrayList;
import java.util.List;

public class Survivor extends Character {
  private List<SurvivorPerk> perks;

  public Survivor(String name, String description, String lore, String chapter, boolean isDLCCharacter, List<SurvivorPerk> perks) {
    super(name, description, lore, chapter, isDLCCharacter);

    this.perks = new ArrayList<SurvivorPerk>(perks);
  }

  public Survivor(int id, String name, String description, String lore, String chapter, boolean isDLCCharacter, List<SurvivorPerk> perks) {
    super(id, name, description, lore, chapter, isDLCCharacter);

    this.perks = new ArrayList<SurvivorPerk>(perks);
  }

  public List<SurvivorPerk> getPerks() { return perks;
  }

  public void setPerks(List<SurvivorPerk> perks) {	this.perks = new ArrayList<SurvivorPerk>(perks); }
}
