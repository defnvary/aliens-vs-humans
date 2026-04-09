import org.junit.Test;
import static org.junit.Assert.*;

public class EntityTest {

    @Test
    public void testEntityCreation() {
        Entity entity =  new Entity("Rohentity", 100, 40);

        // tests individual variable values using getters
        assertEquals("Rohentity", entity.getName());
        assertEquals(100, entity.getMaxHp());
        assertEquals(entity.getMaxHp(), entity.getHealth());
        assertEquals(40, entity.getAtk());
    }
    
    @Test
    public void testTakeDamage() {
        Entity entity = new Entity("Noentity", 100, 40);
        entity.takeDamage(30);
        assertEquals(70, entity.getHealth());
        entity.setHealth(entity.getMaxHp());
        entity.takeDamage(150);
        assertEquals(0, entity.getHealth());
        entity.setHealth(entity.getMaxHp());
        entity.takeDamage(-10);
        assertEquals(100, entity.getHealth());
    }
}