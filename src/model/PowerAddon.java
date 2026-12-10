package model;

import model.enums.Rarity;
import model.base.Addon;

public class PowerAddon extends Addon {
  private Power power;

  public PowerAddon(String name, String description, Rarity rarity, Power power) {
    super(name, description, rarity);
    setPower(power);
  }

  public PowerAddon(int id, String name, String description, Rarity rarity, Power power) {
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
