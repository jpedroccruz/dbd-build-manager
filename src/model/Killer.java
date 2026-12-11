package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.enums.Difficulty;
import util.exceptions.BusinessException;
import model.base.Character;

public class Killer extends Character {
  private static final int MAX_PERKS = 3;

  private Difficulty difficulty;
  private float speed;
  private final List<KillerPerk> perks = new ArrayList<>();
  private Power power;

  public Killer(String name, String description, String lore, String chapter, boolean isDLCCharacter, Difficulty difficulty, float speed, Power power) {
    super(name, description, lore, chapter, isDLCCharacter);
    setDifficulty(difficulty);
    setSpeed(speed);
    setPower(power);
  }

  public Killer(int id, String name, String description, String lore, String chapter, boolean isDLCCharacter, Difficulty difficulty, float speed, Power power, List<KillerPerk> perks) {
    this(name, description, lore, chapter, isDLCCharacter, difficulty, speed, power);
    setId(id);
    perks.forEach(this::addPerk);
  }

  public Difficulty getDifficulty() {	return difficulty; }

  public void setDifficulty(Difficulty difficulty) {
    if (difficulty == null) throw new BusinessException("Difficulty needs to be valid.");
    this.difficulty = difficulty;
  }

  public float getSpeed() {	return speed; }

  public void setSpeed(float speed) {
    if (speed <= 0) throw new BusinessException("Speed needs to be valid.");
    this.speed = speed;
  }

  public List<KillerPerk> getPerks() { return Collections.unmodifiableList(perks); }

  public void addPerk(KillerPerk newPerk) {
    if (newPerk == null)
      throw new BusinessException("Perks need to be valid.");

    if (perks.size() >= MAX_PERKS)
      throw new IllegalStateException("You can register until 3 perks for this killer.");

    for (KillerPerk perk : perks) {
      if (perk.getName().equalsIgnoreCase(newPerk.getName()))
        throw new BusinessException("You can't register the same perk for this Killer.");
    }

    perks.add(newPerk);
  }

  public void removePerk(KillerPerk perk) {
    if (perk == null)
      throw new IllegalCallerException("Perk needs to be valid.");

    if (!perks.remove(perk))
      throw new IllegalStateException("This perk is not registered for this killer.");
  }

  public Power getPower() {	return power; }

  public void setPower(Power power) {
    if (power == null) throw new BusinessException("Power needs to be valid.");
    this.power = power;
  }
}
