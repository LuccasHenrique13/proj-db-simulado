package org.example;

import java.util.HashMap;
import java.util.Map;

public class BancoComIndiceSimulado {

    private Map<Integer, Produto> tabela;


    private NoIndice raiz;

    public BancoComIndiceSimulado() {
        tabela = new HashMap<>();
        carregarTabela();
        montarIndice();
    }

    private void carregarTabela() {
      
        tabela.put(101, new Produto(101, "Teclado Mecânico Custom", 850.00));
        tabela.put(205, new Produto(205, "Mouse Fallen Pantera Pro", 450.00));
        tabela.put(310, new Produto(310, "Monitor Gamer 144Hz", 1200.00));
        tabela.put(450, new Produto(450, "Headset Gamer", 300.00));
        tabela.put(520, new Produto(520, "Mousepad Gigante", 120.00));
        tabela.put(610, new Produto(610, "Cadeira Ergonômica", 1500.00));
    }

    private void montarIndice() {
        raiz = new NoIndice(false);
        raiz.chaves.add(310);
        raiz.chaves.add(520);

        NoIndice folha1 = new NoIndice(true);
        folha1.chaves.add(101);
        folha1.chaves.add(205);

        NoIndice folha2 = new NoIndice(true);
        folha2.chaves.add(310);
        folha2.chaves.add(450);

        NoIndice folha3 = new NoIndice(true);
        folha3.chaves.add(520);
        folha3.chaves.add(610);

        raiz.filhos.add(folha1);
        raiz.filhos.add(folha2);
        raiz.filhos.add(folha3);
    }

    public void listarProdutos() {
        System.out.println("\n--- Lista de Produtos ---");
        for (Produto p : tabela.values()) {
            System.out.println(p);
        }
        System.out.println("-------------------------");
    }

    
    public Produto buscaProdutoPorCodigo(int codigo) {
        System.out.println("\n[Simulando consulta SQL]");
        System.out.println("Ex: SELECT * FROM produtos WHERE codigo = " + codigo + "\n");

        System.out.println("Iniciando a busca pelo produto Código: " + codigo + "...");
        boolean encontrado = buscarNoIndice(raiz, codigo);

        if (encontrado) {
            System.out.println("Código encontrado no Índice. Buscando registro na tabela...");
            return tabela.get(codigo);
        } else {
            System.out.println("Código Não encontrado no índice.");
            return null;
        }
    }

    private boolean buscarNoIndice(NoIndice no, int valor) {
        System.out.println("Visitando nó índice: " + no.chaves);
        int i = 0;
        while (i < no.chaves.size() && valor > no.chaves.get(i)) {
            i++;
        }
        if (no.folha) {
            if (no.chaves.contains(valor)) {
                System.out.println("Código: " + valor + " encontrado na folha " + no.chaves);
                return true;
            } else {
                System.out.println("Cheguei na folha " + no.chaves + " e não encontrei o Código");
                return false;
            }
        }
        System.out.println("Descendo para o filho " + i + "...");
        return buscarNoIndice(no.filhos.get(i), valor);
    }
}