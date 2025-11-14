package modelo;
public class Administrador extends Usuario{

    public Administrador(int id, String nombreUsuario, String contrasena, String rol, boolean activo) {
        super(id, nombreUsuario, contrasena, rol, activo);
    }

    //Métodos exclusivos del administrador
    public void registrarLibro(){
        System.out.println("Se ha registrado un nuevo libro.");
    }
    
    public void gestionarUsuarios(){
        System.out.println(" Se está gestionando usuarios.");
    }
}
