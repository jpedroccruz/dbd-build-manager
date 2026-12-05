public class KillerPerk extends Perk {
  private Killer killer;

  public KillerPerk(String name, String description, Killer killer) {
    super(name, description);

    this.killer = killer;
  }


  public KillerPerk(int id, String name, String description, Killer killer) {
    super(id, name, description);

    this.killer = killer;
  }

  public Killer getKiller() { return killer; }

  public void setKiller(Killer killer) { this.killer = killer; }
}
