package server;
import common.Request;
import common.Response;


public class LoginHandler extends AuthHandler{
        @Override
    public Response handle (Request req, Database db, FileManager fm){
            Response response = new Response();
            if (db.loginUser(req.username, req.password)){
                response.status = "SUCCESS";
                response.message = "Login Successful";
            }
            else {
                response.status = "ERROR";
                response.message = "Invalid Credentials";
            }
            return response;
        }

}
