public abstract class Persona {
    private String id;
    private String nombre;

    public Persona(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    protected  String validarNombreBase(String nombre){
        if(this.nombre.equalsIgnoreCase(nombre)){
            System.out.println("el nombre "+nombre+" es el mismo de la persona");
            return nombre;
        }
        System.out.println("el nombre no coincide");
        return null;
    }
}
