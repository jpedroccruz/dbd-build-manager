
package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Power {
  private int id;
  private String name;
  private String description;
  private Float cooldown;
  private int killerId;
  private final List<PowerAddon> addons = new ArrayList<>();

  public Power(String name, String description, Float cooldown, int killerId) {
    setName(name);
    setDescription(description);
    setCooldown(cooldown);
    setKillerId(killerId);
  }

  public Power(int id, String name, String description, Float cooldown, int killerId, List<PowerAddon> addons) {
    this(name, description, cooldown, killerId);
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

  public Float getCooldown() { return cooldown; }

  public void setCooldown(Float cooldown) {
    if (cooldown != null && cooldown <= 0)
      throw new IllegalArgumentException("Cooldown needs to be higher than 0.");

    this.cooldown = cooldown;
  }

  public int getKillerId() { return killerId; }

  public void setKillerId(int killerId) {
    if (killerId <= 0)
      throw new IllegalArgumentException("Killer ID needs to be valid.");

    this.killerId = killerId;
  }

  public List<PowerAddon> getAddons() {
    return Collections.unmodifiableList(addons);
  }

  public void addAddon(PowerAddon newAddon) {
    if (newAddon == null)
      throw new IllegalArgumentException("Addon needs to be valid.");

    for (PowerAddon addon : addons) {
      if (newAddon.getName().equalsIgnoreCase(addon.getName()) && newAddon.getRarity().equals(addon.getRarity()))
        throw new IllegalArgumentException("Repeated addon not allowed.");
    }

    addons.add(newAddon);
  }

  public void removeAddon(PowerAddon addon) {
    if (addon == null)
      throw new IllegalArgumentException("Addon needs to be valid.");

    if (!addons.remove(addon))
      throw new IllegalStateException("This addon is not registered for this power.");
  }
}
