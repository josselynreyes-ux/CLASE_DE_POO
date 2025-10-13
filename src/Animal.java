
public class Animal {
    public String nombre;
    public String direccion;
    private String dueno;
    private int edad;

    public Animal(String nombre, String direccion,String dueno,int edad){
        this.nombre=nombre;
        this.direccion=direccion;
        this.dueno=dueno;
        this.edad=edad;

    }

    public Animal(){
        nombre="Stolas";
        direccion="La luz";
        dueno="Josselyn";
        edad=5;
    }

    public String getDueno() {
        return dueno;
    }

    public void setDueno(String nuevoDueno) {
        this.dueno = nuevoDueno;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int nuevaEdad) {
        if (nuevaEdad >= 0) {
            this.edad = nuevaEdad;
        } else {
            System.out.println("La edad no puede ser negativa.");
        }
    }

    void mostrarInformacion(){

        System.out.println("--------------------------------------------");
        System.out.println("Informacion del perrito");
        System.out.println("Nombre: "+nombre);
        System.out.println("Direccion: "+direccion);
        System.out.println("Dueño: "+dueno);
        System.out.println("Edad: "+edad);
        System.out.println("--------------------------------------------");

    }

    void ladrar(){

        System.out.println("--------------------------------------------");
        System.out.println("Los perros dicen Gua!");
        System.out.println(nombre+": ¡¡Gua,Gua!!");
        System.out.println("oh no "+nombre+ " esta ladrando.");
        System.out.println("--------------------------------------------");

    }
}



