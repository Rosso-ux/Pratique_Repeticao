import java.util.Scanner;

public class Recebe_Dados {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o seu nome : ");
        String nome = sc.nextLine();

        System.out.println("Agora Digite um  número positivo: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Número inválido! Digite apenas números positivos.");
            return;
        }


        System.out.println("Decrescente do seu número :\n");
        for (int i = n; i >= 0; i--) {
            System.out.println("Número: " + i);
        }
        System.out.println();


        System.out.println("Crescente do seu número :\n");
         for (int i = 0; i <= n ; i++) {
            System.out.println("Número: " + i);
        }
        System.out.println();

         if (nome.length() > 6){

             System.out.println("Nome deverá ser repetido + " + n +" vezes.\n");
             for (int i = 0; i < n; i++){
                 System.out.println(nome);
             }

         }else {
             System.out.println("Nome será exibido apenas uma vez: \n");
             System.out.println(nome);
         }


    }
}