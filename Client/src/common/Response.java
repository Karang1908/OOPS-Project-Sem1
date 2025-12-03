package common;
import java.io.Serializable;
import java.util.List;

public class Response extends NetworkMessage {
    private static final long serialVersionUID = 1L;

    public String status;                   // --- success or error
    public String message;
    public byte[] filedata;                 // --- for download
    public List<String> fileList;           // --- to list files


    public Response (){
    }


}
// shows the response sent from the server to the client
// provides feedback to the client for the request they had made
