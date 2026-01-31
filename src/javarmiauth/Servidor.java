package javarmiauth;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
public class Servidor {
    public static void main (String[] args){
        try {
            ServicioAuthImpl servicio = new ServicioAuthImpl();
            Registry registro = LocateRegistry.createRegistry(1099);
            registro .rebind("ServicioAuth", servicio);
            System.out.println("Servicio RMI con autenticacion listo...");
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
