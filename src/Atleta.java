public class Atleta extends Participante {
    private String deporte;

    public Atleta(String nombre, String pais, String deporte) throws DatoInvalidoException{
        super(nombre, pais);
        if (deporte.trim().isEmpty()){
            throw new DatoInvalidoException("El campo deporte no puede estar vacio.");
        }
        this.deporte=deporte;
    }

    public String getDeporte() {
        return deporte;
    }

    @Override
    public void mostrarInformacion(){
        System.out.println("Atleta: "+ getNombre());
        System.out.println("Pais: "+getPais());
        System.out.println("Deporte: " + getDeporte());
    }
}
