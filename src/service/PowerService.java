package service;

import java.util.ArrayList;

import dao.PowerDao;
import dao.txtfile.TxtFilePowerDao;
import model.Power;

public class PowerService {
  private final PowerDao dao;

  public PowerService(PowerDao dao) {
    this.dao = dao;
  }

  public ArrayList<Power> listAll() {
    // PowerDao não expõe getAll() na interface; cast para a implementação TXT.
    // Ideal: adicionar getAll() à interface PowerDao.
    return ((TxtFilePowerDao) dao).getAll();
  }

  public Power findById(int id) {
    if (id <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    return dao.findById(id);
  }

  public Power findByKillerId(int killerId) {
    if (killerId <= 0)
      throw new IllegalArgumentException("Killer ID needs to be valid.");
    return dao.getByKillerId(killerId);
  }

  public boolean create(Power power) {
    validatePower(power, true);
    return dao.create(power);
  }

  public boolean update(Power power) {
    if (power == null)
      throw new IllegalArgumentException("Power needs to be valid.");
    if (power.getId() <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    validatePower(power, false);
    return dao.update(power);
  }

  public boolean delete(int id) {
    if (id <= 0)
      throw new IllegalArgumentException("ID needs to be valid.");
    return dao.delete(id);
  }

  private void validatePower(Power power, boolean isCreate) {
    if (power == null)
      throw new IllegalArgumentException("Power needs to be valid.");

    // Nome único (no update, ignora o próprio power)
    for (Power existing : listAll()) {
      if (!isCreate && existing.getId() == power.getId())
        continue;
      if (existing.getName().equalsIgnoreCase(power.getName().trim()))
        throw new IllegalArgumentException("A power with this name already exists.");
    }
  }
}
