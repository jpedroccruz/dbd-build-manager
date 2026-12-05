public class SurvivorBuild extends Build {
  private Survivor survivor;
  private SurvivorPerk[] perks;
  private PowerModifier[] addons;

  public SurvivorBuild(String title, String description, Survivor survivor, SurvivorPerk[] perks, PowerModifier[] addons) {
    super(title, description);

    this.survivor = survivor;
    this.perks = perks;
    this.addons = addons;
  }

  public SurvivorBuild(int id, String title, String description, Survivor survivor, SurvivorPerk[] perks, PowerModifier[] addons) {
    super(id, title, description);

    this.survivor = survivor;
    this.perks = perks;
    this.addons = addons;
  }

  public Survivor getSurvivor() { return survivor; }

  public void setSurvivor(Survivor survivor) { this.survivor = survivor; }

  public SurvivorPerk[] getPerks() { return perks; }

  public void setPerks(SurvivorPerk[] perks) { this.perks = perks; }

  public PowerModifier[] getAddons() { return addons; }

  public void setAddons(PowerModifier[] addons) { this.addons = addons; }
}
