package server;
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private final String STORAGE_ROOT = "../storage/users/";

    public FileManager() {
        new File(STORAGE_ROOT).mkdirs();
    }

    public void createUserDirectory(String username){
        new File(STORAGE_ROOT + username).mkdirs();
    }

    public void saveFile (String username, String filename, byte[] data) throws IOException{
        Path path = Paths.get(STORAGE_ROOT + username + "/" + filename);
        Files.write(path, data);
    }

    public byte[] readFile (String username, String filename) throws IOException {
        Path path = Paths.get(STORAGE_ROOT + username + "/" + filename);
        return Files.readAllBytes(path);
    }

    public void deleteFile(String username, String filename) throws IOException{
        Path path = Paths.get(STORAGE_ROOT + username + "/" + filename);
        Files.deleteIfExists(path);
    }

    public List<String> listFiles (String username) {
        File folder = new File(STORAGE_ROOT + username);
        File[] listOfFiles = folder.listFiles();
        List<String> files = new ArrayList<>();

        if(listOfFiles != null) {
            for (File file : listOfFiles){
                if(file.isFile()){
                    files.add(file.getName());
                }
            }
        }
        return files;
    }


}
