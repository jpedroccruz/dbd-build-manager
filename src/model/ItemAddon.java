
package model;

import model.enums.Rarity;
import model.base.Addon;

public class ItemAddon extends Addon {

  public ItemAddon(String name, String description, Rarity rarity) {
    super(name, description, rarity);
  }

  public ItemAddon(int id, String name, String description, Rarity rarity) {
    this(name, description, rarity);
    setId(id);
  }
}
