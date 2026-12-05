import java.util.ArrayList;
import java.util.List;

import enums.Rarity;

public class ItemModifier extends Addon {
  private List<Item> items;

  public ItemModifier(String name, String description, Rarity rarity, List<Item> items) {
    super(name, description, rarity);

    this.items = new ArrayList<Item>(items);
  }

  public ItemModifier(int id, String name, String description, Rarity rarity, List<Item> items) {
    super(id, name, description, rarity);

    this.items = new ArrayList<Item>(items);
  }

  public List<Item> getItems() { return items; }

  public void setItems(List<Item> items) { this.items = new ArrayList<Item>(items); }
}
