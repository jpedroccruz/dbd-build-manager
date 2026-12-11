package model.base;

import util.exceptions.BusinessException;

public abstract class Character {
  private int id;
  private String name;
  private String description;
  private String lore;
  private String chapter;
  private boolean isDLCCharacter;

  public Character(String name, String description, String lore, String chapter, boolean isDLCCharacter) {
    setName(name);
    setDescription(description);
    setLore(lore);
    setChapter(chapter);
    setDLCCharacter(isDLCCharacter);
  }

  public Character(int id, String name, String description, String lore, String chapter, boolean isDLCCharacter) {
    this(name, description, lore, chapter, isDLCCharacter);
    setId(id);
  }

  public int getId() { return id; }

  public void setId(int id) {
    if (this.id != 0)
      throw new BusinessException("Id has already been set.");
    if (id <= 0)
      throw new BusinessException("Id needs to be higher than 0.");

    this.id = id;
  }

  public String getName() { return name; }

  public void setName(String name) {
    if (name == null || name.isBlank())
      throw new BusinessException("Name needs to be valid.");

    this.name = name.trim();
  }

  public String getDescription() { return description; }

  public void setDescription(String description) {
    if (description == null || description.isBlank())
      throw new BusinessException("Description needs to be valid.");

    this.description = description.trim();
  }

  public String getLore() { return lore; }

  public void setLore(String lore) {
    if (lore == null || lore.isBlank())
      throw new BusinessException("Lore needs to be valid.");

    this.lore = lore.trim();
  }

  public String getChapter() { return chapter; }

  public void setChapter(String chapter) {
    if (chapter == null || chapter.isBlank())
      throw new BusinessException("Chapter needs to be valid.");

    this.chapter = chapter.trim();
  }

  public boolean isDLCCharacter() {
    return isDLCCharacter;
  }

  public void setDLCCharacter(boolean isDLCCharacter) { this.isDLCCharacter = isDLCCharacter; }
}
