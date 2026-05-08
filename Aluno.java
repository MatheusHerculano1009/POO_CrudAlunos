package edu.curso;

import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;

public class Aluno {

    private final SimpleLongProperty id = new SimpleLongProperty();
    private final SimpleStringProperty ra = new SimpleStringProperty();
    private final SimpleStringProperty nome = new SimpleStringProperty();
    private final SimpleStringProperty nascimento = new SimpleStringProperty();

    public Long getId() {
        return id.get();
    }

    public String getRa() {
        return ra.get();
    }

    public String getNome() {
        return nome.get();
    }

    public String getNascimento() {
        return nascimento.get();
    }

    public void setId(Long id) {
        this.id.set(id);
    }

    public void setRa(String ra) {
        this.ra.set(ra);
    }

    public void setNome(String nome) {
        this.nome.set(nome);

    }
    public void setNascimento(String nascimento) {
        this.nascimento.set(nascimento);
    }

    public SimpleStringProperty nomeProperty() {
        return nome;
    }

    public SimpleLongProperty idProperty() {
        return id;
    }

    public SimpleStringProperty raProperty() {
        return ra;
    }

    public SimpleStringProperty nascimentoProperty() {
        return nascimento;
    }


}