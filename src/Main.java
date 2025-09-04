public class Main {
    public static void main(String[] args) {
        Matriz m = new Matriz(4, 4);

        m.preencherManual();
        System.out.println("\nMatriz Adicionada pelo usuário:");
        m.exibir();
        System.out.println("\nMatriz organizada com sucesso:");
        m.ordenarMatrizCompleta();
        m.exibir();

        System.out.println("\nMatriz Preenchida Automaticamente: ");
        m.preencherAutomatico();
        m.exibir();

        System.out.println("\nOrdenado por Linha: ");
        m.ordenarPorLinhas();
        m.exibir();

        System.out.println("\nOrdenado por Coluna: ");
        m.ordenarPorColunas();
        m.exibir();

        System.out.println("\nOrdenada por vetor: ");
        m.ordenarMatrizCompleta();
        m.exibir();

        System.out.println("\nRemovendo valor da posição [1][1]: ");
        m.remover(1,1);
        System.out.println("\nMatriz após remoção: ");
        m.exibir();
    }
}