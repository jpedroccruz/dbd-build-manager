
package model;

import model.enums.Rarity;
import util.exceptions.BusinessException;
import model.base.Addon;

public class PowerAddon extends Addon {
  private int powerId;

  public PowerAddon(String name, String description, Rarity rarity, int powerId) {
    super(name, description, rarity);
    setPowerId(powerId);
  }

  public PowerAddon(int id, String name, String description, Rarity rarity, int powerId) {
    this(name, description, rarity, powerId);
    setId(id);
  }

  public int getPowerId() {
    return powerId;
  }

  public void setPowerId(int powerId) {
    if (powerId <= 0)
      throw new BusinessException("Power ID needs to be valid.");

    this.powerId = powerId;
  }
}
