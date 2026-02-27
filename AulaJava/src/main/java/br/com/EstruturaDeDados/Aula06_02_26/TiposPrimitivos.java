package br.com.EstruturaDeDados.Aula06_02_26;

public class TiposPrimitivos {
    public static void main(String[] args) {
       TiposPrimitivos();
       variaveisArays();
       usoFor();
       buscaAluno();
    }

    private static void TiposPrimitivos(){
        int numero = 12;  // -2 bilhões a 2 bilhões
        double salario = 1200.50;
        float preco = 12.90994F;
        char letra = 'Z';
        byte idade = 99;   //-128 a 128
        short npq = 10000;  // - 32768 até 32768
        long grande = 90257584L;
        boolean dinheiro = false;

        System.out.println("int: "+numero);
        System.out.println("double: "+salario);
        System.out.println("float: "+preco);
        System.out.println("char: "+letra);
        System.out.println("byte: "+idade);
        System.out.println("short: "+npq);
        System.out.println("long: "+grande);
        System.out.println("boolean: "+dinheiro);
    }


    // DADOS SOLTOS EM VARIÁREIS DIFERENTES
    private static void variaveisSoltas(){
        String nome = "Maria";
        String nome1 = "Carlos";
        String nome2 = "Rogério";
        String nome3 = "Felipe";
        String nome4 = "Daniel";
        String nome5 = "Giles";
    }

    // DADOS SEMELHANTES AGRUPADOS EM UM ARRAY
    private static void variaveisArays(){
        String nomes[] = {"Maria", "Carlos", "Rogério", "Felipe", "Daniel", "Giles"};
    }

    // UTILIZANDO O LOOP FOR PARA IMPRIMIR A POSIÇÃO E O NOME
    private static void usoFor(){
        String nomes[] = {"Maria", "Carlos", "Rogério", "Felipe", "Daniel", "Giles", "Antônio", "André", "Arthur", "Yan"};

        System.out.println();
        for(int i = 0; i < nomes.length; i++){
            System.out.print("["+i+"] "+nomes[i]+", ");
        }
    }

    // BUSCA UM ALUNO ATÉ ELE SER ENCONTRADO
    private static void buscaAluno(){
        String nomes[] = {"Maria", "Carlos", "Rogério", "Felipe", "Daniel", "Giles", "Antônio", "André", "Arthur", "Yan"};
        String buscarAluno = "Antônio";

        System.out.println();
        for(int i = 0; i < nomes.length; i++){
            System.out.print("\n["+i+"] "+nomes[i]);
            if(nomes[i].equals(buscarAluno)){
                System.out.println(" Aluno encontrado!!");
                break;
            }
        }
    }
}