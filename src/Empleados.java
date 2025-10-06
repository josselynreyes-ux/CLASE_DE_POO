import java.util.Scanner;
public class Empleados {
    String nombre;
    String cargo;
    Double salario;
    String fecha;

    public Empleados(String nombre,String cargo,Double salario,String fecha){
        this.nombre=nombre;
        this.cargo=cargo;
        this.salario=salario;
        this.fecha=fecha;
    }

    void mostrar(){

        System.out.println("--------------------------------------------");
        System.out.println("Informacion del empleado");
        System.out.println("Nombre: "+nombre);
        System.out.println("Salario: "+salario);
        System.out.println("Cargo: "+cargo);
        System.out.println("Fecha de ingreso: "+fecha);
        System.out.println("--------------------------------------------");

    }

    public static void main(String[]args){

        Scanner sc= new Scanner(System.in);
        System.out.println("Ingrese el nombre del primer empleado: ");
        String nombre1 = sc.nextLine();
        System.out.println("Ingrese el cargo del primer empleado: ");
        String cargo1 = sc.nextLine();
        System.out.println("Ingrese el salario del primer empleado: ");
        Double salario1 = sc.nextDouble();
        sc.nextLine();
        System.out.println("Ingrese la fecha de ingreso del primer empleado: ");
        String fecha1 = sc.nextLine();
        System.out.println("--------------------------------------------");

        System.out.println("Ingrese el nombre del segundo empleado: ");
        String nombre2 = sc.nextLine();
        System.out.println("Ingrese el cargo del segundo empleado: ");
        String cargo2 = sc.nextLine();
        System.out.println("Ingrese el salario del segundo empleado: ");
        Double salario2 = sc.nextDouble();
        sc.nextLine();
        System.out.println("Ingrese la fecha de ingreso del segundo empleado: ");
        String fecha2 = sc.nextLine();
        System.out.println("--------------------------------------------");

        System.out.println("Ingrese el nombre del tercer empleado: ");
        String nombre3 = sc.nextLine();
        System.out.println("Ingrese el cargo del tercer empleado: ");
        String cargo3 = sc.nextLine();
        System.out.println("Ingrese el salario del tercer empleado: ");
        Double salario3 = sc.nextDouble();
        sc.nextLine();
        System.out.println("Ingrese la fecha de ingreso del tercer empleado: ");
        String fecha3 = sc.nextLine();

        Empleados objeto1= new Empleados(nombre1,cargo1,salario1,fecha1);
        objeto1.mostrar();

        Empleados objeto2=new Empleados(nombre2, cargo2, salario2,fecha2);
        objeto2.mostrar();

        Empleados objeto3=new Empleados(nombre3, cargo3, salario3,fecha3);
        objeto3.mostrar();

    }
}
