public class Human extends Entity {
    private boolean armour;

    public Human(String name, int health) {
        super(name, health);
    }

    public void wearArmour(boolean wear) {
        armour = wear;
    }

    @Override
    public void takeDamage(int damage) {
        if (armour) {
            super.takeDamage(damage - 10);
        } else super.takeDamage(damage);
    }

    public void eatFood() {
        setHealth(getHealth() + 10);
    }

    
    public void showSkills() {
        activateSkill("Running");
        activateSkill("Talking");
        System.out.print("Skills: ");
        for (String skill : this.getSkills()) {
            System.out.print(skill + " ");
        }
        System.out.println();
    }
    

    public static void main(String[] args) {
        Human h1 = new Human("Wafer", 30);
        h1.wearArmour(true);
        h1.takeDamage(20);
        h1.showSkills();
        System.out.println(h1.getHealth());
    }
}
