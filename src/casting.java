import java.util.ArrayList;

public class casting {
    public static void main (String[] args) {
        byte b = 100;
        short s = 10000;
        //int i = 100000;
        long l = 100000L;
        float f = 10.5f;
        double d = 20.5;
        char c = 'A';
        String str = "";
        boolean bool = false;

        ArrayList<String> nomes = new ArrayList<>();
        nomes.add("Guilherme");
        nomes.add("Giovanna");
        nomes.add("Cezar");
        nomes.add("Ana");

        System.out.println(nomes.get(0));
        nomes.remove(0);

        System.out.println(nomes.get(0));

        for (int i = 0; i < nomes.size(); i++){
            System.out.println(nomes.get(i));
        }

        for (String nome : nomes){
            System.out.println(nome);
        }

        int contador = 0;
        while (contador < 10){
            System.out.println("contador: " + contador);
            contador++;
        }
        double resultado = 0.0;

        int resultadoInt = (int) resultado;

        String meuString = "10";

        int meuInt2 = Integer.parseInt(meuString);
        String meuString2 = String.valueOf(meuInt2);




    }
}
