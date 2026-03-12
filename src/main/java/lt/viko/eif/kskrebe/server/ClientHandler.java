package lt.viko.eif.kskrebe.server;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Apdoroja kliento užklausą.
 */
public class ClientHandler {

    private final Socket socket;
    private final XmlFileProvider provider;
    private final XmlFileStorage storage;

    public ClientHandler(Socket socket, XmlFileProvider provider, XmlFileStorage storage) {
        this.socket = socket;
        this.provider = provider;
        this.storage = storage;
    }

    public void handle() {
        try (
                Socket clientSocket = socket;
                BufferedInputStream input = new BufferedInputStream(clientSocket.getInputStream());
                BufferedOutputStream output = new BufferedOutputStream(clientSocket.getOutputStream())
        ) {
            String line = readLine(input);
            if (line == null || line.isBlank()) {
                return;
            }

            String[] parts = line.split(" ", 2);
            String command = parts[0];

            switch (command) {
                case "GET_XML" -> handleGetXml(parts, output);
                case "SEND_XML" -> handleSendXml(parts, input, output);
                default -> writeError(output, "Nežinoma komanda: " + command);
            }
        } catch (Exception e) {
            System.err.println("Klaida klientui: " + e);
        }
    }

    private void handleGetXml(String[] parts, BufferedOutputStream output) throws IOException {
        if (parts.length == 1) {
            List<String> files = provider.listXmlFiles();
            writeLine(output, "OK");
            writeLine(output, String.valueOf(files.size()));
            for (String file : files) {
                writeLine(output, file);
            }
            return;
        }

        String name = parts[1];
        byte[] data = provider.readXmlBytes(name);
        writeLine(output, "OK");
        writeLine(output, String.valueOf(data.length));
        output.write(data);
        output.flush();
    }

    private void handleSendXml(String[] parts, BufferedInputStream input, BufferedOutputStream output) throws IOException {
        if (parts.length < 2 || parts[1].isBlank()) {
            writeError(output, "Nenurodytas XML įrašo vardas.");
            return;
        }

        String name = parts[1];
        String sizeLine = readLine(input);
        int size = Integer.parseInt(sizeLine);
        byte[] data = input.readNBytes(size);
        if (data.length != size) {
            throw new IOException("Tikėtasi " + size + " baitų, gauta " + data.length + ".");
        }

        storage.save(name, data);
        writeLine(output, "OK");
        writeLine(output, "XML išsaugotas");
    }

    private void writeError(BufferedOutputStream output, String message) throws IOException {
        writeLine(output, "ERROR");
        writeLine(output, message);
    }

    private static void writeLine(BufferedOutputStream output, String value) throws IOException {
        output.write((value + "\n").getBytes(StandardCharsets.UTF_8));
        output.flush();
    }

    private static String readLine(BufferedInputStream input) throws IOException {
        StringBuilder builder = new StringBuilder();
        int read;
        while ((read = input.read()) != -1) {
            if (read == '\n') {
                break;
            }
            if (read != '\r') {
                builder.append((char) read);
            }
        }

        if (read == -1 && builder.isEmpty()) {
            return null;
        }
        return builder.toString();
    }
}
