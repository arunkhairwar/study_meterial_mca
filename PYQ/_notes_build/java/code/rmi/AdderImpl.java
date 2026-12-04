import java.rmi.*;
import java.rmi.server.*;
public class AdderImpl extends UnicastRemoteObject implements Adder {   // 2. implementation
    AdderImpl() throws RemoteException { super(); }
    public int add(int a, int b) { return a + b; }
}
