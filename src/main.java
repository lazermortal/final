import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Cliente> clientes= new ArrayList<>();
        ArrayList<Administrador> administradores= new ArrayList<>();
        float montomayor =0;
        float promedio=0;
        Cliente clienteMontoMayor = null;

        System.out.println("bienvenido al menu.");
       int num=1;
        while(num!=0) {
            System.out.println("escoja: 1 para crear un cliente, 2 para crear un administrador, 3 para buscar el cliente con el monto de compra mas grande, 4 para buscar el promedio del monto entre clientes y 0 para salir del menu ");
            num =Integer.parseInt(sc.nextLine());
            switch (num) {
                case 1:
                    try {
                        System.out.println("ingrese el nombre del Cliente");
                        String nombre1 = sc.nextLine();
                        System.out.println("ingrese el id del Cliente");
                        String id1 = sc.nextLine();
                        Cliente c = new Cliente(id1, nombre1, 0);
                        clientes.add(c);
                    }
                    catch (NameException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        System.out.println("ingrese el nombre del administrador");
                        String nombre = sc.nextLine();
                        System.out.println("ingrese el id del administrador");
                        String id = sc.nextLine();
                        Administrador a = new Administrador(id, nombre);
                        administradores.add(a);
                    } catch (NameException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    for (int i = 0; i < clientes.size(); i++) {
                        if (clientes.get(i).getMontoCompra() > (montomayor)) {
                            montomayor = clientes.get(i).getMontoCompra();
                            clienteMontoMayor = clientes.get(i);
                        }
                    }
                    System.out.println("el monto mayor es " + montomayor + " comprado por el cliente " + clienteMontoMayor.getNombre());
                    break;
                case 4:
                    for (int i = 0; i < clientes.size(); i++) {
                        promedio += clientes.get(i).getMontoCompra();
                    }
                    promedio = promedio / clientes.size();
                    System.out.println("el promedio del monto comprado por el cliente es " + promedio);
            }
        }
    }
}
