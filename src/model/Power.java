import java.util.ArrayList;

public class Power {
  private int id;
  private String name;
  private String description;
  private float cooldown;
  private Killer killer;
  private ArrayList<PowerModifier> addons;

  public Power(String name, String description, float cooldown, Killer killer, ArrayList<PowerModifier> addons) {
    this.name = name;
    this.description = description;
    this.cooldown = cooldown;
    this.killer = killer;
    this.addons = addons;
  }

  public Power(int id, String name, String description, float cooldown, Killer killer, ArrayList<PowerModifier> addons) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.cooldown = cooldown;
    this.killer = killer;
    this.addons = addons;
  }

  public int getId() { return id; }

  public void setId(int id) { this.id = id; }

  public String getName() { return name; }

  public void setName(String name) { this.name = name; }

  public String getDescription() { return description; }

  public void setDescription(String description) { this.description = description; }

  public float getCooldown() { return cooldown; }

  public void setCooldown(float cooldown) { this.cooldown = cooldown; }

  public Killer getKiller() {	return killer; }

  public void setKiller(Killer killer) {	this.killer = killer; }

  public ArrayList<PowerModifier> getAddons() {	return addons; }

  public void setAddons(ArrayList<PowerModifier> addons) {	this.addons = addons; }
}
