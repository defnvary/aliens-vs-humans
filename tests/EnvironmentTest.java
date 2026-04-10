import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class EnvironmentTest {
    Environment env = new Environment();
    Human human = new Human("Neoman", 100, 20, 0);

    @Test
    public void testAddEntity() {
        int count = env.getEntityCount();
        env.addEntity(human);
        assertEquals(count + 1, env.getEntityCount());
    }

    @Test
    public void testRemoveEntity() {
        assertEquals(false, env.removeEntity(human));
        env.addEntity(human);
        assertEquals(true, env.removeEntity(human));
    }

    @Test
    public void testContainsEntity() {
        assertEquals(false, env.containsEntity(human));
        env.addEntity(human);
        assertEquals(true, env.containsEntity(human));
    }

    @Test
    public void testCombat() {
        Alien attacker = new Alien("Villalien", 100, 20, "wizard");
        Human defender = new Human("Defenduman", 100, 20, 10);

        env.addEntity(attacker);
        env.addEntity(defender);

        env.combat(attacker, defender);
        assertEquals(90, defender.getHealth());

        env.removeEntity(defender);
        env.combat(attacker, defender);
        assertEquals(90, defender.getHealth());

        env.combat(attacker, null);
        assertEquals(90, defender.getHealth());
    }

}
