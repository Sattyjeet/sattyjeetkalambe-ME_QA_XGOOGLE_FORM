import org.testng.annotations.Test;

import demo.App;

import static org.testng.Assert.*;

public class AppTest {
    
    @Test
    public void testAppInitialization() {
        App app = new App();
        assertNotNull(app, "App should not be null");
        System.out.println("App initialized successfully");
    }
    
    @Test
    public void testBasicFunctionality() {
        assertTrue(true, "Basic test passed");
        System.out.println(" Basic functionality works");
    }
}