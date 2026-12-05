import enums.Difficulty;

public class Killer extends Character {
  private Difficulty difficulty;
  private float speed;

  public Killer(String name, String description, String lore, String chapter, boolean isDLCCharacter, Difficulty difficulty, float speed) {
    super(name, description, lore, chapter, isDLCCharacter);

    this.difficulty = difficulty;
    this.speed = speed;

  }

  public Killer(int id, String name, String description, String lore, String chapter, boolean isDLCCharacter, Difficulty difficulty, float speed) {
    super(id, name, description, lore, chapter, isDLCCharacter);

    this.difficulty = difficulty;
    this.speed = speed;
  }

  public Difficulty getDifficulty() {	return difficulty; }

  public void setDifficulty(Difficulty difficulty) {	this.difficulty = difficulty; }

  public float getSpeed() {	return speed; }

  public void setSpeed(float speed) {	this.speed = speed; }
}
