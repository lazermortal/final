public class Administrador extends Persona {

    public Administrador(String id, String nombre)throws NameException{
        super(id, nombre);
    if(nombre.equalsIgnoreCase("daniela")||nombre.equalsIgnoreCase("Valeria")||nombre.equalsIgnoreCase("Valentina")||nombre.equalsIgnoreCase("Isaac")) {
        System.out.println("este nombre no esta disponible");

    }



    }
}
