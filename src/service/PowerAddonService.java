package service;

import java.util.ArrayList;

import dao.PowerAddonDao;
import dao.PowerDao;
import model.PowerAddon;
import util.exceptions.BusinessException;

public class PowerAddonService {
  private final PowerAddonDao dao;
  private final PowerDao powerDao;

  public PowerAddonService(PowerAddonDao dao, PowerDao powerDao) {
    this.dao = dao;
    this.powerDao = powerDao;
  }

  public ArrayList<PowerAddon> listAll() {
    return dao.getAll();
  }

  public ArrayList<PowerAddon> listByPowerId(int powerId) {
    if (powerId <= 0)
      throw new BusinessException("Power ID needs to be valid.");
    return dao.getByPowerId(powerId);
  }

  public PowerAddon findById(int id) {
    if (id <= 0)
      throw new BusinessException("ID needs to be valid.");
    return dao.findById(id);
  }

  public boolean create(PowerAddon addon) {
    validateAddon(addon);
    return dao.create(addon);
  }

  public boolean update(PowerAddon addon) {
    if (addon == null)
      throw new BusinessException("Addon needs to be valid.");
    if (addon.getId() <= 0)
      throw new BusinessException("ID needs to be valid.");
    validateAddon(addon);
    return dao.update(addon);
  }

  public boolean delete(int id) {
    if (id <= 0)
      throw new BusinessException("ID needs to be valid.");
    return dao.delete(id);
  }

  private void validateAddon(PowerAddon addon) {
    if (addon == null)
      throw new BusinessException("Addon needs to be valid.");

    // Power associado deve existir
    if (powerDao.findById(addon.getPowerId()) == null)
      throw new BusinessException("Associated power does not exist.");
  }
}
