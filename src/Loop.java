import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        double mediaAvaliaçao = 0;
        double nota = 0;
        int totalDeNotas =0;



        while (nota != -1) {
            System.out.println("Diga sua avaliaçao para o filme ou -1 para finalizar");
            nota = leitura.nextDouble();
            
            if (nota != -1){
                mediaAvaliaçao += nota;
                totalDeNotas++;
            }
        }

        // for (int i = 0; i < 3; i++){
        //     System.out.println("Diga sua avaliaçao para o filme ");
        //     nota = leitura.nextDouble();
        //     mediaAvaliaçao += nota;
        // }

        System.out.println("Media de avaliaçoes: " +mediaAvaliaçao/totalDeNotas);
    }    
}
