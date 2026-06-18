package model;

public class Cliente extends Pessoa {

    public Cliente(int id, String nome, String email) {
        super(id, nome, email);
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %d | Nome: %s | Email: %s",
                id, nome, email
        );
    }
}