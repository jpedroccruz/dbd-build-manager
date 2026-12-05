import java.util.ArrayList;
import java.util.List;

public class KillerBuild extends Build {
  private Killer killer;
  private List<KillerPerk> perks;
  private List<PowerModifier> addons;

  public KillerBuild(String title, String description, Killer killer, List<KillerPerk> perks, List<PowerModifier> addons) {
    super(title, description);

    this.killer = killer;
    this.perks = new ArrayList<KillerPerk>(perks);
    this.addons = new ArrayList<PowerModifier>(addons);
  }

  public KillerBuild(int id, String title, String description, Killer killer, List<KillerPerk> perks, List<PowerModifier> addons) {
    super(id, title, description);

    this.killer = killer;
    this.perks = new ArrayList<KillerPerk>(perks);
    this.addons = new ArrayList<PowerModifier>(addons);
  }

  public Killer getKiller() { return killer; }

  public void setKiller(Killer killer) { this.killer = killer; }

  public List<KillerPerk> getPerks() { return perks; }

  public void setPerks(List<KillerPerk> perks) { this.perks = new ArrayList<KillerPerk>(perks); }

  public List<PowerModifier> getAddons() { return addons; }

  public void setAddons(List<PowerModifier> addons) { this.addons = new ArrayList<PowerModifier>(addons); }
}
