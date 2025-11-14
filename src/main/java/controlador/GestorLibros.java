package controlador;

import java.util.ArrayList;
import java.util.List;
import modelo.Libro;

public class GestorLibros {

    private List<Libro>listaLibros;

    public GestorLibros() {
        listaLibros=new ArrayList();
    }
    
    //Registrar un libro
    public void registrarLibro(Libro libro){
    listaLibros.add(libro);
        System.out.println("Libro registrado: "+libro.getTitulo());
   }
    //Editar libro existente mediante su código
    public boolean editarLibro(int codigo,Libro nuevoLibro){
        for(int i=0;i<listaLibros.size();i++){
           if(listaLibros.get(i).getCodigo()==codigo){
           listaLibros.set(i, nuevoLibro);
               System.out.println("Libro actualizado correctamente");
               return true;
           }
        }
        System.out.println("No se encontró un libro con ese código");
        return false;
    }
    
    //Eliminar libro mediante su código
    public boolean eliminarLibro(int codigo){
        for(int i=0;i<listaLibros.size();i++)
            if(listaLibros.get(i).getCodigo()==codigo){
            listaLibros.remove(i);
                System.out.println("Libro eliminado correctamente");
                return true;
            }
        System.out.println("No se encontró un libro cone ese código");
        return false;
    }
    
        //Buscar libro por título,autor o código

    public List<Libro> buscarLibro(String dato){
        List<Libro> resultados= new ArrayList<>();
        
         for(Libro libro:listaLibros){
             //Si coincide en cualquier campo, lo agrega a la lista
             if(String.valueOf(libro.getCodigo()).equals(dato) ||
                libro.getTitulo().toLowerCase().contains(dato.toLowerCase()) ||
                libro.getAutor().toLowerCase().contains(dato.toLowerCase())){
                resultados.add(libro);//agrega a la lista el libro que coincide
             }
         }
         return resultados;
                   
       }
    //Buscar libro por código
    public Libro buscarPorCodigo(int codigo){
        for(Libro libro:listaLibros){
           if(libro.getCodigo()==codigo){
           return libro;
           }
      }
        return null;
    }
    
    //Actualizar disponibilidad
    
    public void actualizarDisponibilidad(int codigoLibro, boolean disponible){
    Libro libro =buscarPorCodigo(codigoLibro);
    
       if(libro!=null){
           if(disponible){
       libro.devolverEjemplar(); //Marca como disponible
           }else{
           libro.prestarEjemplar(); //Marca como no siponible
           }
          System.out.println("Disponibilidada actualizada para: "+libro.getTitulo());
       }else{
           System.out.println("No se encontró el libro");
       }
      
   
    }
    
    //Mostrar todos los libros
    
    public void listarLibros(){
    for(Libro libro:listaLibros){
        System.out.println(libro + ", Ejemplares Disponibles: "+libro.getEjemplaresDisponibles());
      }
    }
    
    public List<Libro>getListaLibros(){
    return listaLibros;
    }
    
   }





