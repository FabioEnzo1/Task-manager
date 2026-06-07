package controller;

import dao.TarefaDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Tarefa;

public class TarefaController {

    @FXML private TextField txtTitulo;
    @FXML private TextArea txtDescricao;
    @FXML private TableView<Tarefa> tblTarefas;
    @FXML private TableColumn<Tarefa, Integer> colId;
    @FXML private TableColumn<Tarefa, String> colTitulo;
    @FXML private TableColumn<Tarefa, String> colDescricao;
    @FXML private TableColumn<Tarefa, String> colConcluida;

    private final TarefaDAO dao = new TarefaDAO();
    private final ObservableList<Tarefa> tarefas = FXCollections.observableArrayList();
    private Tarefa tarefaEmEdicao = null;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());
        colTitulo.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTitulo()));
        colDescricao.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getDescricao()));
        colConcluida.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(
                data.getValue().isConcluida() ? "Sim" : "Não"
        ));

        carregarTarefas();
    }

    @FXML
    public void salvarTarefa() {
        String titulo = txtTitulo.getText().trim();
        String descricao = txtDescricao.getText().trim();

        if (titulo.isEmpty()) {
            alert("Erro", "Título não pode ser vazio.");
            return;
        }

        if (tarefaEmEdicao == null) {
            dao.inserir(new Tarefa(0, titulo, descricao));
            alert("Sucesso", "Tarefa cadastrada com sucesso.");
        } else {
            tarefaEmEdicao.setTitulo(titulo);
            tarefaEmEdicao.setDescricao(descricao);
            dao.atualizar(tarefaEmEdicao);
            alert("Sucesso", "Tarefa atualizada com sucesso.");
            tarefaEmEdicao = null;
        }

        limparCampos();
        carregarTarefas();
    }

    @FXML
    public void carregarTarefas() {
        tarefas.setAll(dao.listar());
        tblTarefas.setItems(tarefas);
    }

    @FXML
    public void editarSelecionada() {
        Tarefa selecionada = tblTarefas.getSelectionModel().getSelectedItem();
        if (selecionada == null) {
            alert("Aviso", "Selecione uma tarefa para editar.");
            return;
        }

        tarefaEmEdicao = selecionada;
        txtTitulo.setText(selecionada.getTitulo());
        txtDescricao.setText(selecionada.getDescricao());
    }

    @FXML
    public void concluirSelecionada() {
        Tarefa selecionada = tblTarefas.getSelectionModel().getSelectedItem();
        if (selecionada == null) {
            alert("Aviso", "Selecione uma tarefa.");
            return;
        }

        dao.concluir(selecionada.getId());
        carregarTarefas();
    }

    @FXML
    public void removerSelecionada() {
        Tarefa selecionada = tblTarefas.getSelectionModel().getSelectedItem();
        if (selecionada == null) {
            alert("Aviso", "Selecione uma tarefa.");
            return;
        }

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Confirmação");
        confirmacao.setHeaderText(null);
        confirmacao.setContentText("Deseja realmente remover a tarefa selecionada?");

        if (confirmacao.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            dao.remover(selecionada.getId());
            carregarTarefas();
            alert("Sucesso", "Tarefa removida com sucesso.");
        }
    }

    private void limparCampos() {
        txtTitulo.clear();
        txtDescricao.clear();
    }

    private void alert(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}