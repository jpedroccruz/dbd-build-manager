package model.base;

import util.exceptions.BusinessException;

public abstract class Build {
  private int id;
  private String title;
  private String description;

  public Build(String title, String description) {
    setTitle(title);
    setDescription(description);
  }

  public Build(int id, String title, String description) {
    this(title, description);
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

  public String getTitle() { return title; }

  public void setTitle(String title) {
    if (title == null || title.isBlank())
      throw new BusinessException("Title needs to be valid.");

    this.title = title.trim();
  }

  public String getDescription() { return description; }

  public void setDescription(String description) {
    if (description == null || description.isBlank())
      throw new BusinessException("Description needs to be valid.");

    this.description = description.trim();
  }
}
