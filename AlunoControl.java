package edu.curso;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class AlunoControl {

    private final ObservableList<Aluno> lista = FXCollections.observableArrayList();
    
    public void adicionar (Aluno aluno) {
        lista.add(aluno);
    }

    public ObservableList<Aluno> pesquisarPorNome(String nome) {
        ObservableList<Aluno> lista2 = FXCollections.observableArrayList();
        for (Aluno aluno : lista) {
            if (aluno.getNome().contains(nome)) {
                lista2.add(aluno);
            }
        }
        return lista2;
    }

}