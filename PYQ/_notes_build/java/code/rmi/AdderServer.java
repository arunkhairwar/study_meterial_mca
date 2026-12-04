import java.rmi.registry.*;
public class AdderServer {                                  // 3. server: bind in registry
    public static void main(String[] args) throws Exception {
        Registry reg = LocateRegistry.createRegistry(1099);
        reg.rebind("AdderService", new AdderImpl());
        System.out.println("Server ready");
    }
}
