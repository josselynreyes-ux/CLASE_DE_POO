import java.util.ArrayList;
import java.util.Scanner;
public class EmpleadosMain {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Empleados> listaEmpledos = new ArrayList<>();

    public static void main(String [] args ){

        int opcion = 0;
        do {
            System.out.println("----- SISTEMA EMPLEADOS -----");
            System.out.println("1. Registrar empleado tiempo completo");
            System.out.println("2. Registrar empleado medio tiempo");
            System.out.println("3. Mostrar empleados registrados");
            System.out.println("4. Mostrar Estadísticas.");
            System.out.println("5. Salir");
            System.out.println("Ingrese opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion){
                case 1:
                    System.out.println("----- REGISTRAR EMPLEADO TIEMPO COMPLETO -----");
                    registraEmpleadoCompleto();
                    break;
                case 2:
                    System.out.println("----- REGISTRAR EMPLEADO MEDIO TIEMPO -----");
                    registraEmpleadoMedio();
                    break;
                case 3:
                    System.out.println("----- lISTA DE EMPLEADOS REGISRADOS -----");
                    mostrarEmpleados();
                    break;
                case 4:
                    System.out.println("----- ESTADISTICAS -----");

                case 5:
                    System.out.println("SALIENDO DEL SISTEMA ... :3 ");
                    break;
                default:
                    System.out.println("OPCION INVALIDA.");
                    break;
            }
        }while (opcion != 5);

    }

    public static void registraEmpleadoCompleto(){
        try {
            System.out.println("Codigo: ");
            String codigo = sc.nextLine();
            System.out.println("Nombre: ");
            String nombre = sc.nextLine();
            System.out.println("Apellido: ");
            String apellido = sc.nextLine();
            System.out.println("Cargo: ");
            String cargo = sc.nextLine();
            System.out.println("Sueldo: ");
            double sueldo = sc.nextDouble();
            System.out.println("Bono: ");
            double bono = sc.nextDouble();
            double sueldoTotal = sueldo + bono;
            listaEmpledos.add(new EmpleadoCompleto(codigo, nombre, apellido, cargo, sueldoTotal, bono));
            System.out.println("Empleado tiempo completo agregado correctamente.");

        }catch (DatoInvalidoException e){
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    public static void registraEmpleadoMedio(){
        try {
            System.out.println("Codigo: ");
            String codigo = sc.nextLine();
            System.out.println("Nombre: ");
            String nombre = sc.nextLine();
            System.out.println("Apellido: ");
            String apellido = sc.nextLine();
            System.out.println("Cargo: ");
            String cargo = sc.nextLine();
            System.out.println("horas trabajadas: ");
            int horas = sc.nextInt();
            sc.nextLine();
            System.out.println("Pago por hora: ");
            double pago = sc.nextDouble();
            sc.nextLine();
            double sueldo = horas * pago;
            listaEmpledos.add(new EmpleadoMedio(codigo, nombre, apellido, cargo, sueldo, horas,pago));
            System.out.println("Empleado tiempo medio agregado correctamente.");

        }catch (DatoInvalidoException e){
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    public static void mostrarEmpleados(){
        if (listaEmpledos.isEmpty()){
            System.out.println("No hay empleados registrados aun.");
        }
        for (Empleados e : listaEmpledos){
            e.mostrar();
            System.out.println("------------------------");
        }
    }

//   public static void mostrarEstadistica(){
//
//       if (listaEmpledos.isEmpty()){
//           System.out.println("No hay empleados registrados aun.");
//       }
//
//       for (Empleados p : listaEmpledos){
//
//       }
//    }

}
