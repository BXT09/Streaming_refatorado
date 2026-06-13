// Filme.java
package sistema_StreamingRefatorado.entitie;

import sistema_StreamingRefatorado.enums.Categoria;
import sistema_StreamingRefatorado.enums.Classificacao;

public final class Filme extends Conteudo {
    private String diretor;
    private int ano;

    public Filme(String id, String titulo, int duracao, Categoria categoria,
                 Classificacao classificacao, String diretor, int ano) {
        super(id, titulo, duracao, categoria, classificacao);
        this.diretor = diretor;
        this.ano = ano;
    }

    @Override
    public void reproduzir() {
        // CORREÇÃO: Mudado de 'titulo' para 'getTitulo()' por conta do encapsulamento
        System.out.println("🎬 Assistindo filme: " + getTitulo() + " (" + ano + ")");
        System.out.println("   Diretor: " + diretor);
    }

    @Override
    public String getTipo() {
        return "Filme";
    }

    // Boa prática: Adicionar os getters específicos da classe filha, caso precise no futuro
    public String getDiretor() {
        return diretor;
    }

    public int getAno() {
        return ano;
    }
}