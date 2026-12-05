public class SurvivorPerk extends Perk {
  private Survivor survivor;

  public SurvivorPerk(String name, String description, Survivor survivor) {
    super(name, description);

    this.survivor = survivor;
  }


  public SurvivorPerk(int id, String name, String description, Survivor survivor) {
    super(id, name, description);

    this.survivor = survivor;
  }

  public Survivor getSurvivor() { return survivor; }

  public void setSurvivor(Survivor survivor) { this.survivor = survivor; }
}
