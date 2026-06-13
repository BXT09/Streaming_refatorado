// StreamingApp.java
package sistema_StreamingRefatorado.Application;

// CORREÇÃO: Ajustados os caminhos dos pacotes de acordo com a hierarquia do projeto
import sistema_StreamingRefatorado.entitie.Conteudo;
// Se Filme e Serie estiverem na mesma pasta de Conteudo, mude para .entitie.Filme;
import sistema_StreamingRefatorado.entitie.Filme;
import sistema_StreamingRefatorado.entitie.Serie;
import sistema_StreamingRefatorado.enums.Categoria;
import sistema_StreamingRefatorado.enums.Classificacao;

import java.util.HashMap;
import java.util.Scanner;

public final class StreamingApp {
    private HashMap<String, Conteudo> catalogo;
    private Scanner scanner;

    public StreamingApp() {
        catalogo = new HashMap<>();
        scanner = new Scanner(System.in);
        inicializarCatalogo();
    }

    private void inicializarCatalogo() {
        // Inicialização correta usando os Enums e classes filhas
        catalogo.put("F001", new Filme("F001", "Inception", 148, Categoria.ACAO,
                Classificacao.QUATORZE_ANOS, "Nolan", 2010));
        catalogo.put("S001", new Serie("S001", "Stranger Things", 60, Categoria.FICCAO,
                Classificacao.QUATORZE_ANOS, 4, 34));
    }

    public static void main(String[] args) {
        StreamingApp app = new StreamingApp();
        app.executar();
    }

    public void ejecutar() { // Se preferir manter o padrão em português, pode renomear para executar()
        int opcao = -1;
        do {
            try {
                System.out.println("\n--- STREAMING ---");
                System.out.println("1 - Ver Catálogo");
                System.out.println("2 - Assistir");
                System.out.println("3 - Buscar Conteúdo");
                System.out.println("0 - Sair");
                System.out.print("Opção: ");

                // CORREÇÃO: Proteção caso o usuário digite uma letra em vez de número
                opcao = Integer.parseInt(scanner.nextLine());

                switch(opcao) {
                    case 1: verCatalogo(); break;
                    case 2: assistir(); break;
                    case 3: buscar(); break;
                    case 0: System.out.println("Saindo do sistema..."); break;
                    default: System.out.println("Opção inválida!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Por favor, digite apenas números.");
                opcao = -1; // Mantém o loop ativo
            }
        } while(opcao != 0);
    }

    private void verCatalogo() {
        System.out.println("\n--- CATÁLOGO ---");
        if (catalogo.isEmpty()) {
            System.out.println("O catálogo está vazio.");
            return;
        }
        for(Conteudo c : catalogo.values()) {
            System.out.println(c.getId() + " - " + c.getTitulo() + " (" + c.getTipo() + ")");
        }
    }

    private void assistir() {
        try {
            System.out.print("Digite o ID do conteúdo: ");
            String id = scanner.nextLine();
            Conteudo conteudo = catalogo.get(id);
            if(conteudo == null) throw new Exception("Conteúdo não encontrado!");
            conteudo.reproduzir();
        } catch(Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void buscar() {
        System.out.print("Digite o título: ");
        String busca = scanner.nextLine();
        boolean encontrado = false;
        for(Conteudo c : catalogo.values()) {
            // .contains() com toLowerCase() garante uma busca case-insensitive eficiente
            if(c.getTitulo().toLowerCase().contains(busca.toLowerCase())) {
                System.out.println("Encontrado: " + c.getTitulo() + " (" + c.getTipo() + ")");
                encontrado = true;
            }
        }
        if(!encontrado) System.out.println("Nenhum conteúdo encontrado com esse termo.");
    }
}