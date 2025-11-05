import java.math.BigDecimal;

public class Cliente extends Persona {
    private float montoCompra;

    public Cliente(String id, String nombre, float montoCompra)throws NameException {
        super(id, nombre);
        if(nombre.equalsIgnoreCase("Brayan")||nombre.equalsIgnoreCase("Bryan")){
            System.out.println("a los brayans no les vendemos vayase o llamo a los tombos");
        }
        this.montoCompra = montoCompra;
    }

    public float getMontoCompra() {
        return montoCompra;
    }

    public void setMontoCompra(float montoCompra) {
        this.montoCompra = montoCompra;
    }


}
