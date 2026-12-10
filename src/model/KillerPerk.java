
package model;

import model.base.Perk;

public class KillerPerk extends Perk {
  private int killerId;

  public KillerPerk(String name, String description, int killerId) {
    super(name, description);
    setKillerId(killerId);
  }

  public KillerPerk(int id, String name, String description, int killerId) {
    this(name, description, killerId);
    setId(id);
  }

  public int getKillerId() {
    return killerId;
  }

  public void setKillerId(int killerId) {
    if (killerId <= 0)
      throw new IllegalArgumentException("Killer ID needs to be valid.");

    this.killerId = killerId;
  }
}
