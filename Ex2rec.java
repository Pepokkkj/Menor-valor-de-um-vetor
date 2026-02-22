package tarefacolevatirec;

public class Ex2rec {

	public static void main(String[] args) {
	    int[] vetor = {7, 3, 9, 2, 5, 1, 8};
        int tamanho = vetor.length;

        // O primeiro menor valor começa como o valor da última posição do vetor
        int menorInicial = vetor[tamanho - 1];

        int menor = encontrarMenor(vetor, tamanho, menorInicial);

        System.out.println("Menor valor do vetor = " + menor);
    }

    public static int encontrarMenor(int[] vetor, int tamanho, int menorAtual) {

        // CONDIÇÃO DE PARADA:
        // Quando o tamanho for igual a 0, significa que todas as posições do vetor já foram verificadas.
        // Nesse momento, o menorAtual contém o menor valor encontrado, então ele é retornado.
        if (tamanho == 0) {
            return menorAtual;
        }

        // A função compara o valor da posição (tamanho - 1) com o menorAtual.
        // Se o valor atual for menor, ele se torna o novo menorAtual.
        // Em seguida, a função chama a si mesma com tamanho - 1, caminhando para o início do vetor.
        
        if (vetor[tamanho - 1] < menorAtual) {
            menorAtual = vetor[tamanho - 1];
        }

        return encontrarMenor(vetor, tamanho - 1, menorAtual);
    }
}