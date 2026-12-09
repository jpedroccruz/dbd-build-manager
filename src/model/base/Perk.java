package model.base;

public abstract class Perk {
  private int id;
  private String name;
  private String description;

  public Perk(String name, String description) {
    setName(name);
    setDescription(description);
  }

  public Perk(int id, String name, String description) {
    this(name, description);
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
}
