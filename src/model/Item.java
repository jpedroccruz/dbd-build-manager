import java.util.ArrayList;
import java.util.List;

import enums.Rarity;

public class Item {
  private int id;
  private String name;
  private String description;
  private int charges;
  private Rarity rarity;
  private List<ItemModifier> addons;

  public Item(String name, String description, int charges, Rarity rarity, List<ItemModifier> addons) {
    this.name = name;
    this.description = description;
    this.charges = charges;
    this.rarity = rarity;
    this.addons = new ArrayList<ItemModifier>(addons);
  }

  public Item(int id, String name, String description, int charges, Rarity rarity, List<ItemModifier> addons) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.charges = charges;
    this.rarity = rarity;
    this.addons = new ArrayList<ItemModifier>(addons);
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

  public List<ItemModifier> getAddons() { return addons; }

  public void setAddons(List<ItemModifier> addons) { this.addons = new ArrayList<ItemModifier>(addons);
 }
}
