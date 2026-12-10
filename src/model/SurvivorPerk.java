
package model;

import model.base.Perk;

public class SurvivorPerk extends Perk {
  private int survivorId;

  public SurvivorPerk(String name, String description, int survivorId) {
    super(name, description);
    setSurvivorId(survivorId);
  }

  public SurvivorPerk(int id, String name, String description, int survivorId) {
    this(name, description, survivorId);
    setId(id);
  }

  public int getSurvivorId() {
    return survivorId;
  }

  public void setSurvivorId(int survivorId) {
    if (survivorId <= 0)
      throw new IllegalArgumentException("Survivor ID needs to be valid.");

    this.survivorId = survivorId;
  }
}
