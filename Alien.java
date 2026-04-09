public class Alien extends Entity {

    private String race;

    public Alien(String name, int maxHp, int atk, String race) {
        super(name, maxHp, atk);
        this.race = race;
    }

    public Alien(String name, int maxHp, int atk) {
        super(name, maxHp, atk);
        this.race = null;
    }

    public void setRace(String race) {
        this.race = race;
    }

    public String getRace() {
        return this.race;
    }

    public void regenerate() {
        int regenPercent;
        if (race == null) regenPercent = 10;
        else if (race.equals("warrior")) {
            regenPercent = 20;
        } else if (race.equals("scout")) regenPercent = 30;
        else regenPercent = 10;

        this.setHealth(this.getHealth() + (int) (regenPercent * 0.01 * getMaxHp()));
    }
}