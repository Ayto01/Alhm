package testen;

import domein.Spelbord;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SpelbordTest {

    @Test
    void constructor_maaktSpelbordObject() {
        Spelbord bord = new Spelbord();
        assertNotNull(bord); // Om te controleren dat het spelbord niet 'null' is 
        
        
    }
}
