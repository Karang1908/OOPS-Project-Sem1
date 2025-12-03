package client;
import java.io.*;
import java.net.Socket;
import common.Request;
import common.Response;

public class ServerConnection {
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private String host;
    private int port;

    public boolean connect (String host, int port){
        this.host = host;
        this.port = port;

        try{
            socket = new Socket(host, port);
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());
            return true;

        }catch (IOException e){
            e.printStackTrace();
            return false;
        }
    }

    public Response sendRequest(Request request){
        try{
            out.writeObject(request);
            out.flush();
            return (Response) in.readObject();
        } catch (Exception e){
            e.printStackTrace();
            Response errorResponse = new Response();
            errorResponse.status = "ERROR";
            errorResponse.message = "Connection error: " + e.getMessage();
            return errorResponse;
        }
    }


    public void disconnect() {
        try {
            if (socket != null) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
