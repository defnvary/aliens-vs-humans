import org.junit.Test;
import static org.junit.Assert.*;

public class HumanTest {

    @Test
    public void testHumanCreation() {
        Human human = new Human("Peuman", 100, 20, 10);

        assertEquals(10, human.getArmour());
    }

    @Test
    public void testTakeDamage() {
        Human human = new Human("Peuman", 100, 20, 10);

        // damage less than armour
        human.takeDamage(5);
        assertEquals(100, human.getHealth());

        human.setHealth(human.getMaxHp());
        // damage greater than armour
        human.takeDamage(40);
        assertEquals(70, human.getHealth());
    }
}