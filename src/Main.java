import model.Cliente;
import service.ArquivoService;
import service.ClienteService;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc =
                new Scanner(System.in);

        ClienteService service =
                new ClienteService();
        int proximoId = 1;

        for (Cliente c :
                service.getClientes()) {

            if (c.getId() >= proximoId) {
                proximoId =
                        c.getId() + 1;
            }
        }

        int opcao;
        do {
            System.out.println(
                    "\n      MINI CRM      "
            );
            System.out.println(
                    "1- Cadastrar Cliente"
            );
            System.out.println(
                    "2- Listar Clientes"
            );
            System.out.println(
                    "3- Buscar Cliente"
            );
            System.out.println(
                    "4- Remover Cliente"
            );
            System.out.println(
                    "5- Salvar"
            );
            System.out.println(
                    "0- Sair"
            );
            System.out.print(
                    "Escolha: "
            );

            opcao =
                    Integer.parseInt(
                            sc.nextLine()
                    );

            switch (opcao) {
                case 1:

                    System.out.print(
                            "Nome: "
                    );
                    String nome =
                            sc.nextLine();
                    System.out.print(
                            "Email: "
                    );
                    String email =
                            sc.nextLine();
                    service.adicionar(
                            new Cliente(
                                    proximoId++,
                                    nome,
                                    email
                            )
                    );
                    System.out.println(
                            "Cliente cadastrado!"
                    );
                    break;

                case 2:

                    service.listar();
                    break;

                case 3:
                    System.out.print(
                            "ID: "
                    );

                    int idBusca =
                            Integer.parseInt(
                                    sc.nextLine()
                            );
                    Cliente cliente =
                            service.buscar(
                                    idBusca
                            );

                    if (cliente != null) {
                        System.out.println(
                                cliente
                        );
                    } else {
                        System.out.println(
                                "Cliente não encontrado."
                        );
                    }
                    break;

                case 4:

                    System.out.print(
                            "ID: "
                    );

                    int idRemover =
                            Integer.parseInt(
                                    sc.nextLine()
                            );
                    service.remover(
                            idRemover
                    );

                    System.out.println(
                            "Cliente removido."
                    );
                    break;

                case 5:

                    ArquivoService.salvar(
                            service.getClientes()
                    );
                    break;

                case 0:

                    ArquivoService.salvar(
                            service.getClientes()
                    );
                    System.out.println(
                            "Encerrando..."
                    );

                    break;

                default:

                    System.out.println(
                            "Opção inválida."
                    );
            }

        } while (opcao != 0);
        sc.close();
    }
}