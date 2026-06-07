package generic;

import java.util.ArrayList;
import java.util.List;

public class ListaGenerica<T> {
    private final List<T> itens = new ArrayList<>();

    public void adicionar(T item) {
        itens.add(item);
    }

    public boolean remover(T item) {
        return itens.remove(item);
    }

    public List<T> listarTodos() {
        return new ArrayList<>(itens);
    }

    public int tamanho() {
        return itens.size();
    }

    public T buscar(int index) {
        return itens.get(index);
    }
}