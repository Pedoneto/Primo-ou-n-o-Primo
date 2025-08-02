import java.util.Scanner;

public class Medias {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int N = sc.nextInt();
        int NN =0;
        for (int i = 1; i <= N; i++) {
            if (N %i ==0){
                System.out.print("{"+ i +"}");
                NN++;
            }else{
                System.out.print("("+ i + ")");

            }

        }
        System.out.println();
        System.out.println("O numero " + "("+ N +")" + " É divisivel " +"{"+ NN +"}" +" vezes");

        if (NN == 2){
            System.out.print("E é por isso que ele é Primo");

        }else {
            System.out.print("E é por isso que ele não é Primo");
        }


    }

}