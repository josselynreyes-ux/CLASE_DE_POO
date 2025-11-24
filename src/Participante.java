
public abstract class Participante {
    private String nombre;
    private String pais;

    public Participante(String nombre,String pais) throws DatoInvalidoException{
        if (nombre== null || nombre.trim().isEmpty()){
            throw new DatoInvalidoException("No se permiten nombres vacios.");
        }
        if (pais==null || pais.isBlank()){
            throw new DatoInvalidoException("El campo Pais no puede estar vacio.");
        }
        this.nombre=nombre;
        this.pais=pais;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPais() {
        return pais;
    }

    public abstract void mostrarInformacion();
}


