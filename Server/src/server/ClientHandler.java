package server;
import common.Response;
import common.Request;

import java.io.*;
import java.net.Socket;
import java.util.List;


public class ClientHandler implements Runnable{
    private Socket socket;
    private ObjectInputStream in;
    private ObjectOutputStream out;
    private Database database;
    private FileManager fileManager;
    private String currentUser = null;
    private int currentUserId = -1;

    public ClientHandler(Socket socket, Database database, FileManager fileManager) {
        this.socket = socket;
        this.database = database;
        this.fileManager = fileManager;
    }


    @Override
    public void run() {
        try {
            in = new ObjectInputStream(socket.getInputStream());
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();

            while(true) {
                try {
                    Request request = (Request) in.readObject();
                    Response response = handleRequest(request);
                    out.writeObject(response);
                    out.flush();
                }catch(EOFException e) {
                    break;
                }
            }
        } catch(Exception e) {
            System.out.println("Client disconnected: " + e.getMessage());
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private RequestHandler getHandler(String type){
        switch (type) {
            case "LOGIN": return new LoginHandler();
            case "REGISTER": return new RegisterHandler();
            case "UPLOAD": return new UploadHandler();
            case "DOWNLOAD": return new DownloadHandler();
            case "DELETE": return  new DeleteHandler();
            case "LIST": return new ListHandler();
            default: return null;
        }
    }
    private Response handleRequest(Request request){
        RequestHandler handler = getHandler(request.type);
        if(handler != null){
            return handler.handle(request, database, fileManager);
        } else {
            Response response = new Response();
            response.status = "ERROR";
            response.message = "Unknown Request Type";
            return response;
        }

    }

}
