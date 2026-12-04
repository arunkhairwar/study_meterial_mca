import java.io.*;
import java.net.*;
public class Client {
    public static void main(String[] args) throws IOException {
        Socket s = new Socket("localhost", 5000);          // connect to server
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        out.println("Hi Server");
        System.out.println("Server says: " + in.readLine());
        s.close();
    }
}
