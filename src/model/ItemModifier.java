import java.util.ArrayList;

import enums.Rarity;

public class ItemModifier extends Addon {
  private ArrayList<Item> items;

  public ItemModifier(String name, String description, Rarity rarity, ArrayList<Item> items) {
    super(name, description, rarity);

    this.items = items;
  }

  public ItemModifier(int id, String name, String description, Rarity rarity, ArrayList<Item> items) {
    super(id, name, description, rarity);

    this.items = items;
  }

  public ArrayList<Item> getItems() { return items; }

  public void setItem(ArrayList<Item> items) { this.items = items; }
}
