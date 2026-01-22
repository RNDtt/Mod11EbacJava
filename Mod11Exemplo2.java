import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Mod11Exemplo2 {

    public static void main (String[]args){
        listaExemplo2();
    }
    private static void listaExemplo2(){
        // Scanner sLista = new Scanner(System.in);
        //     System.out.println("Por gentileza digite o que o sistem lhe pedir.");
        // //pedidos do sistema
        //     System.out.println("Por gentileza me informe seu nome");
        // String nomeScan = sLista.next();

        //     System.out.println("Agora por gentileza me informe qual o seu curso:");
        // String cursoScan = sLista.next();

        //     System.out.println("Qual a sua nota:");
        // double notaScan = sLista.nextDouble();
        // lista and array e instacia informaoces
        List<Informacoes> listaInfo = new ArrayList<Informacoes>();
        List<Informacoes> listaAprovados = new ArrayList<Informacoes>();
        List<Informacoes> listaReprovados = new ArrayList<Informacoes>();
        
            Informacoes a = new Informacoes("ePESSOA", "ED FISICA", 3);
            Informacoes b = new Informacoes("bPESSOA", "MATEMATICA", 7);
            Informacoes c = new Informacoes ("cPESSOA", "CIENCIAS NAT", 0);
            Informacoes d = new Informacoes("dPESSOA", "PSICOLOGIA", 5);

                listaInfo.add(a);
                listaInfo.add(b);
                listaInfo.add(c);
                listaInfo.add(d);

            // Separar por nota
            for(Informacoes info : listaInfo) {
                if(info.getNota() >= 6) {
                    listaAprovados.add(info);
                } else {
                    listaReprovados.add(info);
                }
            }

            // System.out.println("Por gentileza confirme suas informações");
                
                System.out.println("\nTodas as informações:");
                Collections.sort(listaInfo);
                for(Informacoes info : listaInfo) {
                    System.out.println(info);
                }
            
                System.out.println("\nAprovados:");
                Collections.sort(listaAprovados);
                for(Informacoes info : listaAprovados) {
                    System.out.println(info);
                }

                System.out.println("\nReprovados:");
                Collections.sort(listaReprovados);
                for(Informacoes info : listaReprovados) {
                    System.out.println(info);
                }

    }
}
