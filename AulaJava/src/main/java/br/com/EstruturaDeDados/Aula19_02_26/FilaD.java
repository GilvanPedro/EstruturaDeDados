package br.com.EstruturaDeDados.Aula19_02_26;

public class FilaD {
    public static void main(String[] args) {
        Fila fila = new Fila();

        fila.inserir(1);
        fila.inserir(2);
        fila.inserir(5);
        fila.inserir(8);

        System.out.println("Fila:");
        fila.consultar();

        System.out.println("Removido: "+ fila.excluir());

        System.out.println("Fila após exclusão:");
        fila.consultar();
    }
}
