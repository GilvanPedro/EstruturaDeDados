package br.com.EstruturaDeDados.Aula19_02_26;

public class Fila {
    private No inicio = null;
    private No fim = null;

    public void inserir(int valor){
        No novo = new No(valor);
        if(inicio == null){
            inicio = novo;
            fim = novo;
        }else{
            fim.setProximo(novo);
            fim = novo;
        }
    }

    public void consultar(){
        if(inicio == null){
            System.out.println("Fila vazia");
        } else{
            No aux = inicio;
            while(aux != null){
                System.out.println(aux.getDado());
                aux = aux.getProximo();
            }
        }
    }

    public int excluir(){
        if(inicio == null){
            System.out.println("Fila vazia");
            return -1;
        }
        int valor = inicio.getDado();
        inicio = inicio.getProximo();

        if(inicio == null){
            fim = null;
        }

        return valor;
    }
}
