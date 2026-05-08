package edu.curso;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class AlunoBoundary extends Application {

    private final AlunoControl c = new AlunoControl();

    TextField txtId = new TextField();
    TextField txtRa = new TextField();
    TextField txtNome= new TextField();
    TextField txtNascimento = new TextField();

    TableView<Aluno> tabela = new TableView<Aluno>();
    TableColumn<Aluno, Long> colunaId = new TableColumn<>("Id");
    TableColumn<Aluno, String> colunaRa = new TableColumn<>("Ra");
    TableColumn<Aluno, String> colunaNome = new TableColumn<>("Nome");
    TableColumn<Aluno, String> colunaNascimento = new TableColumn<>("Nascimento");

    class ManipuladorEventos implements EventHandler<ActionEvent> {

        @Override
        public void handle (ActionEvent e) {

            Button botao = (Button) e.getSource();
            if (botao.getText().equals("Adicionar")) {
                Aluno aluno = new Aluno();
                aluno = boundaryToEntity();
                c.adicionar(aluno);
            }
            if (botao.getText().equals("Pesquisar")) {
                String nome = entityToBoundary();
                tabela.setItems((ObservableList<Aluno>) c.pesquisarPorNome(nome));
            }
            txtId.clear();
            txtRa.clear();
            txtNome.clear();
            txtNascimento.clear();
        }
    }


    @Override
    public void start (Stage stage) {

        GridPane pane = new GridPane();
        pane.setHgap(10);
        pane.setVgap(10);
        Scene scen = new Scene(pane, 640, 480);

        Label lblId = new Label("Id");
        pane.add(lblId, 0, 0);
        pane.add(txtId, 1, 0);

        Label lblRa = new Label("Ra");
        pane.add(lblRa, 0, 1);
        pane.add(txtRa, 1, 1);

        Label lblNome = new Label("Nome");
        pane.add(lblNome, 0, 2);
        pane.add(txtNome, 1, 2);

        Label lblNascimento = new Label("Nascimento");
        pane.add(lblNascimento, 0, 3);
        pane.add(txtNascimento, 1, 3);

        Button btnAdicionar = new Button("Adicionar");
        pane.add(btnAdicionar, 0, 4);

        Button btnPesquisar = new Button("Pesquisar");
        pane.add(btnPesquisar, 1, 4);
        
        generateTable();
        tabela.setMinWidth(600);
        tabela.setMinHeight(300);
        tabela.setPlaceholder(new Label("Não há conteúdo na tabela"));

        pane.add(tabela, 0, 5, 2, 1);

        EventHandler<ActionEvent> manipulador = new ManipuladorEventos();
        btnAdicionar.setOnAction(manipulador);
        btnPesquisar.setOnAction(manipulador);

        stage.setScene(scen);
        stage.show();
    }

    public Aluno boundaryToEntity() {
        Aluno aluno = new Aluno();
        aluno.setId(Long.valueOf(txtId.getText()));
        aluno.setNome(txtNome.getText());
        aluno.setRa(txtRa.getText());
        aluno.setNascimento(txtNascimento.getText());
        return aluno;
    }

    public String entityToBoundary() {
        return txtNome.getText();
    }

    public void generateTable() {
        colunaId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colunaRa.setCellValueFactory(new PropertyValueFactory<>("ra"));
        colunaNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colunaNascimento.setCellValueFactory(new PropertyValueFactory<>("nascimento"));

        colunaId.setPrefWidth(50);
        colunaRa.setPrefWidth(100);
        colunaNome.setPrefWidth(250);
        colunaNascimento.setPrefWidth(200);

        tabela.getColumns().add(colunaId);
        tabela.getColumns().add(colunaRa);
        tabela.getColumns().add(colunaNome);
        tabela.getColumns().add(colunaNascimento);
    }

    public static void main (String [] args) {
        Application.launch(AlunoBoundary.class, args);
    }

}
