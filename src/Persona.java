public class Persona {
    String cedula;
    String nombre;
    int edad;

    public Persona (String cedula, String nombre, int edad){
        this.cedula=cedula;
        this.nombre=nombre;
        this.edad=edad;
    }

    public void imprimir(){
        System.out.println("Datos Personales");
        System.out.println("La cedula es:");
        System.out.println(cedula);
        System.out.println("El nombre es:");
        System.out.println(nombre);
        System.out.println("La edad es:");
        System.out.println(edad);
    }

}

class Estudiante extends Persona{
    String codigo;
    public Estudiante (String cedula, String nombre, int edad, String codigo){
        super(cedula,nombre,edad);
        this.codigo=codigo;
    }

    public void imprimirEstudiante(){
        System.out.println("Datos del Estudiante");
        super.imprimir();
        System.out.println("El codigo del estudiante es: ");
        System.out.println(codigo);
    }


}

class Docente extends Persona{
    String materia;
    public Docente (String cedula, String nombre, int edad, String materia){
        super(cedula,nombre,edad);
        this.materia=materia;
    }

    public void imprimirDocente(){
        System.out.println("Datos del Docente");
        super.imprimir();
        System.out.println("La materia que inparte del ingeniero es: ");
        System.out.println(materia);
    }

}

//final class Persona {
//    String nombre;
//}
//
//// Esto causará error:
//class Estudiante extends Persona {
//    String codigo;
//}final class Persona {
//    String nombre;
//}
