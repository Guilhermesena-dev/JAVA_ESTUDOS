public class video1 {
    public static void main (String[] args){
        //numeros inteiros
        //byte == 8, bits == de -128 a 127
        //short == 16 bits == -32.768 a 32.767
        // int == 32 bits == trilhoes
        //numeros decimais == 1.2, 1.3, 1.4
        //representado com float = 32bits ou double= 64 bits

        //strings representam palavras e frases
        //char representa caracter unico
        // bolean representa tru or false

        byte b = 100;
        short s = 10000;
        int i = 100000;
        long l = 100000L;
        float f = 10.5f;
        double d = 20.5;
        char c = 'A';
        String str = "";
        boolean bool = false;

        int[] colecaDeInteiros = {1, 2, 3, 4, 5};
        int[] meusNumeros = new int[5];

        if (str.isBlank()) {
            System.out.println("string vazia");
        }else if (str == "Guilherme") {
            System.out.println("é verdadeiro");
        }else {
            System.out.println("é falso");
        }
        System.out.println(colecaDeInteiros.length);
    }
}

