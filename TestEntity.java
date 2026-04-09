import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TestEntity {

    Entity entity = new Entity("Boox", 44, 10);

    @Test
    public void testInstantiation() {
        assertEquals(entity.getName(), "Boox");
        assertEquals(entity.getHealth(), 44);
        assertEquals(entity.getAttack(), 10);
    }
    
}