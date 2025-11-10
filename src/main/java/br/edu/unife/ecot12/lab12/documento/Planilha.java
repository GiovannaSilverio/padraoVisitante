package br.edu.unife.ecot12.lab12.documento;

public class Planilha extends Documento {
    private boolean confidencial;
    private int ultimaLinha;
    private int ultimaColuna;

    @Override
    public boolean aceitar(Visitante v) {
         return v.visitar(this);
    }

    public void unicaPagina(){}
    public void multiplasPaginas(){}


    public boolean isConfidencial() {
        return confidencial;
    }

    public void setConfidencial(boolean confidencial) {
        this.confidencial = confidencial;
    }

    public int getUltimaLinha() {
        return ultimaLinha;
    }

    public void setUltimaLinha(int ultimaLinha) {
        this.ultimaLinha = ultimaLinha;
    }

    public int getUltimaColuna() {
        return ultimaColuna;
    }

    public void setUltimaColuna(int ultimaColuna) {
        this.ultimaColuna = ultimaColuna;
    }

    
}


