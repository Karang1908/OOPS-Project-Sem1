package server;
import common.Request;
import common.Response;
import java.io.IOException;

public class DownloadHandler extends FileHandler {
    @Override
    public Response handle(Request req, Database db, FileManager fm){
        Response response = new Response();
        try {
            response.filedata = fm.readFile(req.username, req.filename);
            response.status = "SUCCESS";
            response.message = "Download Successful";
        } catch (IOException e){
            response.status = "ERROR";
            response.message = "Downlaod Failed";
        }
        return response;
    }

}
