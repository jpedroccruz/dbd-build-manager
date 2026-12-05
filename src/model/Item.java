import java.util.ArrayList;

import enums.Rarity;

public class Item {
  private int id;
  private String name;
  private String description;
  private int charges;
  private Rarity rarity;
  private ArrayList<ItemModifier> addons;

  public Item(String name, String description, int charges, Rarity rarity, ArrayList<ItemModifier> addons) {
    this.name = name;
    this.description = description;
    this.charges = charges;
    this.rarity = rarity;
  }

  public Item(int id, String name, String description, int charges, Rarity rarity, ArrayList<ItemModifier> addons) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.charges = charges;
    this.rarity = rarity;
  }

  public int getId() { return id; }

  public void setId(int id) { this.id = id; }

  public String getName() { return name; }

  public void setName(String name) { this.name = name; }

  public String getDescription() { return description; }

  public void setDescription(String description) { this.description = description; }

  public int getCharges() { return charges; }

  public void setCharges(int charges) { this.charges = charges; }

  public Rarity getRarity() { return rarity; }

  public void setRarity(Rarity rarity) { this.rarity = rarity; }

  public ArrayList<ItemModifier> getAddons() { return addons; }

  public void setAddons(ArrayList<ItemModifier> addons) { this.addons = addons; }
}
