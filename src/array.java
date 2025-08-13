import java.util.Scanner;

public class array {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[ ] x = new int[5];

        //armazenar 5 valores recebidos pelo teclado

        for (int i = 0; i < 5; i++) {
            System.out.println("Informe o valor:");
            x[i] = sc.nextInt();
        }


        //impressao dos valores
        for(int i = 0; i < 5; i++) {
            System.out.println(x[i]);
        }
    }
}
