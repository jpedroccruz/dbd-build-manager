import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import enums.Rarity;

public class Item {
  private int id;
  private String name;
  private String description;
  private int charges;
  private Rarity rarity;
  private List<ItemModifier> addons;

  public Item(String name, String description, int charges, Rarity rarity, List<ItemModifier> addons) {
    setName(name);
    setDescription(description);
    setCharges(charges);
    setRarity(rarity);
    setAddons(addons);
  }

  public Item(int id, String name, String description, int charges, Rarity rarity, List<ItemModifier> addons) {
    this(name, description, charges, rarity, addons);
    setId(id);
  }

  public int getId() { return id; }

  public void setId(int id) {
    if (id != 0)
      throw new IllegalArgumentException("Id has already been set.");
    if (id <= 0)
      throw new IllegalArgumentException("Id needs to be higher than 0.");

    this.id = id;
  }

  public String getName() { return name; }

  public void setName(String name) {
    if (name == null || name.isBlank())
      throw new IllegalArgumentException("Name needs to be valid.");

    this.name = name.trim();
  }

  public String getDescription() { return description; }

  public void setDescription(String description) {
    if (description == null || description.isBlank())
      throw new IllegalArgumentException("Description needs to be valid.");

    this.description = description;
  }

  public int getCharges() { return charges; }

  public void setCharges(int charges) {
    if (charges < 0)
      throw new IllegalArgumentException("Charge needs to be valid.");

    this.charges = charges;
  }

  public Rarity getRarity() { return rarity; }

  public void setRarity(Rarity rarity) {
    if (rarity == null)
      throw new IllegalArgumentException("Rarity needs to be valid.");

    this.rarity = rarity;
  }

  public List<ItemModifier> getAddons() { return Collections.unmodifiableList(addons); }

  public void setAddons(List<ItemModifier> addons) {
    if (addons == null)
      throw new IllegalArgumentException("Addons need to be valid.");

    Set<Integer> ids = new HashSet<>();
    for (ItemModifier addon : addons) {
      if (addon == null)
        throw new IllegalArgumentException("All Addons need to be valid.");

      if (!ids.add((addon.getId())))
        throw new IllegalArgumentException("Addon repeated not allowed.");
    }

    this.addons = new ArrayList<ItemModifier>(addons);
  }
}
