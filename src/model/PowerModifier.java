package model;

import model.enums.Rarity;
import model.base.Addon;

public class PowerModifier extends Addon {
  private Power power;

  public PowerModifier(String name, String description, Rarity rarity, Power power) {
    super(name, description, rarity);
    setPower(power);
  }

  public PowerModifier(int id, String name, String description, Rarity rarity, Power power) {
    this(name, description, rarity, power);
    setId(id);
  }

  public Power getPower() { return power; }

  public void setPower(Power power) {
    if (power == null)
      throw new IllegalArgumentException("Power needs to be valid.");

    this.power = power;
  }
}
