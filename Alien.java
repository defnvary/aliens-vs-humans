public class Alien extends Entity {

    private boolean visible;

    Alien(String name, int attack, boolean visible) {
        super(name, 100, attack);
        this.visible = visible;
    } 

    public void regenHealth() {
        this.setHealth(100);
        System.out.println("Health set to Max");
    }
    
    public void takeDamage(Entity entityAtk) {
        if (visible) {
            this.setHealth(this.getHealth() - entityAtk.getAttack());
            System.out.println("Health now: " + this.getHealth());
        } else {
            System.out.println("I am invisible !!!");
        }
    }

    public boolean getVisibility() {
        return visible;
    }
}