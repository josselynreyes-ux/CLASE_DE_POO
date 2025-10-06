/*EJERCICIO 01 SIN SCANNER*/
public class Persona {
    /*atributos*/
    int cedula;
    String nombre;
    int edad;
    String correo;

    /*CONSTRUCTOR*/
    /*lo que va dentro de los parentesis son los parametros*/
    public Persona(int cedula,String nombre,int edad,String correo){

        /* si no ponemos this. Java no sabra cual es el atributo y
        cual es el parametro y presentara un error en caso de que ambos lleven el mismo nombre,
        es decir this. señala al atributo*/
        this.cedula=cedula;
        this.nombre=nombre;
        this.edad=edad;
        this.correo=correo;
    }

    void mostrar(){

        System.out.println("--------------------------------------------");
        System.out.println("Bienvenido/a "+nombre);
        System.out.println("Tu cedula es  "+cedula);
        System.out.println("tienes  "+edad+" anos");
        System.out.println("y tu correo es "+correo);
        System.out.println("--------------------------------------------");

    }

    public static void main(String[] args) {

        /*el segundo Persona no es de la clase es del metodo constructor*/
        Persona objeto1= new Persona(1727053611, "Josselyn", 20, "josselynuni@gmail.com");
        objeto1.mostrar();
        Persona objeto2= new Persona(1727053629,"Ronnald",20,"ronnald@gmail.com");
        objeto2.mostrar();
    }

}
