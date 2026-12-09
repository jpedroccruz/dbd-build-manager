package model;

import model.base.Perk;

public class KillerPerk extends Perk {
  private Killer killer;

  public KillerPerk(String name, String description, Killer killer) {
    super(name, description);
    setKiller(killer);
  }


  public KillerPerk(int id, String name, String description, Killer killer) {
    super(id, name, description);
  }

  public Killer getKiller() { return killer; }

  public void setKiller(Killer killer) {
    if (killer == null)
      throw new IllegalArgumentException("Killer needs to be valid.");

    this.killer = killer;
  }
}
