import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TestAlien {
    
    Alien alien1 = new Alien("Allen", 10, false);

    @Test
    public void testInstantiation() {
        assertEquals(alien1.getName(), "Allen");
        assertEquals(alien1.getHealth(), 100);
        assertEquals(alien1.getAttack(), 1000);
        assertEquals(alien1.getVisibility(), false);
    }

    @Test
    public void testTakeDamage() {
        Alien alien2 = new Alien("Kellen", 15, true);
        alien2.takeDamage(alien1);
        assertEquals(alien2.getHealth(), 90);
        alien1.takeDamage(alien2);
        assertEquals(alien1.getHealth(), 100);
    }

    @Test
    public void testRegenHealth() {
        Alien alien2 = new Alien("Mellen", 20, true);
        alien2.takeDamage(alien1);
        alien2.regenHealth();
        assertEquals(alien2.getHealth(), 100);
    }
}
