import enums.Difficulty;

public class Killer extends Character {
  private Difficulty difficulty;
  private float speed;
  private Perk[] perks;
  private Power power;

  public Killer(String name, String description, String lore, String chapter, boolean isDLCCharacter, Difficulty difficulty, float speed, Perk[] perks, Power power) {
    super(name, description, lore, chapter, isDLCCharacter);

    this.difficulty = difficulty;
    this.speed = speed;
    this.perks = perks;
    this.power = power;
  }

  public Killer(int id, String name, String description, String lore, String chapter, boolean isDLCCharacter, Difficulty difficulty, float speed, Perk[] perks, Power power) {
    super(id, name, description, lore, chapter, isDLCCharacter);

    this.difficulty = difficulty;
    this.speed = speed;
    this.perks = perks;
    this.power = power;
  }

  public Difficulty getDifficulty() {	return difficulty; }

  public void setDifficulty(Difficulty difficulty) {	this.difficulty = difficulty; }

  public float getSpeed() {	return speed; }

  public void setSpeed(float speed) {	this.speed = speed; }

  public Perk[] getPerks() { return perks; }

  public void setPerks(Perk[] perks) { this.perks = perks; }

  public Power getPower() {	return power; }

  public void setPower(Power power) {	this.power = power; }
}
