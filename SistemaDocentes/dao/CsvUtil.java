package dao;

import util.ListaEncadeada;
import util.No;

import java.io.*;

public class CsvUtil {

    public static ListaEncadeada<String[]> ler(String arquivo) {
        ListaEncadeada<String[]> lista = new ListaEncadeada<>();
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                if (!linha.isEmpty()) lista.inserir(linha.split(",", -1));
            }
        } catch (IOException e) { /* arquivo inexistente = lista vazia */ }
        return lista;
    }

    public static void salvar(String arquivo, ListaEncadeada<String[]> lista) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(arquivo, false))) {
            No<String[]> atual = lista.getCabeca();
            while (atual != null) {
                pw.println(String.join(",", atual.dado));
                atual = atual.prox;
            }
        } catch (IOException e) {
            System.err.println("Erro ao salvar arquivo: " + arquivo);
        }
    }
}
