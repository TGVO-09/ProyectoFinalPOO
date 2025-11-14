package controlador;

import java.util.ArrayList;
import java.util.List;
import modelo.Libro;
import modelo.Prestamo;
import modelo.Usuario;

public class GestorPrestamos {

    private List<Prestamo>listaPrestamos;
    private GestorLibros gestorLibros;
    private GestorUsuarios gestorUsuarios;
    
    
  

    public GestorPrestamos(GestorLibros gestorLibros, GestorUsuarios getsorUsuarios) {
        this.listaPrestamos = new ArrayList<>();
        this.gestorLibros = gestorLibros;
        this.gestorUsuarios = getsorUsuarios;
    }
    
    //Registrar un préstamo(verificando disponibilidad)
        public void registrarPrestamo(int codigoLibro, String nombreUsuario) {
        Libro libro = gestorLibros.buscarPorCodigo(codigoLibro);
        Usuario usuario = gestorUsuarios.buscarUsuario(nombreUsuario);

        if (libro == null) {
            System.out.println("No se encontró el libro con código: " + codigoLibro);
            return;
        }
        if (usuario == null) {
            System.out.println("No se encontró el usuario: " + nombreUsuario);
            return;
        }
        
        //Si no hay ejemplares disponibles
        if (libro.getEjemplaresDisponibles()<=0) {
            System.out.println("No hay ejemplares disponibles para: '" + libro.getTitulo() + " actualmente.");
            return;
        }
        
        //Registrar Préstamo
        Prestamo prestamo = new Prestamo(libro,usuario);
        prestamo.registrarPréstamo();
        listaPrestamos.add(prestamo);
          //reducir ejemplares disponibles
       libro.setEjemplaresDisponibles(libro.getEjemplaresDisponibles()-1);
       if(libro.getEjemplaresDisponibles()==0){
       libro.setDisponible(false);
       }
 } 
      //Registrar devolucion    
     public void registrarDevolucion(int codigoLibro){
       for(Prestamo prestamo:listaPrestamos){
       if(prestamo.getLibro().getCodigo()==codigoLibro && !"Devuelto".equals(prestamo.getEstado())){
         prestamo.registrarDevolucion();
         
         //aumentar ejemplares disponibles
         Libro libro=prestamo.getLibro();
         libro.setEjemplaresDisponibles(libro.getEjemplaresDisponibles()+1);
         libro.setDisponible(true);
         
           System.out.println("Devolución registrada exitosamente para el libro: "+libro.getTitulo());
           return;
         }
       }
         System.out.println("No se encontró préstamo activo para el libro con codigo: "+codigoLibro);
    }
    
    //Consultar préstamos activos, devueltos o vencidos
      
     public void mostrarPrestamosActivos(){
         for(Prestamo prestamo:listaPrestamos){
         if("Activo".equalsIgnoreCase(prestamo.getEstado())){
             System.out.println(prestamo);
           }
         }
     }
     
     public void mostrarPrestamosVencidos(){
     for(Prestamo prestamo:listaPrestamos){
        if(prestamo.estaVencido()){
            System.out.println(prestamo);
        }
       }
     }
     
     public void mostrarPrestamosDevueltos(){
     for(Prestamo prestamo:listaPrestamos){
      if(prestamo.estaDevuelto()){
          System.out.println(prestamo);
       }
      }
     }
     
    //Mostrar prestamos 
     public void mostrarPrestamos(){
     if(listaPrestamos.isEmpty()){
         System.out.println("No hay préstamos registrados");
         return;
       }
       for(Prestamo prestamo:listaPrestamos){
           System.out.println(prestamo);
       }
     }
    //Mostrar reporte general
     public void mostrarReporteGeneral(){
     mostrarPrestamosActivos();
     mostrarPrestamosDevueltos();
     mostrarPrestamosVencidos();
     }
     
     
     
     
}

