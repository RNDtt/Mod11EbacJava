import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Mod11JavaEbacTestes {
    public static void main (String[]args){
        //scanner
        Mod11JavaEbacTestes atividadeEbac = new Mod11JavaEbacTestes();
            System.out.println("digite valor");
            Scanner scan = new Scanner(System.in);
            int valor1 = scan.nextInt();
            atividadeEbac.teste();
            List<Integer> listaNumerica = new ArrayList<Integer>();
        listaNumerica.add(1);
        listaNumerica.add(2);
        listaNumerica.add(valor1);
        Collections.sort(listaNumerica);
    System.out.println(listaNumerica);

    }
    public void teste(){
        int valor = 10;        
        System.out.println(valor);
    }
}
 