package common;
import java.io.Serializable;
//used because sockets and prevention of writing manual encoding and decoding scripts

public abstract class NetworkMessage implements Serializable {
    private static final long serialVersionUID = 1L;
}
