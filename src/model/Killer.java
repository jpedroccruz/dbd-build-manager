import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

import enums.Difficulty;

public class Killer extends Character {
  private final int MAX_PERKS = 3;

  private Difficulty difficulty;
  private float speed;
  private List<KillerPerk> perks;
  private Power power;

  public Killer(String name, String description, String lore, String chapter, boolean isDLCCharacter, Difficulty difficulty, float speed, List<KillerPerk> perks, Power power) {
    super(name, description, lore, chapter, isDLCCharacter);

    init(difficulty, speed, perks, power);
  }

  public Killer(int id, String name, String description, String lore, String chapter, boolean isDLCCharacter, Difficulty difficulty, float speed, List<KillerPerk> perks, Power power) {
    super(id, name, description, lore, chapter, isDLCCharacter);

    init(difficulty, speed, perks, power);
  }

  public void init(Difficulty difficulty, float speed, List<KillerPerk> perks, Power power) {
    setDifficulty(difficulty);
    setSpeed(speed);
    setPerks(perks);
    setPower(power);
  }

  public Difficulty getDifficulty() {	return difficulty; }

  public void setDifficulty(Difficulty difficulty) {
    if (difficulty == null) throw new IllegalArgumentException("Difficulty needs to be valid.");
    this.difficulty = difficulty;
  }

  public float getSpeed() {	return speed; }

  public void setSpeed(float speed) {
    if (speed <= 0) throw new IllegalArgumentException("Speed needs to be valid.");
    this.speed = speed;
  }

  public List<KillerPerk> getPerks() { return Collections.unmodifiableList(perks); }

  public void setPerks(List<KillerPerk> perks) {
    if (perks == null)
      throw new IllegalArgumentException("Perks need to be valid.");

    if (perks.size() > MAX_PERKS)
      throw new IllegalArgumentException("You can register until 3 perks for this killer.");

    if (perks.contains(null))
      throw new IllegalArgumentException("All perks need to be valid.");

    if (new HashSet<>(perks).size() != perks.size())
      throw new IllegalArgumentException("Perks need to be different.");

    this.perks = new ArrayList<KillerPerk>(perks);
  }

  public Power getPower() {	return power; }

  public void setPower(Power power) {
    if (power == null) throw new IllegalArgumentException("Power needs to be valid.");
    this.power = power;
  }
}
