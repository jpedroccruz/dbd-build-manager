package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Power {
  private int id;
  private String name;
  private String description;
  private float cooldown;
  private Killer killer;
  private final List<PowerModifier> addons = new ArrayList<>();

  public Power(String name, String description, float cooldown, Killer killer) {
    setName(name);
    setDescription(description);
    setCooldown(cooldown);
    setKiller(killer);
  }

  public Power(int id, String name, String description, float cooldown, Killer killer, List<PowerModifier> addons) {
    this(name, description, cooldown, killer);
    setId(id);
    addons.forEach(this::addAddon);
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

  public float getCooldown() { return cooldown; }

  public void setCooldown(float cooldown) {
    if (cooldown <= 0)
      throw new IllegalArgumentException("Cooldown needs to be higher than 0.");

    this.cooldown = cooldown;
  }

  public Killer getKiller() {	return killer; }

  public void setKiller(Killer killer) {
    if (killer == null)
      throw new IllegalArgumentException("Killer needs to be valid.");

    this.killer = killer;
  }

  public List<PowerModifier> getAddons() {
    return Collections.unmodifiableList(addons);
  }

  public void addAddon(PowerModifier newAddon) {
    if (newAddon == null)
      throw new IllegalArgumentException("Addon needs to be valid.");

    for (PowerModifier addon : addons) {
      if (newAddon.getName().equalsIgnoreCase(addon.getName()) && newAddon.getRarity().equals(addon.getRarity()))
        throw new IllegalArgumentException("Repeated addon not allowed.");
    }

    addons.add(newAddon);
  }

  public void removeAddon(PowerModifier addon) {
    if (addon == null)
      throw new IllegalArgumentException("Addon needs to be valid.");

    if (!addons.remove(addon))
      throw new IllegalStateException("This addon is not registered for this power.");
  }
}
