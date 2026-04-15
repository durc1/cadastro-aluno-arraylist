package com.mycompany.cadastroalunoarraylist1;

import java.util.ArrayList;

public class AlunoDAO {

    private ArrayList<Aluno> lista = new ArrayList<>();

    public void salvar(Aluno aluno) {
        lista.add(aluno);
    }

    public void listar() {
        for (Aluno a : lista) {
            a.mostrarDados();
        }
    }

    public void remover(String matricula) {
        lista.removeIf(a -> a.getMatricula().equals(matricula));
    }
}