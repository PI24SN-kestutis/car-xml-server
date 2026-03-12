package lt.viko.eif.kskrebe.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * XML serveris, kuris laukia klientų prisijungimo
 * ir perduoda darbą jų apdorojimo klasei.
 */
public class XmlServer {

    private final int port;
    private final XmlFileProvider xmlFileProvider;
    private final XmlFileStorage xmlFileStorage;

    /**
     * Konstruktorius.
     *
     * @param port serverio prievadas
     * @param xmlFileProvider XML failo tiekėjas
     * @param xmlFileStorage gauto XML saugykla
     */
    public XmlServer(int port, XmlFileProvider xmlFileProvider, XmlFileStorage xmlFileStorage) {
        this.port = port;
        this.xmlFileProvider = xmlFileProvider;
        this.xmlFileStorage = xmlFileStorage;
    }

    /**
     * Paleidžia serverį ir nuolat laukia naujų klientų.
     *
     * @throws IOException jei nepavyksta atidaryti serverio prievado
     */
    public void start() throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveris paleistas");
            System.out.println("Klausomas prievadas: " + port);
            System.out.println("Laukiama klientų prisijungimo...");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Prisijungė klientas: " + clientSocket.getInetAddress());

                ClientHandler clientHandler = new ClientHandler(clientSocket, xmlFileProvider, xmlFileStorage);
                clientHandler.handle();
            }
        }
    }
}