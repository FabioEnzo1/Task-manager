package dao;

import model.Tarefa;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TarefaDAOTest {

    private final TarefaDAO dao = new TarefaDAO();

    @AfterEach
    void limparBanco() {
        List<Tarefa> tarefas = dao.listar();
        for (Tarefa t : tarefas) {
            if (t.getTitulo().startsWith("TESTE_")) {
                dao.remover(t.getId());
            }
        }
    }

    @Test
    void deveInserirEListarTarefa() {
        Tarefa tarefa = new Tarefa(0, "TESTE_Inserir", "Teste de inserção");
        dao.inserir(tarefa);

        List<Tarefa> tarefas = dao.listar();
        boolean encontrada = tarefas.stream()
                .anyMatch(t -> t.getTitulo().equals("TESTE_Inserir"));

        assertTrue(encontrada);
    }

    @Test
    void deveConcluirTarefa() {
        Tarefa tarefa = new Tarefa(0, "TESTE_Concluir", "Teste de conclusão");
        dao.inserir(tarefa);

        Tarefa inserida = dao.listar().stream()
                .filter(t -> t.getTitulo().equals("TESTE_Concluir"))
                .findFirst()
                .orElseThrow();

        boolean ok = dao.concluir(inserida.getId());

        assertTrue(ok);
    }

    @Test
    void deveRemoverTarefa() {
        Tarefa tarefa = new Tarefa(0, "TESTE_Remover", "Teste de remoção");
        dao.inserir(tarefa);

        Tarefa inserida = dao.listar().stream()
                .filter(t -> t.getTitulo().equals("TESTE_Remover"))
                .findFirst()
                .orElseThrow();

        boolean ok = dao.remover(inserida.getId());

        assertTrue(ok);
    }
}