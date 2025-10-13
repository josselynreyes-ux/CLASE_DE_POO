import java.util.Scanner;
public class Inicio {
    public static void main(String [] args){
        Scanner datos= new Scanner(System.in);

        System.out.println("Ingrese el nombre del animal: ");
        String nombre= datos.nextLine();
        System.out.println("Ingrese la direccion del animal: ");
        String direccion= datos.nextLine();
        System.out.println("Ingrese el dueño del perro: ");
        String dueno= datos.nextLine();
        System.out.println("Ingrese la edad del perro: ");
        int edad= datos.nextInt();
        System.out.println("--------------------------------------------");
        Animal objeto= new Animal(nombre, direccion, dueno, edad);
        objeto.mostrarInformacion();

        Animal objeto1= new Animal();
        objeto1.mostrarInformacion();
        objeto1.ladrar();

    }
}
