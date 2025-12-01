import java.util.Scanner;

public class variavel {
    static void main() {
        int idade = 1;
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um valor: ");
        idade = input.nextInt();

        maiorIdade(idade);
        imparPar(idade);
    }
    public static void maiorIdade(int idade) {
        if (idade < 18) {
            System.out.println("Vai estudar, vagabundo");
        } else {
            System.out.println("Ta liberado.");
        }
    }
    public static void imparPar(int idade){
            if (idade / 2 % 2 == 0){
                System.out.println("é par.");
            }else {
                System.out.println("é impar.");
            }
        }

}
