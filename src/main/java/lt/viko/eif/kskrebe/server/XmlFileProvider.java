package lt.viko.eif.kskrebe.server;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Klasė atsakinga už XML failų nuskaitymą iš serverio katalogo.
 */
public class XmlFileProvider {

    private final Path xmlDirectory;

    public XmlFileProvider(String xmlDirectoryPath) {
        this.xmlDirectory = Paths.get(xmlDirectoryPath);
    }

    /**
     * Grąžina visų XML failų pavadinimus.
     */
    public List<String> listXmlFiles() throws IOException {

        try (var stream = Files.list(xmlDirectory)) {

            return stream
                    .filter(path -> path.toString().endsWith(".xml"))
                    .map(path -> path.getFileName().toString().replace(".xml", ""))
                    .collect(Collectors.toList());
        }
    }

    /**
     * Nuskaito konkretų XML failą.
     */
    public byte[] readXmlBytes(String name) throws IOException {

        Path file = xmlDirectory.resolve(name + ".xml");

        if (!Files.exists(file)) {
            throw new IOException("XML failas nerastas: " + name);
        }

        return Files.readAllBytes(file);
    }
}