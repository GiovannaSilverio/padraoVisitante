package br.edu.unife.ecot12.lab12.documento;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random r = new Random();
        List<Documento>lista = new ArrayList<Documento>();
        for(int i=0;i<1000;i++){
            switch (r.nextInt(3)) {
                case 0:
                    Texto t = new Texto();
                    t.setSigilo(r.nextBoolean());
                    lista.add(t);
                    break;
                case 1:
                    Planilha p = new Planilha();
                    p.setConfidencial(r.nextBoolean());
                    p.setUltimaLinha(r.nextInt(50));
                    p.setUltimaColuna(r.nextInt(50));

                    lista.add(p);
                    break;
                case 2:
                    Desenho d = new Desenho();
                    d.setPublico(r.nextBoolean());
                    d.setLinhas(r.nextInt(50));                  
                    d.setColunas(r.nextInt(50));
                    lista.add(d);


            }
            
        }

        Sigilo v = new Sigilo();
        for(Documento d: lista){
            if (d.aceitar(v)){
                System.out.println(d);
            }
        }
    }
}