package service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import model.Cliente;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ArquivoService {

    private static final String ARQUIVO =
            "clientes.json";

    private static final Gson gson =
            new GsonBuilder()
                    .setPrettyPrinting()
                    .create();

    public static void salvar(
            List<Cliente> clientes
    ) {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter(ARQUIVO))) {
            bw.write(gson.toJson(clientes));

            System.out.println(
                    "Clientes salvos com sucesso!"
            );

        } catch (IOException e) {
            System.out.println(
                    "Erro ao salvar arquivo."
            );
        }
    }

    public static List<Cliente> carregar() {

        File arquivo = new File(ARQUIVO);

        if (!arquivo.exists()) {
            return new ArrayList<>();
        }
        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(arquivo))) {
            StringBuilder json =
                    new StringBuilder();
            String linha;

            while ((linha = br.readLine()) != null) {
                json.append(linha);
            }
            Type tipoLista =
                    new TypeToken<
                            ArrayList<Cliente>>() {
                    }.getType();

            List<Cliente> clientes =
                    gson.fromJson(
                            json.toString(),
                            tipoLista
                    );

            return clientes != null
                    ? clientes
                    : new ArrayList<>();

        } catch (Exception e) {
            System.out.println(
                    "Erro ao carregar arquivo."
            );
        }

        return new ArrayList<>();
    }
}