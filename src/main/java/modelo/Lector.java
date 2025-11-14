package modelo;
public class Lector extends Usuario {

    public Lector(int id, String nombreUsuario, String contrasena, String rol, boolean activo) {
        super(id, nombreUsuario, contrasena, rol, activo);
    }
    
    //Métodos exclusivos del lector
    public void solicitarPrestamo(){
        System.out.println("¡Préstamo solicitado exitosamente!");
    }
    public void devolverLibro(){
        System.out.println("Haz devuelto un libro.");
    }
}
