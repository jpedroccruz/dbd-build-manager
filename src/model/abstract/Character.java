public abstract class Character {
  private int id;
  private String name;
  private String description;
  private String lore;
  private String chapter;
  private boolean isDLCCharacter;

  public int getId() { return id; }

  public void setId(int id) { this.id = id; }

  public String getName() { return name; }

  public void setName(String name) { this.name = name; }

  public String getDescription() { return description; }

  public void setDescription(String description) { this.description = description; }

  public String getLore() { return lore; }

  public void setLore(String lore) { this.lore = lore; }

  public String getChapter() { return chapter; }

  public void setChapter(String chapter) { this.chapter = chapter; }

  public boolean isDLCCharacter() {
    return isDLCCharacter;
  }

  public void setDLCCharacter(boolean isDLCCharacter) { this.isDLCCharacter = isDLCCharacter; }
}
