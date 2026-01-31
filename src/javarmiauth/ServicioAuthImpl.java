package javarmiauth;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.Map;
public class ServicioAuthImpl extends UnicastRemoteObject implements ServicioAuth{
    private Map<String, String> usuarios;
    
    protected ServicioAuthImpl() throws RemoteException{
        super();
        usuarios = new HashMap<>();
        usuarios.put("admin", "1234");
        usuarios.put("Luis", "securepass");
    }
    
    @Override
    public boolean autenticar(String usuario, String password) throws RemoteException{
        return usuarios.containsKey(usuario) && usuarios.get(usuario).endsWith(password);
    }
    
    @Override
    public String saludar(String nombre) throws RemoteException{
        return "¡Hola, " + nombre + "! Autenticacion exitosa.";
    }
}
