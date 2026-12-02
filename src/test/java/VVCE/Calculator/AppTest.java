package VVCE.Calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {
	
	App app = new App();

    /**
     * Rigorous Test :-)
     */
    @Test
    public void CheckAdd() {
        assertEquals(8, app.add(2, 6));
        
    }
    
    @Test
    public void CheckSub() {
                assertEquals(5, app.sub(10,5));
    }
}
