public class KillerBuild extends Build {
  private Killer killer;
  private KillerPerk[] perks;
  private PowerModifier[] addons;

  public KillerBuild(String title, String description, Killer killer, KillerPerk[] perks, PowerModifier[] addons) {
    super(title, description);

    this.killer = killer;
    this.perks = perks;
    this.addons = addons;
  }

  public KillerBuild(int id, String title, String description, Killer killer, KillerPerk[] perks, PowerModifier[] addons) {
    super(id, title, description);

    this.killer = killer;
    this.perks = perks;
    this.addons = addons;
  }

  public Killer getKiller() { return killer; }

  public void setKiller(Killer killer) { this.killer = killer; }

  public KillerPerk[] getPerks() { return perks; }

  public void setPerks(KillerPerk[] perks) { this.perks = perks; }

  public PowerModifier[] getAddons() { return addons; }

  public void setAddons(PowerModifier[] addons) { this.addons = addons; }
}
