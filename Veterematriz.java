public class Veterematriz {
    public static void main(String[] args)
    {
        //Criando vetor de forma dinamica com tamanho 3
        int vetorLegal[] = new int[3];
        vetorLegal[0] = 34;
        System.out.println(vetorLegal[0]);

        //Criando um vetor de forma estática
        int[] numbers = {1, 2, 3, 4, 5};

        //Percorrendo o vetor usando o For (precisa usar um laço pra acessar os dados dos vetores)
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Elementos na posição " + i + ": " + numbers[i]);
        }

        //Criando uma matriz
        int [][] primeiraMatrix = new int [3][3];
        for (int i = 0; i < primeiraMatrix.length; i++)
        {
            for (int j = 0; j < primeiraMatrix[i].length; j++)
            {
                System.out.print(primeiraMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }

}
