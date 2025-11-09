public class Operadores {
    public static void main(String[] args)
    {
        //operadores de atribuição: =, +=, -+, /=, *=
        //esses vao mudar o valor atual da variavel + a operação
        int a = 1;
        a +=3; //mesma coisa que a = a+3
        System.out.println("Resultado da operacao é "+ a);

        //aumentar o valor da variavel em 1

        int incremento = 4;
        incremento++;
        System.out.println("Valor incrementado: " + incremento);

        //operadores logicos
        if (a>6 && incremento>6)
        {
            System.out.println(true);
        }
        else
        {
            System.out.println(false);
        }

        //Operador ternario
        int age = 18;
        String message = (age >= 18) ? "Adult0" : "Criança";

        System.out.println(message);



    }

    public static class ExemploJava {
        public static void main(String[] args) {
            // Declaração de variáveis primitivas
            int numero = 8;
            double preco = 10.87;
            boolean ativo = false;
            // Estrutura de controle de fluxo (if-else)
            if (numero > 7) {
                System.out.println("Parabens, este numero é maior que 7!");
            } else {
                System.out.println("Parabens, este numero é menor que 7!");
            }

            // Estrutura de repetição (for loop)
            for (int i = 0; i < 4; i++) {
                System.out.println("Iteração número: " + i);
            }

            // Tratamento de exceção
            try {
                int[] vetor = {1, 2, 3};
                System.out.println("Acessando posição inexistente: " + vetor[5]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Erro: Tentou acessar uma posição inválida do vetor!");
            }

            // Manipulação de array (vetor)
            int[] numeros = {3, 2, 8, 1, 1};
            for (int n : numeros) {
                System.out.println("Número do array: " + n);
            }
            // Exemplo de matriz (array bidimensional)
            int[][] matriz = {
                    {4, 2, 3},
                    {5, 9, 13}
            };

            // Imprimindo a matriz
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {
                    System.out.print(matriz[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}
