package model;

public final class Interacao {

    private final TipoInteracao tipo;
    private final String descricao;

    public Interacao(
            TipoInteracao tipo,
            String descricao
    ) {
        this.tipo = tipo;
        this.descricao = descricao;
    }

    public TipoInteracao getTipo() {
        return tipo;
    }

    public String getDescricao() {
        return descricao;
    }
}