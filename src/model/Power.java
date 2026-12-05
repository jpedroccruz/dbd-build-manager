public class Power {
  private int id;
  private String name;
  private String description;
  private float cooldown;

  public Power(String name, String description, float cooldown) {
    this.name = name;
    this.description = description;
    this.cooldown = cooldown;
  }

  public Power(int id, String name, String description, float cooldown) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.cooldown = cooldown;
  }

  public int getId() { return id; }

  public void setId(int id) { this.id = id; }

  public String getName() { return name; }

  public void setName(String name) { this.name = name; }

  public String getDescription() { return description; }

  public void setDescription(String description) { this.description = description; }

  public float getCooldown() { return cooldown; }

  public void setCooldown(float cooldown) { this.cooldown = cooldown; }


}
