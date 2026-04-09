import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class AlienTest {

    @Test
    public void testAlienCreation() {
        Alien alien = new Alien("Chamalien", 100, 20, "warrior");

        alien.takeDamage(50);
        assertEquals(50, alien.getHealth());

        //alien.regenerate();
        //assertEquals(70, alien.getHealth());
    }

    @Test
    public void testRaceRegen() {
        Alien alien = new Alien("Chamalien", 100, 20);

        alien.takeDamage(20);
        alien.regenerate();
        assertEquals(90, alien.getHealth());

        alien.setHealth(alien.getMaxHp());
        alien.setRace("warrior");
        alien.takeDamage(50);
        alien.regenerate();

        assertEquals(70, alien.getHealth());
    }
}