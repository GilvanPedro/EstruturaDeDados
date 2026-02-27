package br.com.EstruturaDeDados.Aula12_02_26;

import java.util.ArrayList;
import java.util.List;

public class Arraylist {

    public static void main(String[] args) {
        CompartilhamentoReferencia();
    }

    // UTILIZANDO ARRAYLIST AO INVEZ DE ARRAY
    public static void ArrayProblema() {
        List<Integer> notas = new ArrayList<>();

        notas.add(14);
        notas.add(70);
        notas.add(90);
    }


    // CONSERTANDO O COMPARTILHAMENTO DE REFERÊNCIA, FAZENDO COM QUE AO INVEZ DE SER SÓ PROFESSORA = ALUNOS, EU CRIO UMA NOVA ARRAYLIST, E ADICIONO AS INFORMAÇÕES DA LISTA ALUNOS A DO PROFESSOR
    public static void CompartilhamentoReferencia() {
        List<String> alunos = new ArrayList<>();
        alunos.add("Ana");
        alunos.add("Bruno");

        List<String> professorA = new ArrayList<>(alunos);
        List<String> professorB =  new ArrayList<>(alunos);

        professorA.add("Carlos");
        professorB.add("Roberto");
        professorB.add("Amanda");
        System.out.println("ProfessorA = " + professorA);
        System.out.println("ProfessorB = " + professorB);
        System.out.println("Alunos: " + alunos);
    }
}
