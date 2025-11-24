public class EmpleadoCompleto extends Empleados{
    private double bono;

    public EmpleadoCompleto(String codigo,String nombre,String apellido, String cargo, double sueldo, double bono)throws DatoInvalidoException{
        super (codigo,nombre,apellido,cargo,sueldo);
        if (bono<=0){
            throw new DatoInvalidoException("el bono no puede ser negativo o igual a cero.");
        }
    }

    public double getBono() {
        return bono;
    }


    @Override
    public void  calcularSueldo(){
       double sueldo = getSueldo() + getBono();
    }

    public void mostrar(){
        System.out.println("Codigo: "+ getCodigo()+",Nombre: "+ getNombre() + getApellido()+",Cargo: " + getCargo()+",Sueldo: $" + getSueldo());
    }

}
