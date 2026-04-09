public class Human extends Entity {
    private int armour;

    Human (String name, int health, int attack, int armour) {
        super(name, health, attack);
        this.armour = armour;
    }

    public void takeDamage(Entity entityAtk) {
        this.setHealth(this.getHealth() + Math.max(entityAtk.getAttack() - armour, 0));
        System.out.println("Remaining Health: " + this.getHealth());
    }

    public int armourPow() {
        return armour;
    }
    
}
