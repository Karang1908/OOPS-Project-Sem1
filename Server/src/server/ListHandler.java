package server;
import common.Request;
import common.Response;

public class ListHandler extends FileHandler {
    @Override
    public Response handle(Request req, Database db, FileManager fm){
        Response response = new Response();
        response.fileList = fm.listFiles(req.username);
        response.status = "SUCCESS";
        return response;
    }
}
