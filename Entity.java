// takeDamage() logic is a little messed up (in Both Human and Alien),
// i should refactor that to 
// attack() (that would make more sense)

public class Entity {
    private String name;
    private int health;
    private int attack;

    Entity (String name, int health, int attack) {
        this.name = name;
        this.health = health;
        this.attack = attack;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getAttack() {
        return attack;
    }
    
}