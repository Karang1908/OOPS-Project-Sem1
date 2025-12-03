package server;

public class ServerMain {
    public static void main(String[] args) {
            CloudServer server = new CloudServer();
            server.start(12345);
    }
}
