package br.com.EstruturaDeDados.Aula26_02_26;

public class PilhaD {
    public static void main(String[] args) {
        Pilha pilha = new Pilha();

        pilha.push(10);
        pilha.push(20);
        pilha.push(30);

        System.out.println("Elementos da pilha:");
        pilha.consultar();

        System.out.println("Removido: " + pilha.pop());

        System.out.println("Após remoção:");
        pilha.consultar();
    }
}