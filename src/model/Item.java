package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.enums.Rarity;

public class Item {
  private int id;
  private String name;
  private String description;
  private int charges;
  private Rarity rarity;
  private final List<ItemModifier> addons = new ArrayList<>();

  public Item(String name, String description, int charges, Rarity rarity, List<ItemModifier> addons) {
    setName(name);
    setDescription(description);
    setCharges(charges);
    setRarity(rarity);
    addons.forEach(this::addAddon);
  }

  public Item(int id, String name, String description, int charges, Rarity rarity, List<ItemModifier> addons) {
    this(name, description, charges, rarity, addons);
    setId(id);
  }

  public int getId() { return id; }

  public void setId(int id) {
    if (this.id != 0)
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

    this.description = description.trim();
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

  public void addAddon(ItemModifier newAddon) {
    if (newAddon == null)
      throw new IllegalArgumentException("Addons need to be valid.");

    for (ItemModifier addon : addons) {
      if (addon.getName().equalsIgnoreCase(newAddon.getName()))
        throw new IllegalArgumentException("You can't register the same addon for this Item.");
    }

    addons.add(newAddon);
  }

  public void removeAddon(ItemModifier addon) {
    if (addon == null)
      throw new IllegalCallerException("Addon needs to be valid.");

    if (!addons.remove(addon))
      throw new IllegalStateException("This addon is not registered for this killer.");
  }
}
