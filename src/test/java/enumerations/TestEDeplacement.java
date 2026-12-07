package enumerations;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TestEDeplacement {

    @Test
    public void nombreDeCasesParCommande() {
        assertEquals(1, EDeplacement.A.getNombreCases());
        assertEquals(0, EDeplacement.G.getNombreCases());
        assertEquals(0, EDeplacement.D.getNombreCases());
    }
}
