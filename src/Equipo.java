public class Equipo extends Participante {
    private int integrantes;

    public Equipo(String nombre, String pais, int integrantes) throws DatoInvalidoException {
        super(nombre, pais);

        if (integrantes <=0 || integrantes>20){
            throw new DatoInvalidoException("Numero de integrantes invalido.");
        }
        this.integrantes = integrantes;
    }

    public int getIntegrantes() {
        return integrantes;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Equipo: "+ getNombre());
        System.out.println("Pais: "+getPais());
        System.out.println("Integrantes: "+ getIntegrantes());
    }

}

