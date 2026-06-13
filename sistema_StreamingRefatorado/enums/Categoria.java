// enums/Categoria.java
package sistema_StreamingRefatorado.enums;

public enum Categoria {
    ACAO, COMEDIA, DRAMA, SUSPENSE, FICCAO;
    
    public String getNome() {
        return this.toString();
    }
}