package modelo;
import java.time.LocalDate;
public class Prestamo {
    
    private int id;
    private Usuario usuario;
    private Libro libro;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private LocalDate fechaLimite;
    private String estado;

    public Prestamo() {
    }

    public Prestamo(Libro libro, Usuario usuario) {
        this.id = id;
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
        this.fechaLimite = fechaLimite;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public LocalDate getFechaLimite() {
        return fechaLimite;
    }

    public void setFechaLimite(LocalDate fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    //Método para registrar la fecha del préstamo
    
    public void registrarPréstamo(){
    this.fechaPrestamo=LocalDate.now();
    this.fechaLimite=fechaPrestamo.plusDays(7);
    this.estado="Activo";
    this.libro.prestarEjemplar();
    }
    
    //Método para registrar la fecha de devolución
    
    public void registrarDevolucion(){
    this.fechaDevolucion=LocalDate.now();
    this.estado="Devuelto";
    this.libro.devolverEjemplar();
    }
    
    //Método para verificar si el préstamo está vencido
    
    public boolean estaVencido(){
    return LocalDate.now().isAfter(fechaLimite) && !"Devuelto".equalsIgnoreCase(estado);
    }
    
    
    //Método para verificar si el préstamo está devuelto
    public boolean estaDevuelto(){
    return LocalDate.now().isAfter(fechaLimite) && !"Devuelto".equalsIgnoreCase(estado);
    }
    
     @Override
    public String toString() {
        return "Prestamo{" +
                "id=" + id +
                ", usuario=" + usuario.getNombreUsuario() +
                ", libro=" + libro.getTitulo() +
                ", fechaPrestamo=" + fechaPrestamo +
                ", fechaLimite=" + fechaLimite +
                ", fechaDevolucion=" + (fechaDevolucion != null ? fechaDevolucion : "Pendiente") +
                ", estado='" + estado + '\'' +
                '}';
    }

}
