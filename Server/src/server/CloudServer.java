package server;
import java.net.ServerSocket;
import java.net.Socket;

public class CloudServer {
    private ServerSocket serverSocket;
    private Database database;
    private FileManager fileManager;


    public CloudServer(){
        database = new Database();
        fileManager = new FileManager();
    }


    public void start(int port){
        try {
            serverSocket = new ServerSocket(port);
            System.out.println("Cloud Server started on port : " + port);
            System.out.println("Waiting for Connections");
            System.out.println("========================================");

            while (true) {
                Socket client = serverSocket.accept();
                System.out.println("New client connected : " + client.getInetAddress());

                ClientHandler handler = new ClientHandler(client, database, fileManager);
                new Thread(handler).start();

            }


        }catch (Exception e){
            e.printStackTrace();
        }
    }


}
