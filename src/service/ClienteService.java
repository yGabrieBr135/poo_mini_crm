package service;

import model.Cliente;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ClienteService
        implements Crud<Cliente> {

    private List<Cliente> clientes;

    public ClienteService() {
        clientes = ArquivoService.carregar();
    }

    @Override
    public void adicionar(Cliente cliente) {
        clientes.add(cliente);
    }

    @Override
    public void remover(int id) {

        clientes.removeIf(
                c -> c.getId() == id
        );
    }

    @Override
    public Cliente buscar(int id) {

        for (Cliente cliente : clientes) {
            if (cliente.getId() == id) {
                return cliente;
            }
        }
        return null;
    }

    @Override
    public void listar() {

        clientes.sort(
                new Comparator<Cliente>() {
                    @Override
                    public int compare(
                            Cliente c1,
                            Cliente c2
                    ) {
                        return c1.getNome()
                                .compareToIgnoreCase(
                                        c2.getNome()
                                );
                    }
                }
        );

        if (clientes.isEmpty()) {

            System.out.println(
                    "Nenhum cliente cadastrado."
            );
            return;
        }
        clientes.forEach(
                System.out::println
        );
    }

    public List<Cliente> getClientes() {
        return clientes;
    }
}