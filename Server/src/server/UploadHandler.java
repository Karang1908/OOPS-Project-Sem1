package server;
import common.Request;
import common.Response;
import java.io.IOException;

public class UploadHandler extends FileHandler{
    @Override
    public Response handle (Request req, Database db, FileManager fm){
        Response response = new Response();

        int userID = db.getUserId(req.username);

        if (userID == -1) {
            response.status = "ERROR";
            response.message = "User Not Found";
            return response;
        }

        try {
            fm.saveFile(req.username, req.filename, req.filedata);
            db.addFile(userID, req.filename, req.filedata.length);
            response.status = "SUCCESS";
            response.message = "File Uploaded Successfully";

        } catch (IOException e) {
            response.status = "ERROR";
            response.message = "Upload Failed" + e.getMessage();
        }

        return response;
    }
}
