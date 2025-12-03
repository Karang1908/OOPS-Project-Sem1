##  How to Run:

### Prerequisites
*   Java JDK 8 or higher.
*   **Important**: You must have `sqlite-jdbc.jar` in the `CloudFileManager/lib/` folder.

### 1. Compile & Run Server
Open a terminal in `CloudFileManager/Server`:

```bash
# Compile (including common package)
javac -d bin -cp "../lib/*" src/server/*.java src/common/*.java

# Run
java -cp "bin:../lib/*" server.ServerMain
```

### 2. Compile & Run Client
Open a new terminal in `CloudFileManager/Client`:

```bash
# Compile (including common package)
javac -d bin src/client/*.java src/common/*.java

# Run
java -cp bin client.ClientMain
```

### 3. Usage
1.  **Server**: Ensure it says "Waiting for connections...".
2.  **Client**: Enter `localhost` and port `12345` (default).
3.  **Register**: Create a new account.
4.  **Login**: Access your dashboard to upload/download files.
###
###
###
###
### Karan Garg - 2024A7PS0249U
### 
