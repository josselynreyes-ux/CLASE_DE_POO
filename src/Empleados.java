public abstract class Empleados {
    private String codigo;
    private String nombre;
    private String apellido;
    private String cargo;
    private double sueldo;

    public Empleados(String codigo,String nombre,String apellido, String cargo, double sueldo) throws DatoInvalidoException {
        if (codigo == null || codigo.isBlank()){
            throw new DatoInvalidoException("El codigo no puede estar vacio.");
        }
        if (nombre == null || nombre.isBlank()){
            throw new DatoInvalidoException("El nombre no puede estar vacio.");
        }
        if (apellido == null || apellido.isBlank()){
            throw new DatoInvalidoException("El apellido no puede estar vacio.");
        }
        if (cargo == null || cargo.isBlank()){
            throw new DatoInvalidoException("El cargo no puede estar vacio.");
        }
        if (sueldo <=0){
            throw new DatoInvalidoException("El sueldo no puede ser negativo.");
        }
        this. codigo = codigo;
        this.nombre= nombre;
        this.apellido=apellido;
        this.cargo= cargo;
        this.sueldo=sueldo;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCargo() {
        return cargo;
    }

    public double getSueldo() {
        return sueldo;
    }

    public abstract void mostrar();
    public abstract void calcularSueldo();
}


