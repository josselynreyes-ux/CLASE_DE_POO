public class EmpleadoMedio extends Empleados{
    private int horastrabajadas;
    private double pagoPorHora;

    public EmpleadoMedio(String codigo,String nombre,String apellido, String cargo, double sueldo, int horastrabajadas, double pagoPorHora)throws DatoInvalidoException{
        super (codigo,nombre,apellido,cargo,sueldo);
        if (horastrabajadas <=0){
            throw new DatoInvalidoException("Las horas no pueden ser negativas.");
        }
        if (pagoPorHora <= 0){
            throw new DatoInvalidoException("El pago no puede ser negativo.");
        }
    }

    public int getHorastrabajadas() {
        return horastrabajadas;
    }

    public double getPagoPorHora() {
        return pagoPorHora;
    }

    @Override
    public void calcularSueldo(){
        double sueldo = getHorastrabajadas() * getPagoPorHora();
   }

    public void mostrar(){
        System.out.println("Codigo: "+ getCodigo()+",Nombre: "+ getNombre() + getApellido() +",Cargo: " + getCargo()+",Sueldo: $" + getSueldo());
    }
}

