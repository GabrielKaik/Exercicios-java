public class Helloworld {
    public static void main(String[] args){
        System.out.println("Testando tipos de variáveis");

        int num = 10;
        float decimalSimples = 23;
        double decimalPreciso = 12.123;

        System.out.println(num);
        System.out.println(decimalSimples);
        System.out.println(decimalPreciso);

        //Agora sobre vetor (array).
        //Vai sair um valor diferente pois o java vai mostrar o id do espaço na memoria que o array está.
        //Pra acessar os valores do array tem que usar uma estrutura de repetição.
        int[] arraySimples = {1, 2, 3, 4};
        System.out.println("O id em que esse array está armazenado é: "+ arraySimples);

        for(int i = 0; i < arraySimples.length; i++)
        {
            int posicao = i;
            System.out.println("Valor na posicao " + posicao);
            System.out.println(arraySimples[i]);
        }
    }
}
