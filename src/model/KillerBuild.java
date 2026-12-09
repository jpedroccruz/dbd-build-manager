import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class KillerBuild extends Build {
  private final int MAX_ADDONS = 2;
  private final int MAX_PERKS = 4;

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

  public void setKiller(Killer killer) {
    if (killer == null)
      throw new IllegalArgumentException("Killer needs to be valid.");

    this.killer = killer;
  }

  public List<KillerPerk> getPerks() { return Collections.unmodifiableList(perks); }

  public void setPerks(List<KillerPerk> perks) {
    if (perks == null)
      throw new IllegalArgumentException("Perks need to be valid.");

    if (perks.size() >= MAX_PERKS)
      throw new IllegalArgumentException("You can register until 4 perks for this build.");

    Set<Integer> ids = new HashSet<>();
    for (KillerPerk perk : perks) {
      if (perk == null)
        throw new IllegalArgumentException("All perks need to be valid.");

      if (!ids.add(perk.getId()))
        throw new IllegalArgumentException("Repeated perk not allowed.");
    }

    this.perks = new ArrayList<KillerPerk>(perks);
  }

  public List<PowerModifier> getAddons() {
    return Collections.unmodifiableList(addons);
  }

  public void setAddons(List<PowerModifier> addons) {
    if (addons == null)
      throw new IllegalArgumentException("Addons need to be valid.");

    if (addons.size() >= MAX_ADDONS)
      throw new IllegalArgumentException("You can register until 2 addons for this build.");

    Set<Integer> ids = new HashSet<>();
    for (PowerModifier addon : addons) {
      if (addon == null)
        throw new IllegalArgumentException("All addons need to be valid.");

      if (!ids.add(addon.getId()))
        throw new IllegalArgumentException("Repeated addon not allowed.");
    }

    this.addons = new ArrayList<PowerModifier>(addons);
  }
}
