package dao;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class TestFileReader {

    @Test
    public void lectureDuFichierDeConfiguration() throws Exception {
        String contenu = new FileReader().read();

        assertFalse(contenu.isEmpty());
        assertTrue(contenu.contains("5 5 1 2 N"));
    }
}
