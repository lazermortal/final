import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String lineaOriginal = sc.nextLine().trim();

String[] partesPorEespacios = lineaOriginal.split(" ");
        BigInteger numero = new BigInteger(partesPorEespacios[0]);
        String masOpor=partesPorEespacios[1];
        BigInteger numero2 = new BigInteger(partesPorEespacios[2]);
BigInteger numeroMax = BigInteger.valueOf(Integer.MAX_VALUE);

        System.out.println("tu operacion es "+lineaOriginal);
    if(numero.compareTo(numero2) > 0||numero2.compareTo(numeroMax)>0){
        System.out.println("este numero esta muy grande no joa");
    }
    BigInteger resultao = BigInteger.valueOf(0);
    if(masOpor.equals("+")){
        resultao= numero.add(numero2);
    }
    if(masOpor.equals("*")){
        resultao= numero.multiply(numero2);
    }
    if(resultao.compareTo(numeroMax)>0){
        System.out.println("este resultao esta muy grande no joa");
    }

//este codigo funciona muy bien "miami me lo confirmo"
// no mentiras pero sebas te pasaste me toco empezar a buscar un monton de metodos poniendo linea original . pa ver que halgo funcionara -.-

    }
}