package common;
import java.io.Serializable;

public class Request extends NetworkMessage{
    private static final long serialVersionUID = 1L;

    public String type;                 // --- login,register,upload,download,delete,list
    public String username;
    public String password;             // --- login/register
    public String filename;             // --- file operations
    public byte[] filedata;             // --- for upload

    public Request () {
    }

}

// file shows the request sent from the client to the server
//acts as data transfer for client cmds.
