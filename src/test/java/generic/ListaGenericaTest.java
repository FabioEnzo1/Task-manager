package generic;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ListaGenericaTest {

    @Test
    void deveAdicionarItemNaLista() {
        ListaGenerica<String> lista = new ListaGenerica<>();
        lista.adicionar("Java");

        assertEquals(1, lista.tamanho());
        assertEquals("Java", lista.buscar(0));
    }

    @Test
    void deveRemoverItemDaLista() {
        ListaGenerica<String> lista = new ListaGenerica<>();
        lista.adicionar("Java");
        lista.adicionar("SQL");

        boolean removido = lista.remover("Java");

        assertTrue(removido);
        assertEquals(1, lista.tamanho());
        assertEquals("SQL", lista.buscar(0));
    }

    @Test
    void deveListarTodosOsItens() {
        ListaGenerica<String> lista = new ListaGenerica<>();
        lista.adicionar("Java");
        lista.adicionar("JUnit");

        List<String> itens = lista.listarTodos();

        assertEquals(2, itens.size());
        assertTrue(itens.contains("Java"));
        assertTrue(itens.contains("JUnit"));
    }
}