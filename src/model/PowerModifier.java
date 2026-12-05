import enums.Rarity;

public class PowerModifier extends Addon {
  private Power power;

  public PowerModifier(String name, String description, Rarity rarity, Power power) {
    super(name, description, rarity);

    this.power = power;
  }

  public PowerModifier(int id, String name, String description, Rarity rarity, Power power) {
    super(id, name, description, rarity);

    this.power = power;
  }

  public Power getPower() { return power; }

  public void setPower(Power power) { this.power = power; }
}
