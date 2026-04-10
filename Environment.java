import java.util.ArrayList;

public class Environment {

    private ArrayList<Entity> entities;

    public Environment() {
        entities = new ArrayList<>();
    }

    public void addEntity(Entity entity) {
        entities.add(entity);
    }

    public boolean removeEntity(Entity entity) {
        return entities.remove(entity);
    }

    public boolean containsEntity(Entity e) {
        return entities.contains(e);
    }

    public void combat(Entity attacker, Entity defender) {
        if (attacker != null && defender != null && containsEntity(defender) && containsEntity(attacker)) {
            defender.takeDamage(attacker.getAtk());
            if (defender.getHealth() == 0) removeEntity(defender);
        } else System.out.println("Needs two non null entities and both entities should be in the environment");
    }

    public int getEntityCount() {
        return entities.size();
    }

}
