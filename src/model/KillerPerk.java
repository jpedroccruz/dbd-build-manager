
package model;

import model.base.Perk;
import util.exceptions.BusinessException;

public class KillerPerk extends Perk {
  private Integer killerId;

  public KillerPerk(String name, String description, Integer killerId) {
    super(name, description);
    setKillerId(killerId);
  }

  public KillerPerk(int id, String name, String description, Integer killerId) {
    this(name, description, killerId);
    setId(id);
  }

  public Integer getKillerId() {
    return killerId;
  }

  public void setKillerId(Integer killerId) {
    // null = perk sem killer vinculado (opcao "Nenhum")
    if (killerId != null && killerId <= 0)
      throw new BusinessException("Killer ID needs to be valid.");

    this.killerId = killerId;
  }
}
