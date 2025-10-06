import java.util.Scanner;
public class Jugador {

    String nombre;
    String posicion;
    int edad;
    int numero;

    public Jugador(String nombre, String posicion, int edad, int numero) {
        this.nombre=nombre;
        this.posicion=posicion;
        this.edad=edad;
        this.numero=numero;
    }

    void mostrar() {

        System.out.println("--------------------------------------------");
        System.out.println("Informacion de los jugadores");
        System.out.println("Nombre: "+nombre);
        System.out.println("Posicion: "+posicion);
        System.out.println("Edad: "+edad);
        System.out.println("Numero: "+numero);
        System.out.println("--------------------------------------------");

    }

    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);

        System.out.println("Ingrese el nombre del jugador: ");
        String nombre= sc.nextLine();
        System.out.println("Ingrese la edad del jugador: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.println("Ingrese el posicion del jugador: ");
        String posicion = sc.nextLine();
        System.out.println("Ingrese el numero del jugador: ");
        int numero = sc.nextInt();

        Jugador objeto1=new Jugador("Juan","Defensa",40,24);
        objeto1.mostrar();
        Jugador objeto2=new Jugador(nombre,posicion,edad,numero);
        objeto2.mostrar();


    }
}
