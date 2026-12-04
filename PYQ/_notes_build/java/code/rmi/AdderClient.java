import java.rmi.registry.*;
public class AdderClient {                                  // 4. client: lookup + call
    public static void main(String[] args) throws Exception {
        Registry reg = LocateRegistry.getRegistry("localhost", 1099);
        Adder a = (Adder) reg.lookup("AdderService");       // gets the STUB
        System.out.println("Sum = " + a.add(10, 20));       // remote call
    }
}
