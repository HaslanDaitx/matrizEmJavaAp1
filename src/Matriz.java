import java.util.Random;
import java.util.Scanner;

public class Matriz {
    private int[][] dados;
    private int linhas;
    private int colunas;


    public Matriz(int linhas, int colunas) {
        this.linhas = linhas;
        this.colunas = colunas;
        this.dados = new int[linhas][colunas];
    }

    public void preencherManual() {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                System.out.println("Digite o valor para [" + i + "][" + j + "]: ");
                dados[i][j] = sc.nextInt();
            }
        }
    }

    public void preencherAutomatico() {
        Random r = new Random();
        int total = linhas * colunas;
        int[] numeros = new int[total];
        boolean[] usados = new boolean[101];

        for (int i = 0; i < total; i++) {
            int valor;
            do {
                valor = r.nextInt(100) + 1;
        }while (usados[valor]);
            usados[valor] = true;
            numeros[i] = valor;
        }

        int k = 0;
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                dados[i][j] = numeros[k++];
            }
        }
    }

    public void remover(int i, int j) {
        if (i >= 0 && i < linhas && j >= 0 && j < colunas) {
            dados[i][j] = 0;
        }else{
            System.out.println("Posição Inválida!");
        }
    }

    public void exibir() {
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                System.out.print(dados[i][j] + " | ");
            }
            System.out.println();
        }
    }

    public void ordenarPorLinhas() {
        for (int i = 0; i < linhas; i++) {
            Ordenacao.bubbleSort(dados[i]);
        }
    }

    public void ordenarPorColunas() {
        for (int j = 0; j < colunas; j++) {
            for (int pass = 0; pass < linhas - 1; pass++) {
                for (int i = 0; i < linhas - 1 - pass; i++) {
                    if (dados[i][j] > dados[i + 1][j]) {
                        int temp = dados[i][j];
                        dados[i][j] = dados[i + 1][j];
                        dados[i + 1][j] = temp;
                    }
                }
            }
        }
    }


    public void ordenarMatrizCompleta() {
        int[] vetor = new int[linhas * colunas];
        int k = 0;
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                vetor[k++] = dados[i][j];
            }
        }

        Ordenacao.mergeSort(vetor, 0, vetor.length - 1);

        k = 0;
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                dados[i][j] = vetor[k++];
            }
        }
    }

}
