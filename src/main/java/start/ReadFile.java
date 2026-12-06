package start;

import java.io.FileNotFoundException;
import java.util.logging.Level;
import java.util.logging.Logger;

import dao.FileReader;

public class ReadFile {

	private static final Logger LOGGER = Logger.getLogger(ReadFile.class.getName());

	public static void main(String[] args) {
		FileReader reader = new FileReader();
		try {
			System.out.println(reader.read());
		} catch (FileNotFoundException e) {
			LOGGER.log(Level.SEVERE, "Fichier introuvable", e);
		}
	}
}
