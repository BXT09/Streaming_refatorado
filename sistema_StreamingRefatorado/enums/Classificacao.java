// enums/Classificacao.java
package sistema_StreamingRefatorado.enums;

public enum Classificacao {
    LIVRE, DEZ_ANOS, DOZE_ANOS, QUATORZE_ANOS, DEZOITO_ANOS;
    
    public String getDescricao() {
        switch(this) {
            case LIVRE: return "Livre";
            case DEZ_ANOS: return "10 anos";
            case DOZE_ANOS: return "12 anos";
            case QUATORZE_ANOS: return "14 anos";
            case DEZOITO_ANOS: return "18 anos";
            default: return "";
        }
    }
}