import java.util.ArrayList;
import java.util.List;

import enums.Rarity;

public class ItemModifier extends Addon {
  private List<Item> items;

  public ItemModifier(String name, String description, Rarity rarity, List<Item> items) {
    super(name, description, rarity);
    setItems(items);
  }

  public ItemModifier(int id, String name, String description, Rarity rarity, List<Item> items) {
    this(name, description, rarity, items);
    setId(id);
  }

  public List<Item> getItems() { return items; }

  public void setItems(List<Item> items) {
    this.items = new ArrayList<Item>(items);
  }

  public void addItem(Item newItem) {
    if (newItem == null)
      throw new IllegalArgumentException("Item needs to be valid.");

    for (Item item : items) {
      if (
        newItem.getName().equalsIgnoreCase(item.getName()) && newItem.getRarity().equals(item.getRarity())
      )
        throw new IllegalArgumentException("Repeated item not allowed.");
    }

    items.add(newItem);
  }

  public void removeItem(Item item) {
    if (item == null)
      throw new IllegalArgumentException("Item needs to be valid.");

    if (!items.remove(item))
      throw new IllegalStateException("This item is not registered for this power.");
  }
}
