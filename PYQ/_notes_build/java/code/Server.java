import java.io.*;
import java.net.*;
public class Server {
    public static void main(String[] args) throws IOException {
        ServerSocket ss = new ServerSocket(5000);          // 1. open port
        System.out.println("Server waiting...");
        Socket s = ss.accept();                            // 2. wait for client
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        String msg = in.readLine();                        // 3. read
        System.out.println("Client says: " + msg);
        out.println("Hello Client, got: " + msg);          // 4. reply
        s.close(); ss.close();                             // 5. close
    }
}
