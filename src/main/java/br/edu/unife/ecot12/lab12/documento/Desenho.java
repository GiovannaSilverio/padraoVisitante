package br.edu.unife.ecot12.lab12.documento;

public class Desenho extends Documento {
    private int paletaCores;
    private boolean publico;
    private int linhas;
    private int colunas;

    @Override
    public boolean aceitar(Visitante v) {
        return v.visitar(this);
    }

    public void apresentar(){}
    public void apresentarFullHd(){}
    public void apresentar4k(){}


    public int getPaletaCores() {
        return paletaCores;
    }

    public void setPaletaCores(int paletaCores) {
        this.paletaCores = paletaCores;
    }

    public boolean isPublico() {
        return publico;
    }

    public void setPublico(boolean publico) {
        this.publico = publico;
    }

    public int getLinhas() {
        return linhas;
    }

    public void setLinhas(int linhas) {
        this.linhas = linhas;
    }

    public int getColunas() {
        return colunas;
    }

    public void setColunas(int colunas) {
        this.colunas = colunas;
    }
    




    }

