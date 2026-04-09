import java.util.List;
import java.util.ArrayList;

public class Entity {
    private int health; // max 100, min 0
    private String name;
    private List<String> skills;
    private boolean weapon;

    public Entity(String name, int health) {
        this.name = name;
        this.health = health;
        skills = new ArrayList<>();
        weapon = false;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getHealth() {
        return health;
    }

    public void takeDamage(int damage) {
        health -= damage;
    } 

    public void dealDamage(Entity entity, int damage) {
        if (weapon) {
            entity.takeDamage(damage);
        } else System.out.println("use weapon for dealing damage");
    }

    public void activateSkill(String skill) {
        skills.add(skill);
    }

    public List<String> getSkills() {
        return skills;
    }

    public void useWeapon(boolean use) {
        weapon = use;
    }
}
