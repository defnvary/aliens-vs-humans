public class Entity {

    private String name;
    private int hp;
    private int atk;
    private int maxHp;

    public Entity(String name, int maxHp, int atk) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp; // starts at max health
        this.atk = atk;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return hp;
    }

    public int getAtk() {
        return atk;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHealth(int hp) {
        if (hp > maxHp) System.out.println("Maximum Health is: " + maxHp);
        else this.hp = hp;
    }

    public void setAtk(int atk) {
        this.atk = atk;
    }

    public void takeDamage(int damage) {
        if (damage > 0) {
            if (hp - damage <= 0) {
                hp = 0;
                System.out.println("You died!");
            } else hp -= damage;
        } else System.out.println("Negative damage? Are you joking?");
    }
}