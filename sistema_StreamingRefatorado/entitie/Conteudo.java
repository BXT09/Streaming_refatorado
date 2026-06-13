// Conteudo.java
package sistema_StreamingRefatorado.entitie;

// IMPORTANTE: Ajuste o caminho dos enums se eles estiverem em subpastas, ex: sistema_StreamingRefatorado.enums.Categoria;
import sistema_StreamingRefatorado.enums.Categoria;
import sistema_StreamingRefatorado.enums.Classificacao;

public abstract class Conteudo {
    // 1. Modificados para private (Encapsulamento)
    private String id;
    private String titulo;
    private int duracao;
    private Categoria categoria;
    private Classificacao classificacao;

    // Construtor
    public Conteudo(String id, String titulo, int duracao, Categoria categoria, Classificacao classificacao) {
        this.id = id;
        this.titulo = titulo;
        this.duracao = duracao;
        this.categoria = categoria;
        this.classificacao = classificacao;
    }

    // Métodos abstratos
    public abstract void reproduzir();
    public abstract String getTipo();

    // Getters e Setters (Essenciais se os atributos forem private)
    public String getId() {
        return id;
    }

    public String getTitulo() {
        // Exemplo de boa prática: proteção contra String nula
        return titulo != null ? titulo : "Título Indisponível";
    }

    public int getDuracao() {
        return duracao;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public Classificacao getClassificacao() {
        return classificacao;
    }
}