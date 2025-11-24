import java.util.ArrayList;
import java.util.Scanner;
public class ParticipanteMain {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Participante> listaparticipantes = new ArrayList<>();
    static ArrayList<Evento> listaEventos = new ArrayList<>();


    public static void main(String[] args) {
        int opcion = 0;
        do {
            System.out.println("----- Sistema Olimpiadas -----");
            System.out.println("1. Agregar atleta.");
            System.out.println("2. Agregar equipo.");
            System.out.println("3. Agregar evento.");
            System.out.println("4. Mostrar evento.");
            System.out.println("5. Mostra participantes.");
            System.out.println("6. Buscar participante.");
            System.out.println("7. Buscar evento.");
            System.out.println("8. Eliminar participante.");
            System.out.println("9. Eliminar evento.");
            System.out.println("10. Actualizar participante.");
            System.out.println("11. Actualizar Evento.");
            System.out.println("12. Salir del sistema.");
            System.out.println("Ingrese una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion){
                case 1:
                    System.out.println("----- AGREGAR ATLETA -----");
                    registrarAtleta();
                    break;
                case 2:
                    System.out.println("----- AGREGAR EQUIPO -----");
                    registrarEquipo();
                    break;
                case 3:
                    System.out.println("----- AGREGAR EVENTO -----");
                    registrarEvento();
                    break;
                case 4:
                    mostrarEventos();
                    break;
                case 5:
                    mostrarParticipantes();
                    break;
                case 6:
                    System.out.println("----- BUSCAR PARTICIPANTE -----");
                    buscarParticipante();
                    break;
                case 7:
                    System.out.println("----- BUSCAR EVENTO -----");
                    buscarEvento();
                    break;
                case 8:
                    System.out.println("----- ELIMINAR PARTICIPANTE -----");
                    eliminarParticipante();
                    break;
                case 9:
                    System.out.println("----- ELIMINAR EVENTO -----");
                    eliminarEvento();
                    break;
                case 10:
                    System.out.println("----- ACTUALIZAR PARTICIPANTE -----");

                case 11:
                    System.out.println("----- ACTUALIZAR EVENTO -----");

                case 12:
                    System.out.println("SALIENDO ... ");
                default:
                    System.out.println("opcion invalida.");

            }
        } while (opcion !=12);

    }

    public static void registrarAtleta(){
        try {
            System.out.println("Nombre-Atleta: ");
            String nombre = sc.nextLine();
            System.out.println("Pais: ");
            String pais = sc.nextLine();
            System.out.println("Deporte: ");
            String deporte = sc.nextLine();
            listaparticipantes.add(new Atleta(nombre, pais, deporte));

        }catch(DatoInvalidoException e){
            System.out.println("ERROR: " +e.getMessage());
        }
    }

    public static void registrarEquipo(){
        try {
            System.out.println("Nombre-Equipo: ");
            String nombre = sc.nextLine();
            System.out.println("Pais: ");
            String pais = sc.nextLine();
            System.out.println("Integrantes: ");
            int integrantes = sc.nextInt();
            listaparticipantes.add(new Equipo(nombre, pais, integrantes));

        }catch(DatoInvalidoException e){
            System.out.println("ERROR: " +e.getMessage());
        }
    }

    public static void registrarEvento(){
        try {
            System.out.println("Nombre-Evento: ");
            String nombre = sc.nextLine();
            listaEventos.add(new Evento(nombre));

        }catch(DatoInvalidoException e){
            System.out.println("ERROR: " +e.getMessage());
        }
    }

    public static void mostrarEventos(){
        System.out.println("----- Lista de Eventos -----");
        if (listaEventos.isEmpty()){
            System.out.println("No hay eventos registrados.");
        }
        for (Evento e:listaEventos){
            e.mostrarEvento();
            System.out.println("----------------------------");
        }
    }

    public static void mostrarParticipantes(){
        System.out.println("---- Lista de participantes ----");
        if (listaparticipantes.isEmpty()){
            System.out.println("No hay particpantes registrados.");
        }
        for (Participante p : listaparticipantes){
            p.mostrarInformacion();
            System.out.println("-------------------------");
        }
    }

    public static void buscarParticipante(){
        if (listaparticipantes.isEmpty()){
            System.out.println("No hay participantes registrados");
        }
        System.out.println("Ingrese el nombre del participante: ");
        String nombreparticipante = sc.nextLine();
        boolean encontrado = false;
        for (Participante p :listaparticipantes){
            if (p.getNombre().equalsIgnoreCase(nombreparticipante)){
                p.mostrarInformacion();
                encontrado=true;
            }
        }
        if(!encontrado){
            System.out.println("No hay participantes semejantes.");
        }
    }

    public static void buscarEvento(){
        if (listaEventos.isEmpty()){
            System.out.println("No hay eventos registrados.");
        }
        boolean encontrado = false;
        System.out.println("Ingrese el nombre del evento: ");
        String nombreEvento = sc.nextLine();
        for (Evento e : listaEventos){
            if (e.getNombre().equalsIgnoreCase(nombreEvento)){
                e.mostrarEvento();
                encontrado=true;
            }
        }
        if (!encontrado){
            System.out.println("No hay eventos semejantes.");
        }
    }

    public static void eliminarParticipante(){
        if (listaparticipantes.isEmpty()){
            System.out.println("No hay participantes registrados.");
        }
        boolean encontrado = false;
        System.out.println("Ingrese el nombre del participante a eliminar: ");
        String nombre = sc.nextLine();
        for (int i = listaparticipantes.size() -1; i>=0; i--){
            Participante participante =listaparticipantes.get(i);

            if (participante.getNombre().equalsIgnoreCase(nombre)){
                listaparticipantes.remove(i);
                encontrado = true;
                System.out.println("Participante eliminado correctamente");
            }
        }
        if (!encontrado){
            System.out.println("No hay participante semejante.");
        }
    }

    public static void eliminarEvento(){
        if (listaEventos.isEmpty()){
            System.out.println("No hay eventos registrados.");
        }
        Evento eventoEliminar = null;
        System.out.println("Ingrese el nombre del evento a eliminar: ");
        String nombreEvento = sc.nextLine();
        for(Evento evento : listaEventos){
            if (evento.getNombre().equalsIgnoreCase(nombreEvento)){
                eventoEliminar = evento;
            }
        }

        if (eventoEliminar != null){
            listaEventos.remove(eventoEliminar);
        }else{
            System.out.println("No hay evento semejante.");
        }
    }

//    public static void modificarParticipante(){
//        if (listaparticipantes.isEmpty()){
//            System.out.println("No hay participantes registrados.");
//        }
//        System.out.println("Ingrese el nombre del participante a Actualizar: ");
//        String nombre = sc.nextLine();
//        boolean encontrado = false;
//
//        for (Participante p : listaparticipantes){
//            if (p.getNombre().equalsIgnoreCase(nombre)){
//                encontrado= true;
//                System.out.println("Ingrese el nuevo nombre:");
//                String nombreNuevo = sc.nextLine();
//                try {
//                    p.setNombre(nombreNuevo);
//
//                }
//            }
//        }
//    }

}