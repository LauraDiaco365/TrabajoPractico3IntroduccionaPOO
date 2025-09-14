public class Libro {
    private String titulo;
    private String autor;
    private int fechaPublicacion;
    
    public Libro(String titulo, String autor, int fechaPublicacion){
        this.titulo= titulo;
        this.autor= autor;
        this.fechaPublicacion= fechaPublicacion; 
    }
    public void setFechaPublicacion(int fecha){
        if (fecha== this.fechaPublicacion ){
            System.out.println("La fecha " + fecha + " es la correcta para este titulo");
        } else{ 
            System.out.println("La fecha " + fecha + " no corresponde a este titulo");}
        }
//Mostrar informacion
    public void mostrarInfo(){
        System.out.println("Titulo: "+ titulo);
        System.out.println("Autor: "+ autor);
        System.out.println("Fecha de publicacion: "+ fechaPublicacion); 
    }
    public static void main (String[] args){
        Libro libro1= new Libro ("El principito", "Antoine de Saint-Exupéry", 1943);
    
        libro1.mostrarInfo();
        
        libro1.setFechaPublicacion(1300);
        
        libro1.setFechaPublicacion(1943);
        }}


