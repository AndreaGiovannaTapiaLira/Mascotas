public class Mascota{        
    String nombre = "Generico";
    int edad = 0;
    String raza = "Generico";
    String color = "Generico";
    static String tipo = "Animal";

    // metodo
    public void mostrarInfo(){
        System.out.println("Su Nombre es: " + this.nombre);
        System.out.println("La Edad es: " + this.edad);
        System.out.println("La Raza es: " + this.raza);
        System.out.println("Su Color es: " + this.color);
        System.out.println("El Tipo es: " + this.tipo);
    }
}