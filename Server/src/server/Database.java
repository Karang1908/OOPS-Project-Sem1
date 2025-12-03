package server;

import java.sql.*;

public class Database {
    private Connection connection;
    private final String DB_URL = "jdbc:sqlite:../database/cloud.db";

    //making database
    private void initializeDatabase() {
        try (Statement stmt = connection.createStatement()) {
            //making users table
            String usersTable = "CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "username TEXT UNIQUE," +
                    "password TEXT," +
                    "storage_used INTEGER DEFAULT 0," +
                    "storage_limit INTEGER DEFAULT 104857600" +
                    ")";
            stmt.execute(usersTable);

            //making files table
            String filesTable = "CREATE TABLE IF NOT EXISTS files (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "user_id INTEGER," +
                    "filename TEXT," +
                    "filesize INTEGER," +
                    "upload_date TEXT," +
                    "FOREIGN KEY(user_id) REFERENCES users(id)" +
                    ")";
            stmt.execute(filesTable);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Database(){
        try{
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection(DB_URL);
            initializeDatabase();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    // registration
    public boolean registerUser(String username, String password) {
        String sql = "INSERT INTO users(username, password) VALUES(?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)){
        pstmt.setString(1, username);
        pstmt.setString(2, password);
        pstmt.executeUpdate();
        return true;
        } catch (SQLException e){
            return false;
        }
    }

    //login
    public boolean loginUser(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)){
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    //retrieving userid
    public int getUserId(String username){
        String sql = "SELECT id FROM users WHERE username = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    //retreiving File size
    private long getFileSize(int userId, String filename) {
        String sql = "SELECT filesize FROM files WHERE user_id = ? AND filename = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            pstmt.setString(2, filename);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getLong("filesize");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }


    //updating storage used
    private void updateStorageUsed(int userId, long sizeChange) {
        String sql = "UPDATE users SET storage_used = storage_used + ? WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, sizeChange);
            pstmt.setInt(2, userId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



    //file upload
    public void addFile (int userId, String filename, long filesize){
        String sql = "INSERT INTO files(user_id, filename, filesize, upload_date) VALUES(?, ?, ?, datetime('now'))";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)){
            pstmt.setInt(1, userId);
            pstmt.setString(2, filename);
            pstmt.setLong(3, filesize);
            pstmt.executeUpdate();

            updateStorageUsed(userId, filesize);
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    //file delete
    public void removeFile(int userId, String filename){
        long size = getFileSize(userId, filename);

        String sql = "DELETE FROM files WHERE user_id = ? AND filename = ?";
        try(PreparedStatement pstmt = connection.prepareStatement(sql)){
            pstmt.setInt(1, userId);
            pstmt.setString(2, filename);
            pstmt.executeUpdate();

            updateStorageUsed(userId, -size);
        }catch (SQLException e){
            e.printStackTrace();
        }
    }


    //final storage used
    public long getStorageUsed(int userId) {
        String sql = "SELECT storage_used FROM users WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getLong("storage_used");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}

