
//Paulo Marques e Luis Felipe

import java.util.Scanner;

public class AlgoritmosDeBusca {

    // Busca Sequencial em Vetores Não Ordenados
    public static int buscaSequencialNaoOrdenada(int[] vetor, int chave) {
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] == chave) {
                return i; 
            }
        }
        return -1; 
    }

    // Busca Sequencial em Vetores Ordenados
    public static int buscaSequencialOrdenada(int[] vetor, int chave) {
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] == chave) {
                return i; 
            } else if (vetor[i] > chave) {
                break; 
            }
        }
        return -1; // Retorna -1 se a chave não foi encontrada
    }

    // Busca Binária em Vetor Ordenado
    public static int buscaBinaria(int[] vetor, int chave) {
        int inicio = 0;
        int fim = vetor.length - 1;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;

            if (vetor[meio] == chave) {
                return meio; 
            } else if (vetor[meio] < chave) {
                inicio = meio + 1; // Procura na metade direita
            } else {
                fim = meio - 1; // Procura na metade esquerda
            }
        }
        return -1; 
    }

    // Classe auxiliar para representar um nó de uma árvore binária de busca
    static class No {
        int valor;
        No esquerda, direita;

        public No(int valor) {
            this.valor = valor;
            this.esquerda = null;
            this.direita = null;
        }
    }

    // Busca Binária em Árvore de Busca Binária
    public static boolean buscaBinariaArvore(No raiz, int chave) {
        if (raiz == null) {
            return false; 
        }

        if (raiz.valor == chave) {
            return true; 
        } else if (chave < raiz.valor) {
            return buscaBinariaArvore(raiz.esquerda, chave); 
        } else {
            return buscaBinariaArvore(raiz.direita, chave); 
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o tamanho do vetor: ");
        int tamanho = scanner.nextInt();
        int[] vetorNaoOrdenado = new int[tamanho];

        System.out.println("Digite os elementos do vetor não ordenado:");
        for (int i = 0; i < tamanho; i++) {
            vetorNaoOrdenado[i] = scanner.nextInt();
        }

        System.out.print("Digite a chave para busca sequencial não ordenada: ");
        int chave = scanner.nextInt();
        int resultadoBuscaSequencialNaoOrdenada = buscaSequencialNaoOrdenada(vetorNaoOrdenado, chave);
        if (resultadoBuscaSequencialNaoOrdenada == -1) {
            System.out.println("Chave não encontrada na busca sequencial não ordenada.");
        } else {
            System.out.println("Resultado da Busca Sequencial Não Ordenada: A chave foi encontrada no indice " + resultadoBuscaSequencialNaoOrdenada+ " do vetor");
        }
        
        System.out.println("Digite os elementos do vetor ordenado:");
        int[] vetorOrdenado = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            vetorOrdenado[i] = scanner.nextInt();
        }

        System.out.print("Digite a chave para busca sequencial ordenada: ");
        chave = scanner.nextInt();
        int resultadoBuscaSequencialOrdenada = buscaSequencialOrdenada(vetorOrdenado, chave);
        if (resultadoBuscaSequencialOrdenada == -1) {
            System.out.println("Chave não encontrada na busca sequencial ordenada.");
        } else {
            System.out.println("Resultado da Busca Sequencial Ordenada: A chave foi encontrada no indice " + resultadoBuscaSequencialOrdenada+ " do vetor");
        }

        System.out.print("Digite a chave para busca binária: ");
        chave = scanner.nextInt();
        int resultadoBuscaBinaria = buscaBinaria(vetorOrdenado, chave);
        if (resultadoBuscaBinaria == -1) {
            System.out.println("Chave não encontrada na busca binária.");
        } else {
            System.out.println("Resultado da Busca Binária: " + resultadoBuscaBinaria);
        }

        System.out.println("Construindo uma árvore binária de busca...");
        No raiz = new No(10);
        raiz.esquerda = new No(5);
        raiz.direita = new No(15);
        raiz.esquerda.esquerda = new No(3);
        raiz.esquerda.direita = new No(7);

        System.out.print("Digite a chave para busca binária na árvore: ");
        chave = scanner.nextInt();
        boolean resultadoBuscaBinariaArvore = buscaBinariaArvore(raiz, chave);
        if (!resultadoBuscaBinariaArvore) {
            System.out.println("Chave não encontrada na árvore.");
        } else {
            System.out.println("Resultado da Busca Binária na Árvore: " + chave);
        }

        scanner.close();
    }
}
