package lt.viko.eif.kskrebe.server;

public class ServerMain {

    public static void main(String[] args) throws Exception {

        int port = 5000;

        XmlFileProvider provider = new XmlFileProvider("xml");
        XmlFileStorage storage = new XmlFileStorage("xml");

        XmlServer server = new XmlServer(port, provider, storage);

        server.start();
    }
}