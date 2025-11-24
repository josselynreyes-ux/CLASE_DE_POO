import java.util.ArrayList;

public class Olimpiada {
    private String nombre;
    private int anio;

    ArrayList<Evento> listaEventos= new ArrayList<>();


    public Olimpiada(String nombre,int anio) throws DatoInvalidoException {
        if (nombre==null||nombre.isBlank()){
            throw new DatoInvalidoException("El nombre de la Olimpiada no puede estar vacio.");
        }
        if (anio<=0){
            throw new DatoInvalidoException("El año no puede ser negativo.");
        }
        this.nombre = nombre;
        this.anio=anio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getAnio() {
        return anio;
    }

    public void agregarEvento(Evento evento){
        listaEventos.add(evento);
        System.out.println("Evento agregado correctamente.");
    }

}
