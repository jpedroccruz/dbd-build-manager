import java.util.ArrayList;
import java.util.List;

public class SurvivorBuild extends Build {
  private Survivor survivor;
  private List<SurvivorPerk> perks;
  private List<ItemModifier> addons;

  public SurvivorBuild(String title, String description, Survivor survivor, List<SurvivorPerk> perks, List<ItemModifier> addons) {
    super(title, description);

    this.survivor = survivor;
    this.perks = new ArrayList<SurvivorPerk>(perks);
    this.addons = new ArrayList<ItemModifier>(addons);
  }

  public SurvivorBuild(int id, String title, String description, Survivor survivor, List<SurvivorPerk> perks, List<ItemModifier> addons) {
    super(id, title, description);

    this.survivor = survivor;
    this.perks = new ArrayList<SurvivorPerk>(perks);
    this.addons = new ArrayList<ItemModifier>(addons);
  }

  public Survivor getSurvivor() { return survivor; }

  public void setSurvivor(Survivor survivor) { this.survivor = survivor; }

  public List<SurvivorPerk> getPerks() { return perks; }

  public void setPerks(List<SurvivorPerk> perks) { this.perks = new ArrayList<SurvivorPerk>(perks); }

  public List<ItemModifier> getAddons() { return addons; }

  public void setAddons(List<ItemModifier> addons) { this.addons = new ArrayList<ItemModifier>(addons); }
}
