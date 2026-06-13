// entities/Serie.java (Final)
package sistema_StreamingRefatorado.entitie;

import enums.Categoria;
import enums.Classificacao;

public final class Serie extends Conteudo {
    private int temporadas;
    private int episodios;
    
    public Serie(String id, String titulo, int duracao, Categoria categoria,
                 Classificacao classificacao, int temporadas, int episodios) {
        super(id, titulo, duracao, categoria, classificacao);
        this.temporadas = temporadas;
        this.episodios = episodios;
    }
    
    @Override
    public void reproduzir() {
        System.out.println("📺 Assistindo série: " + titulo);
        System.out.println("   " + temporadas + " temporadas, " + episodios + " episódios");
    }
    
    @Override
    public String getTipo() {
        return "Série";
    }
}