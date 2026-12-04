import java.net.*;
public class NetDemo {
    public static void main(String[] args) throws Exception {
        InetAddress local = InetAddress.getLocalHost();            // factory method
        InetAddress lo    = InetAddress.getByName("localhost");    // factory method
        System.out.println("Local host : " + local.getHostName());
        System.out.println("localhost  : " + lo.getHostAddress());

        URL u = new URL("https://www.rtmnu.ac.in:443/exam/result.html");
        System.out.println("Protocol : " + u.getProtocol());
        System.out.println("Host     : " + u.getHost());
        System.out.println("Port     : " + u.getPort());
        System.out.println("File     : " + u.getFile());
        // URLConnection con = u.openConnection();  // then con.getInputStream() to read page
    }
}
