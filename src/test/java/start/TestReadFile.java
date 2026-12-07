package start;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.junit.Test;

public class TestReadFile {

    @Test
    public void executionDuProgrammeDeLecture() {
        ReadFile.main(new String[0]);
    }

    @Test
    public void executionSansFichierDeConfiguration() throws Exception {
        Path fichier = Paths.get("src/main/resources/tondeuse.txt");
        Path sauvegarde = Paths.get("src/main/resources/tondeuse.txt.bak");
        Files.move(fichier, sauvegarde);
        try {
            ReadFile.main(new String[0]);
        } finally {
            Files.move(sauvegarde, fichier);
        }
    }
}
