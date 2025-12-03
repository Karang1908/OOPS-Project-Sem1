package server;
import common.Request;
import common.Response;
import java.io.IOException;

public class DeleteHandler extends FileHandler {
    @Override
    public Response handle(Request req, Database db, FileManager fm){
        Response response = new Response();
        int userId = db.getUserId(req.username);


        try {
            fm.deleteFile(req.username, req.filename);
            db.removeFile(userId, req.filename);
            response.status = "SUCCESS";
            response.message = "Delete Successful";
        } catch (IOException e){
            response.status = "ERROR";
            response.message = "Delete Failed" + e.getMessage();
        }
        return response;
    }
}
