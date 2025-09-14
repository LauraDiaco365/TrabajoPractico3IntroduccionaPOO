public class mascota {
    private String nombre;
    private String especie;
    private int edad;
public mascota (String nombre, String especie, int edad){
        this.nombre= nombre;
        this.especie=especie;
        this.edad=edad;
}
//Metodo para mostrar informacion
public void mostrarInfo(){
    System.out.println("Nombre: "+ nombre);
    System.out.println("Especie: "+ especie);
    System.out.println("Edad: "+ edad);
}
//Metodo para aumentar edad
public void cumplirAnios(int anios){
    edad += anios;
    System.out.println("Pasaron "+ anios + " años, y ahora tu mascota ahora tiene: " + edad + "años");
}
public static void main (String[]arg){
    mascota mascota1= new mascota ("Simba", "Gato", 2);
    
    mascota1.mostrarInfo();
    
    mascota1.cumplirAnios(3);
    }}
