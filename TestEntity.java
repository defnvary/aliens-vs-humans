import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TestEntity {
    Entity entity = new Entity("walter", 50);

    @Test
    public void testEntity() {
        assertEquals(entity.getHealth(), 50);
    }    
}
