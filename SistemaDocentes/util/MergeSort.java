package util;

import model.Professor;

public class MergeSort {

    // Ordena array de Professor por pontuação, decrescente
    public static void ordenarPorPontuacao(Professor[] arr, int ini, int fim) {
        if (ini >= fim) return;
        int meio = (ini + fim) / 2;
        ordenarPorPontuacao(arr, ini, meio);
        ordenarPorPontuacao(arr, meio + 1, fim);
        merge(arr, ini, meio, fim);
    }

    private static void merge(Professor[] arr, int ini, int meio, int fim) {
        Professor[] esq = new Professor[meio - ini + 1];
        Professor[] dir = new Professor[fim - meio];

        System.arraycopy(arr, ini, esq, 0, esq.length);
        System.arraycopy(arr, meio + 1, dir, 0, dir.length);

        int i = 0, j = 0, k = ini;
        while (i < esq.length && j < dir.length) {
            if (esq[i].getPontuacao() >= dir[j].getPontuacao()) {
                arr[k++] = esq[i++];
            } else {
                arr[k++] = dir[j++];
            }
        }
        while (i < esq.length) arr[k++] = esq[i++];
        while (j < dir.length) arr[k++] = dir[j++];
    }
}
