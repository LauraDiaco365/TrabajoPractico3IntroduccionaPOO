public class RegistroEstudiantes {
    private String nombre;
    private String apellido;
    private String curso;
    private double calificacion;
public RegistroEstudiantes(String nombre, String apellido, String curso, double calificacion){
    this.nombre= nombre;
    this.apellido=apellido;
    this.curso= curso;
    this.calificacion= calificacion;
    }
//Metodo para mostrar informacion
public void mostrarInfo(){
    System.out.println("Nombre: "+ nombre);
    System.out.println("Apellido: " + apellido);
    System.out.println("Curso: "+ curso);
    System.out.println("Calificacion: "+ calificacion);
    }
//Metodo para subir calificacion
public double subirCalificacion(double puntos){
    return calificacion + puntos;
    }
//Metodo para bajar calificacion
public double bajarCalificacion(double puntos){
    return calificacion - puntos;
    }
 public static void main (String[]arg){
        RegistroEstudiantes estudiante1= new RegistroEstudiantes("Laura", "Diaco", "Programacion II", 9.5);
        
        estudiante1.mostrarInfo();
        
        double nuevaCalificacion= estudiante1.subirCalificacion(0.5);
        System.out.println("Calificacion con mas nota: " + nuevaCalificacion);
        
        double nuevaCalificacion1= estudiante1.bajarCalificacion(0.5);
        System.out.println( "Calificacion con menos nota: " + nuevaCalificacion1);
 }}

  
