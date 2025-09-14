public class Gallina {
    private String idGallina;
    private int edad;
    private int huevosPuestos;
    
    public Gallina(String idGallina, int edad, int huevosPuestos){
        this.idGallina= idGallina;
        this.edad= edad;
        this.huevosPuestos= huevosPuestos;
    }
    public void ponerHuevos(int huevo){
        huevosPuestos += huevo;
        System.out.println("La gallina "+ idGallina+ " puso " +huevosPuestos+ " huevos");
    }
    public void envejecer(int anio){
        edad+= anio;
        System.out.println("La gallina: "+ idGallina + " cumplio "+ edad + " años");
    }
    public void mostrarEstado(){
        System.out.println("Nombre: " + idGallina);
        System.out.println("Edad: " + edad);
        System.out.println("Huevos puestos: "+ huevosPuestos );
    }
    public static void main (String[] args){
        Gallina gallina1= new Gallina("Gallina turuleca", 2, 1);
        Gallina gallina2= new Gallina("Gallina bataraza", 4, 5);
        
        gallina1.mostrarEstado();
        gallina2.mostrarEstado();
        
        gallina1.envejecer(5);
        gallina2.envejecer (5);
        
        gallina1.ponerHuevos(10);
        gallina2.ponerHuevos(10);
        
        gallina1.mostrarEstado();
        gallina2.mostrarEstado();     
    }}
