package server;
import common.Request;
import common.Response;


public class RegisterHandler extends AuthHandler{
    @Override
    public Response handle (Request req, Database db, FileManager fm){
        Response response = new Response();
        if (db.registerUser(req.username, req.password)){
            fm.createUserDirectory(req.username);
            response.status = "SUCCESS";
            response.message = "Registration Successful";
        }
        else {
            response.status = "ERROR";
            response.message = "Username Already Exists";
        }
        return response;
    }

}
