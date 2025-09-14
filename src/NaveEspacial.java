public class NaveEspacial {
    private String nombre;
    private int combustible;
    
    public NaveEspacial(String nombre, int combustible){
        this.nombre= nombre;
        this.combustible= combustible;
    }
    public void despegar(){
        if (combustible >= 10) {
            combustible -= 10;
            System.out.println("La nave "+ nombre+ " despego");
        } else {
            System.out.println("No hay suficiente combustible para despegar");
        }
    }
    public void avanzar(int distancia){
        if (combustible >= distancia){
            combustible -= distancia;
            System.out.println("La nave "+ nombre + " avanzo " + distancia + " unidades. Combustible restante: "+ combustible);    
        } else {
            System.out.println("Combustible insuficiente para avanzar. La distancia: "+ distancia + " es mayor al combustible disponible: "+ combustible);
        }
    }
    public void recargarCombustible(int cantidad){
        if(combustible + cantidad <= 100){
            combustible += cantidad;
            System.out.println("Se recargaron "+ cantidad + " unidades de combustible");
        } else { 
            System.out.println(" No se puede superar el limite de 100 unidades de combustible");
        }
    }
    public void mostrarEstado(){
        System.out.println("Nombre: "+ nombre);
        System.out.println("Combustible: "+ combustible);
    }
    public static void main (String[] args){
        NaveEspacial nave1= new NaveEspacial ("Apolo 11", 50);
        
        nave1.mostrarEstado();
        nave1.despegar();
        nave1.avanzar(60);
        nave1.recargarCombustible(30);
        nave1.avanzar(60);
        nave1.mostrarEstado();
    }
}

