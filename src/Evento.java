import java.util.ArrayList;
public class Evento {
    private String nombre;

    ArrayList<Participante> listaparticipantes = new ArrayList<>();

    public Evento(String nombre) throws DatoInvalidoException{
        if (nombre==null||nombre.isBlank()){
            throw new DatoInvalidoException("El nombre del evento no puede estar vacio.");
        }
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void registrarParticipantes(Participante participante){
        listaparticipantes.add(participante);
    }

    public void mostrarEvento(){
        System.out.println("Nombre: "+getNombre());
    }

}
