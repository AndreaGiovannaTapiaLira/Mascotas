public class Main{
    public static void main(String [] args){

        System.out.println("---------------------------");

        Mascota mascota1 = new Mascota();

        mascota1.nombre = "Luna";
        mascota1.edad =6;
        mascota1.raza = "Bombay";
        mascota1.color = "Negro";
        mascota1.tipo = "Animal";

        mascota1.mostrarInfo();

        System.out.println("---------------------------");

        Mascota mascota2 = new Mascota();

        mascota2.nombre = "Artemis";
        mascota2.edad = 9;
        mascota2.raza = "Angora";
        mascota2.color = "Blanco";
        mascota2.tipo = "Animal";

        mascota2.mostrarInfo();

        System.out.println("---------------------------");

        Mascota mascota3 = new Mascota();

        mascota3.nombre = "Diana";
        mascota3.edad = 3;
        mascota3.raza = "Azul Ruso";
        mascota3.color = "Gris";
        mascota3.tipo = "Animal";

        mascota3.mostrarInfo();

        System.out.println("---------------------------");
    }
}