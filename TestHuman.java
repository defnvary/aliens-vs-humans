import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TestHuman {

    Human human1 = new Human("Mickey", 50, 20, 15);
    
    @Test
    public void testInstantiation() {
        assertEquals(human1.getName(), "Mickey");
        assertEquals(human1.getHealth(), 50);
        assertEquals(human1.getAttack(), 40);
        assertEquals(human1.armourPow(), 15);
    }

    @Test
    public void testTakeDamage() {
        Human human2 = new Human("Mockey", 50, 10, 10);
        // human1's health = 50 - Math.max(human2 attack - armour, 0)
        human1.takeDamage(human2);
        assertEquals(human1.getHealth(), 50);
    }
}
