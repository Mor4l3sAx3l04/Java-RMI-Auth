package javarmiauth;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
public class Cliente {
    public static void main (String[] args){
        try{
            Registry registro = LocateRegistry.getRegistry("192.168.176.199", 1099);
            ServicioAuth servicio = (ServicioAuth) registro.lookup("ServicioAuth");
            
            String usuario = "Luis";
            String password = "securepass";
            
            if(servicio.autenticar(usuario, password)) {
                System.out.println(servicio.saludar(usuario));
                
            }else{
                System.out.println("Autenticacion fallida. Verificar credenciales");
            }
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}

/* Como funciona la autenticacion:
1.- El cliente llama a autenticar (usuario, password).
2.- El servidor valida contra un mapa de usuarios.
3.- Si es correcto, permite llamar a saludar().
4.- Si falla, muestra mensaje de error.
*/