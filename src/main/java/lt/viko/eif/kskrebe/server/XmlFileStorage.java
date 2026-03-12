package lt.viko.eif.kskrebe.server;

import java.io.IOException;
import java.nio.file.*;

/**
 * Klasė atsakinga už XML failų išsaugojimą serveryje.
 */
public class XmlFileStorage {

    private final Path xmlDirectory;

    public XmlFileStorage(String xmlDirectoryPath) {
        this.xmlDirectory = Paths.get(xmlDirectoryPath);
    }

    /**
     * Išsaugo XML failą nurodytu pavadinimu.
     */
    public void save(String name, byte[] xmlBytes) throws IOException {

        Files.createDirectories(xmlDirectory);

        Path file = xmlDirectory.resolve(name + ".xml");

        Files.write(file, xmlBytes);
    }
}