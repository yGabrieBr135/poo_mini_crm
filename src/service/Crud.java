package service;

public interface Crud<T> {
    void adicionar(T obj);
    void remover(int id);
    T buscar(int id);
    void listar();
}