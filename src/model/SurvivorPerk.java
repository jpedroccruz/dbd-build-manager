package model;

import model.base.Perk;

public class SurvivorPerk extends Perk {
  private Survivor survivor;

  public SurvivorPerk(String name, String description, Survivor survivor) {
    super(name, description);
    setSurvivor(survivor);
  }


  public SurvivorPerk(int id, String name, String description, Survivor survivor) {
    super(id, name, description);
  }

  public Survivor getSurvivor() { return survivor; }

  public void setSurvivor(Survivor survivor) {
    if (survivor == null)
      throw new IllegalArgumentException("Survivor needs to be valid.");

    this.survivor = survivor;
  }
}
