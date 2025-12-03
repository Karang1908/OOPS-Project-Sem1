package server;
import common.Request;
import common.Response;

public abstract class FileHandler extends RequestHandler {

    protected boolean isLoggedIn (String username){
        return username != null && !username.isEmpty();
    }
}
