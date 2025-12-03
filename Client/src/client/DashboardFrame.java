package client;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import common.Request;
import common.Response;

public class DashboardFrame extends JFrame {
    private ServerConnection connection;
    private String username;
    private JTable fileTable;
    private DefaultTableModel tableModel;

    public DashboardFrame (ServerConnection connection, String username){
        this.connection = connection;
        this.username = username;

        setTitle("Cloud File Manager - " + username);
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        //top panel
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Welcome, " + username));
        add(topPanel, BorderLayout.NORTH);

        //file list
        String[] columns = {"Filename"};
        tableModel = new DefaultTableModel(columns, 0);
        fileTable = new JTable(tableModel);
        add(new JScrollPane(fileTable), BorderLayout.CENTER);

        //==========================================================\\

        //button logic
        JPanel bottomPanel = new JPanel();
        JButton uploadButton = new JButton("Upload");
        JButton downloadButton = new JButton("Download");
        JButton deleteButton = new JButton("Delete");
        JButton refreshButton = new JButton("Refresh");

        uploadButton.addActionListener(e -> uploadFile());
        downloadButton.addActionListener(e -> downloadFile());
        deleteButton.addActionListener(e -> deleteFile());
        refreshButton.addActionListener(e -> refreshFileList());

        bottomPanel.add(uploadButton);
        bottomPanel.add(downloadButton);
        bottomPanel.add(deleteButton);
        bottomPanel.add(refreshButton);
        add(bottomPanel, BorderLayout.SOUTH);

        refreshFileList();
        setVisible(true);

    }


    //refrshing file list
    private void refreshFileList() {
        Request request = new Request();
        request.type = "LIST";
        request.username = username;

        Response response = connection.sendRequest(request);

        if ("SUCCESS".equals(response.status)) {
            tableModel.setRowCount(0); // Clear table
            if (response.fileList != null) {
                for (String file : response.fileList) {
                    tableModel.addRow(new Object[]{file});
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, response.message, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    //file upload
    private void uploadFile() {
        JFileChooser fileChooser = new JFileChooser();
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                byte[] fileData = Files.readAllBytes(file.toPath());

                Request request = new Request();
                request.type = "UPLOAD";
                request.username = username;
                request.filename = file.getName();
                request.filedata = fileData;

                Response response = connection.sendRequest(request);
                JOptionPane.showMessageDialog(this, response.message);
                refreshFileList();
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error reading file", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    //download file
    private void downloadFile() {
        int selectedRow = fileTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a file to download");
            return;
        }

        String filename = (String) tableModel.getValueAt(selectedRow, 0);

        Request request = new Request();
        request.type = "DOWNLOAD";
        request.username = username;
        request.filename = filename;

        Response response = connection.sendRequest(request);

        if ("SUCCESS".equals(response.status)) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setSelectedFile(new File(filename));
            if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();
                try {
                    Files.write(file.toPath(), response.filedata);
                    JOptionPane.showMessageDialog(this, "File downloaded successfully");
                } catch (IOException e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error saving file", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, response.message, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    //file delete
    private void deleteFile() {
        int selectedRow = fileTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a file to delete");
            return;
        }

        String filename = (String) tableModel.getValueAt(selectedRow, 0);

        Request request = new Request();
        request.type = "DELETE";
        request.username = username;
        request.filename = filename;

        Response response = connection.sendRequest(request);
        JOptionPane.showMessageDialog(this, response.message);
        refreshFileList();
    }
}
