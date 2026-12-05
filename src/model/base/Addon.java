import enums.Rarity;

public abstract class Addon {
  private int id;
  private String name;
  private String description;
  private Rarity rarity;

  public Addon(String name, String description, Rarity rarity) {
    this.name = name;
    this.description = description;
    this.rarity = rarity;
  }

  public Addon(int id, String name, String description, Rarity rarity) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.rarity = rarity;
  }

  public int getId() { return id; }

  public void setId(int id) { this.id = id; }

  public String getName() { return name; }

  public void setName(String name) { this.name = name; }

  public String getDescription() { return description; }

  public void setDescription(String description) { this.description = description;
  }

  public Rarity getRarity() { return rarity; }

  public void setRarity(Rarity rarity) { this.rarity = rarity; }
}
