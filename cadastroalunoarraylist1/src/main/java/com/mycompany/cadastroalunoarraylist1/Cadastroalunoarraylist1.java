package com.mycompany.cadastroalunoarraylist1;

public class Cadastroalunoarraylist1 {

    public static void main(String[] args) {

        AlunoDAO dao = new AlunoDAO();

        dao.salvar(new Aluno("João", 20, "001"));
        dao.salvar(new Aluno("Maria", 22, "002"));
        dao.salvar(new Aluno("Pedro", 19, "003"));

        System.out.println("LISTA INICIAL:");
        dao.listar();

        System.out.println("REMOVENDO 002:");
        dao.remover("002");

        System.out.println("DEPOIS:");
        dao.listar();
    }
}