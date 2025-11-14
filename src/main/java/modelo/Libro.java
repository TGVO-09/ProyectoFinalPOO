package modelo;
public class Libro {
    
    private int codigo;
    private String titulo;
    private String autor;
    private Categoria categoria;
    private int anioPublicacion;
    private int ejemplaresTotales;
    private int ejemplaresDisponibles;
    private boolean disponible;
    
    //Constructor vacío
    public Libro() {
    }
    
    //Constructor con parámetros

    public Libro(int codigo, String titulo, String autor, Categoria categoria, int anioPublicacion, int ejemplaresTotales, int ejemplaresDisponibles, boolean disponible) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.anioPublicacion = anioPublicacion;
        this.ejemplaresTotales = ejemplaresTotales;
        this.ejemplaresDisponibles = ejemplaresDisponibles;
        this.disponible=disponible;
    }
    
    public boolean isDisponible() {
        return disponible;
    }

    //Getters y setters
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public int getEjemplaresTotales() {
        return ejemplaresTotales;
    }

    public void setEjemplaresTotales(int ejemplaresTotales) {
        this.ejemplaresTotales = ejemplaresTotales;
    }

    public int getEjemplaresDisponibles() {
        return ejemplaresDisponibles;
    }

      public void setEjemplaresDisponibles(int cantidad){
      this.ejemplaresDisponibles=cantidad;
      }
      
      //Restar ejmplar cuando se presta
      public void prestarEjemplar(){
      if(ejemplaresDisponibles>0){
         ejemplaresDisponibles--;
        }
      }
    
      //Sumar ejemplar cuando se devuelve
      public void devolverEjemplar(){
      if(ejemplaresDisponibles<ejemplaresTotales){
        ejemplaresDisponibles++;
        }
      }
    


    
    
    @Override
    public String toString() {
        return "Libro{" +
                "codigo=" + codigo +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", anioPublicacion=" + anioPublicacion +
                ", categoria=" + (categoria != null ? categoria.getNombre() : "Sin categoría") +
                ", ejemplaresTotales=" + ejemplaresTotales +
                ", ejemplaresDisponibles=" + ejemplaresDisponibles +
                '}';
    }
}



   
