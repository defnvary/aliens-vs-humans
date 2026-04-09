public class Human extends Entity {

    private int armour;

    public Human(String name, int maxHp, int atk, int armour) {
        super(name, maxHp, atk);
        this.armour = armour;
    }

    public void setArmour(int armour) {
        this.armour = armour;
    }

    public int getArmour() {
        return armour;
    }

    @Override
    public void takeDamage(int damage) {
        if (damage > armour) super.takeDamage(damage - armour);
        else System.out.println("armour protection > damage");
    }
}