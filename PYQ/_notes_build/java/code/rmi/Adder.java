import java.rmi.*;
public interface Adder extends Remote {                     // 1. remote interface
    int add(int a, int b) throws RemoteException;
}
