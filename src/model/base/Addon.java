package model.base;

import model.enums.Rarity;
import util.exceptions.BusinessException;

public abstract class Addon {
  private int id;
  private String name;
  private String description;
  private Rarity rarity;

  public Addon(String name, String description, Rarity rarity) {
    setName(name);
    setDescription(description);
    setRarity(rarity);
  }

  public Addon(int id, String name, String description, Rarity rarity) {
    this(name, description, rarity);
    setId(id);
  }

  public int getId() { return id; }

  public void setId(int id) {
    if (this.id != 0)
      throw new BusinessException("Id has already been set.");
    if (id <= 0)
      throw new BusinessException("Id needs to be higher than 0.");

    this.id = id;
  }

  public String getName() { return name; }

  public void setName(String name) {
    if (name == null || name.isBlank())
      throw new BusinessException("Name needs to be valid.");

    this.name = name.trim();
  }


  public String getDescription() { return description; }

  public void setDescription(String description) {
    if (description == null || description.isBlank())
      throw new BusinessException("Description needs to be valid.");

    this.description = description.trim();
  }

  public Rarity getRarity() { return rarity; }

  public void setRarity(Rarity rarity) {
    if (rarity == null)
      throw new BusinessException("Rarity needs to be valid.");

    this.rarity = rarity;
  }
}
