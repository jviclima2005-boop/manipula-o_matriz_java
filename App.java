public class App {

    public static void main(String[] args) {
        
        int [][] matriz = {
            {90,20,39},
            {434,45,6},
            {2,87,944}
        };
        int maiorlinha = matriz[0][0];
        int linhamaior = 0;
        int soma =0;
        int soma02 =0;
        int maior_numero = matriz[0][0];
        int menor_numero = matriz[0][0];
        int contadordeimpares = 0;
        int contadordepares =0;


        for(int i = 0; i < matriz.length;i++){
            int somalinha =0;

            for(int j=0; j < matriz[i].length;j++){
                somalinha+=matriz[i][j];
            }
            if(somalinha > maiorlinha){
                maiorlinha = somalinha;
                linhamaior = i;
            }

            
            System.out.println("Linha " + i + " = " + somalinha);
            
        }
        int colunamaior =0;
        int maiorcoluna = matriz[0][0];

        for(int j =0; j < matriz[0].length;j++){
            int somacoluna =0;

            for(int i = 0; i < matriz.length;i++){
                somacoluna+=matriz[i][j];
            }
            if(somacoluna > maiorcoluna){
                maiorcoluna = somacoluna;
                colunamaior = j;
            }
            System.out.println("Coluna " + j + " = " + somacoluna);
        }

        for(int i=0; i < matriz.length;i++){
            soma+=matriz[i][i];
            soma02+=matriz[i][matriz.length - 1 - i];
        }

        System.out.println("\n==  MATRIZ  ==");
        for(int linha = 0; linha < matriz.length;linha++){
            for(int coluna =0; coluna < matriz[linha].length;coluna++){

                
                System.out.print( matriz[linha][coluna] + "   ");
                
                if(matriz[linha][coluna]%2==0){
                    contadordepares++;
                }

                if(matriz[linha][coluna]%2==1){
                    contadordeimpares++;
                }


                if(matriz[linha][coluna] > maior_numero){
                    maior_numero = matriz[linha][coluna];
                }

                if(matriz[linha][coluna] < menor_numero){
                    menor_numero = matriz[linha][coluna];
                }
            }
            System.out.println();
        }



        System.out.println("\nA linha " + linhamaior + " possui a maior soma: " + maiorlinha);
        System.out.println("A coluna " + colunamaior + " possui a maior soma: " + maiorcoluna);
        System.out.println("Soma da diagonal principal: " +soma );
        System.out.println("Soma da diagonal secundaria: " + soma02);
        System.out.println("O maior número da matriz é: " + maior_numero);
        System.out.println("O menor número da matriz é: " + menor_numero);
        System.out.println("Quantidade de números pares: " + contadordepares);
        System.out.println("Quantidade de números impares: " + contadordeimpares);
    }
}