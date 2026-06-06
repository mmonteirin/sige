package model;

import estrutura.ListaGenerica;

public interface Gerenciavel<T> {
    void adicionar(T item);
    void editar(T item);
    void remover(T item);
    ListaGenerica<T> listar();
}
