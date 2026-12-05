import java.util.ArrayList;
import java.util.List;

import enums.Difficulty;

public class Killer extends Character {
  private Difficulty difficulty;
  private float speed;
  private List<KillerPerk> perks;
  private Power power;

  public Killer(String name, String description, String lore, String chapter, boolean isDLCCharacter, Difficulty difficulty, float speed, List<KillerPerk> perks, Power power) {
    super(name, description, lore, chapter, isDLCCharacter);

    this.difficulty = difficulty;
    this.speed = speed;
    this.perks = new ArrayList<KillerPerk>(perks);
    this.power = power;
  }

  public Killer(int id, String name, String description, String lore, String chapter, boolean isDLCCharacter, Difficulty difficulty, float speed, List<KillerPerk> perks, Power power) {
    super(id, name, description, lore, chapter, isDLCCharacter);

    this.difficulty = difficulty;
    this.speed = speed;
    this.perks = new ArrayList<KillerPerk>(perks);
    this.power = power;
  }

  public Difficulty getDifficulty() {	return difficulty; }

  public void setDifficulty(Difficulty difficulty) {	this.difficulty = difficulty; }

  public float getSpeed() {	return speed; }

  public void setSpeed(float speed) {	this.speed = speed; }

  public List<KillerPerk> getPerks() { return perks; }

  public void setPerks(List<KillerPerk> perks) { this.perks = new ArrayList<KillerPerk>(perks); }

  public Power getPower() {	return power; }

  public void setPower(Power power) {	this.power = power; }
}
