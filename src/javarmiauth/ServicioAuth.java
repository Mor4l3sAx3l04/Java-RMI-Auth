package javarmiauth;
import java.rmi.Remote;
import java.rmi.RemoteException;
public interface ServicioAuth extends Remote{
    boolean autenticar(String usuario, String passwords) throws RemoteException;
    String saludar(String nombre) throws RemoteException;
    
}
