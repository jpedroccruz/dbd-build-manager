
package model;

import model.base.Perk;
import util.exceptions.BusinessException;

public class SurvivorPerk extends Perk {
  private Integer survivorId;

  public SurvivorPerk(String name, String description, Integer survivorId) {
    super(name, description);
    setSurvivorId(survivorId);
  }

  public SurvivorPerk(int id, String name, String description, Integer survivorId) {
    this(name, description, survivorId);
    setId(id);
  }

  public Integer getSurvivorId() {
    return survivorId;
  }

  public void setSurvivorId(Integer survivorId) {
    // null = perk sem survivor vinculado (opcao "Nenhum")
    if (survivorId != null && survivorId <= 0)
      throw new BusinessException("Survivor ID needs to be valid.");

    this.survivorId = survivorId;
  }
}
