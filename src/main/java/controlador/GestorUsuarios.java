package controlador;

import java.util.ArrayList;
import java.util.List;
import modelo.Usuario;

public class GestorUsuarios {

    private List<Usuario>listaUsuarios;
    
    public GestorUsuarios(){
    listaUsuarios=new ArrayList<>();
    }
    
    //Registrar usuario
    public void registrarUsuario(Usuario usuario){
    listaUsuarios.add(usuario);
        System.out.println("Usuario registrado: "+usuario.getNombreUsuario());
    }
    
    //Buscar usuario por nombre
    public Usuario buscarUsuario(String nombreUsuario){
         for(Usuario u:listaUsuarios){
             if(u.getNombreUsuario().equalsIgnoreCase(nombreUsuario)){
             return u;
             }
        }
         return null;
    }
    
    //Eliminar usuario
    public boolean eliminarUsuario(String nombreUsuario){
    Usuario u=buscarUsuario(nombreUsuario);
      if(u != null){
      listaUsuarios.remove(u);
          System.out.println("Usuario eliminado: "+u.getNombreUsuario());
          return true;
       }
      return false;
    }
    
    //Validar credenciales
    public Usuario validarCredenciales(String nombreUsuario, String contrasena){
    for(Usuario u:listaUsuarios){
    if(u.getNombreUsuario().equals(nombreUsuario) &&
       u.getContrasena().equals(contrasena) &&
       u.isActivo()){
       return u;
        }
      }
    return null; //credenciales invalidas
    }
    
    //Listar usuarios
    public void listarUsuarios(){
    for(Usuario u: listaUsuarios){
        System.out.println("u");
      }
    }
    
    //Getter
    public List<Usuario> getListaUsuarios(){
    return listaUsuarios;
    }
}
