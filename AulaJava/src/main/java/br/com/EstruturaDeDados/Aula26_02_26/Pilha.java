package br.com.EstruturaDeDados.Aula26_02_26;

public class Pilha {
    private No topo = null;

    // Inserir no topo
    public void push(int valor) {
        No novo = new No(valor);
        novo.setProximo(topo);
        topo = novo;
    }

    // Exibir elementos
    public void consultar() {
        if (topo == null) {
            System.out.println("A pilha está vazia");
            return;
        }

        No atual = topo;
        while (atual != null) {
            System.out.println(atual.getDado());
            atual = atual.getProximo();
        }
    }

    // Remover topo
    public int pop() {
        if (topo == null) {
            System.out.println("Não há elementos para remover");
            return -1;
        }

        int valor = topo.getDado();
        topo = topo.getProximo();
        return valor;
    }
}