package server;

import common.Request;
import common.Response;

public abstract class RequestHandler {
    public abstract Response handle(Request req, Database db, FileManager fm);

}
