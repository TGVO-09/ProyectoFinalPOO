package modelo;
public class Usuario {

    private int id;
    private String nombreUsuario;
    private String contrasena;
    private String rol;
    private boolean activo;

    //Constructor vacío
    public Usuario() {
    }
    
    //Constructor con todos los parámetros
    public Usuario(int id, String nombreUsuario, String contrasena, String rol, boolean activo) {
        this.id = id;
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
        this.rol = rol;
        this.activo = activo;
    }
    
    //Getters y setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    @Override
public String toString() {
    return "Usuario{" +
            "id=" + id +
            ", nombreUsuario='" + nombreUsuario + '\'' +
            ", rol='" + rol + '\'' +
            ", activo=" + activo +
            '}';
}
    
}
