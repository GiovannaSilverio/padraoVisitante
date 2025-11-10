package br.edu.unife.ecot12.lab12.documento;

public interface Visitante {
    public abstract boolean visitar(Texto t);
    public abstract boolean visitar(Planilha p);
    public abstract boolean visitar(Desenho d);

}
