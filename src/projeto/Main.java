package projeto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Classe Main para testar os exercícios
 */
public class Main {

    public static void main(String[] args) {
        // Descomente o exercício que deseja testar

        // exercicio1();
        // exercicio2();
        // exercicio3();
        exercicio4();
    }

    /**
     * EXERCÍCIO 1 - Imutabilidade da Classe Project
     */
    public static void exercicio1() {
        System.out.println("=== EXERCÍCIO 1: Imutabilidade da Classe Project ===\n");

        Project projeto1 = new Project("Sistema de Vendas", "Sistema para gerenciar vendas online");
        System.out.println("Projeto criado: " + projeto1);
        System.out.println("ID gerado: " + projeto1.getId());

        projeto1.listarSprints();

        System.out.println("\n--- Adicionando Sprints ---");
        Sprint sprint1 = new Sprint("Sprint 1 - Setup inicial", LocalDate.now(), LocalDate.now().plusWeeks(2));
        Sprint sprint2 = new Sprint("Sprint 2 - Cadastro de produtos", LocalDate.now(), LocalDate.now().plusWeeks(2));
        Sprint sprint3 = new Sprint("Sprint 3 - Carrinho de compras", LocalDate.now(), LocalDate.now().plusWeeks(2));

        Project projeto2 = projeto1.adicionarSprint(sprint1);
        System.out.println("Após adicionar Sprint 1:");
        System.out.println("projeto1 tem " + projeto1.getSprints().size() + " sprints (original não mudou)");
        System.out.println("projeto2 tem " + projeto2.getSprints().size() + " sprints (nova instância)");

        Project projeto3 = projeto2.adicionarSprint(sprint2);
        Project projeto4 = projeto3.adicionarSprint(sprint3);

        System.out.println("\nProjeto final com todos os sprints:");
        projeto4.listarSprints();

        System.out.println("\n--- Removendo Sprint 2 ---");
        Project projeto5 = projeto4.removerSprint("Sprint 2 - Cadastro de produtos");

        System.out.println("\nProjeto após remoção:");
        projeto5.listarSprints();

        System.out.println("\nProjeto4 original ainda tem 3 sprints (imutabilidade garantida):");
        projeto4.listarSprints();

        System.out.println("\n--- Testando imutabilidade da lista ---");
        try {
            projeto4.getSprints().add(new Sprint("Sprint Inválido", LocalDate.now(), LocalDate.now()));
            System.out.println("ERRO: Conseguiu modificar a lista!");
        } catch (UnsupportedOperationException e) {
            System.out.println("✓ Lista é imutável - não permite modificações diretas");
        }

        System.out.println("\n=== FIM DO EXERCÍCIO 1 ===");
    }

    /**
     * EXERCÍCIO 2 - Refatoração e Controle de Efeitos Colaterais
     */
    public static void exercicio2() {
        System.out.println("=== EXERCÍCIO 2: Método sem Efeitos Colaterais ===\n");

        Sprint sprint = new Sprint("Sprint 1", LocalDate.now(), LocalDate.now().plusWeeks(2));

        sprint.adicionarTarefa(new Task("Configurar ambiente", TaskStatus.DONE));
        sprint.adicionarTarefa(new Task("Criar banco de dados", TaskStatus.DONE));
        sprint.adicionarTarefa(new Task("Implementar API", TaskStatus.IN_PROGRESS));
        sprint.adicionarTarefa(new Task("Escrever testes", TaskStatus.TODO));
        sprint.adicionarTarefa(new Task("Documentação", TaskStatus.TODO));

        sprint.listarTarefas();

        System.out.println("\n--- Calculando Progresso (sem efeitos colaterais) ---");
        double progresso1 = sprint.calcularProgresso();
        System.out.println("Progresso: " + String.format("%.1f", progresso1) + "%");

        double progresso2 = sprint.calcularProgresso();
        System.out.println("Progresso (2ª chamada): " + String.format("%.1f", progresso2) + "%");

        double progresso3 = sprint.calcularProgresso();
        System.out.println("Progresso (3ª chamada): " + String.format("%.1f", progresso3) + "%");

        System.out.println("\n✓ Método calcularProgresso() é PURO:");
        System.out.println("  - Não altera estado interno");
        System.out.println("  - Sempre retorna o mesmo valor para o mesmo estado");
        System.out.println("  - Thread-safe (pode ser chamado simultaneamente)");

        System.out.println("\n--- Atualizando status de tarefa ---");
        Task tarefaEmProgresso = sprint.getTarefas().stream()
                .filter(t -> t.getStatus() == TaskStatus.IN_PROGRESS)
                .findFirst()
                .orElse(null);

        if (tarefaEmProgresso != null) {
            System.out.println("Concluindo tarefa: " + tarefaEmProgresso.getTitulo());
            tarefaEmProgresso.setStatus(TaskStatus.DONE);
        }

        double novoProgresso = sprint.calcularProgresso();
        System.out.println("Novo progresso: " + String.format("%.1f", novoProgresso) + "%");

        sprint.listarTarefas();

        System.out.println("\n=== FIM DO EXERCÍCIO 2 ===");
    }

    /**
     * EXERCÍCIO 3 - Objetos Menores Imutáveis com Validação
     */
    public static void exercicio3() {
        System.out.println("=== EXERCÍCIO 3: TaskItem Imutável com Validação ===\n");

        System.out.println("--- Criando TaskItem ---");
        TaskItem item1 = new TaskItem("ITEM-001", "Criar endpoint POST /users", 4, 150.0);
        System.out.println("Item original criado: " + item1);

        System.out.println("\n--- Testando Validações ---");
        try {
            new TaskItem("", "Descrição", 5, 100.0);
            System.out.println("ERRO: Deveria ter lançado exceção!");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Validação de código vazio: " + e.getMessage());
        }

        try {
            new TaskItem("ITEM-002", "Descrição", -5, 100.0);
            System.out.println("ERRO: Deveria ter lançado exceção!");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Validação de horas negativas: " + e.getMessage());
        }

        try {
            new TaskItem("ITEM-003", "Descrição", 5, -100.0);
            System.out.println("ERRO: Deveria ter lançado exceção!");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Validação de valor negativo: " + e.getMessage());
        }

        System.out.println("\n--- Demonstrando Imutabilidade ---");
        System.out.println("Item1 ANTES das operações: " + item1);

        TaskItem item2 = item1.atualizarHoras(6);
        System.out.println("\nApós atualizarHoras(6):");
        System.out.println("  item1 (original): " + item1.getHorasEstimadas() + " horas");
        System.out.println("  item2 (novo):     " + item2.getHorasEstimadas() + " horas");

        TaskItem item3 = item2.marcarConcluido();
        System.out.println("\nApós marcarConcluido():");
        System.out.println("  item1 (original): concluído=" + item1.isConcluido());
        System.out.println("  item2 (anterior): concluído=" + item2.isConcluido());
        System.out.println("  item3 (novo):     concluído=" + item3.isConcluido());

        TaskItem item4 = item3.atualizarValorHora(180.0);
        System.out.println("\nApós atualizarValorHora(180.0):");
        System.out.println("  item1 (original): R$" + item1.getValorHora());
        System.out.println("  item4 (novo):     R$" + item4.getValorHora());

        System.out.println("\n--- Histórico de Versões (Auditoria) ---");
        System.out.println("Versão 1: " + item1);
        System.out.println("Versão 2: " + item2);
        System.out.println("Versão 3: " + item3);
        System.out.println("Versão 4: " + item4);

        System.out.println("\n--- Calculando Custos ---");
        System.out.println("Custo item1: R$" + String.format("%.2f", item1.calcularCustoTotal()));
        System.out.println("Custo item2: R$" + String.format("%.2f", item2.calcularCustoTotal()));
        System.out.println("Custo item3: R$" + String.format("%.2f", item3.calcularCustoTotal()));
        System.out.println("Custo item4: R$" + String.format("%.2f", item4.calcularCustoTotal()));

        System.out.println("\n--- Simulando Cenário de Concorrência ---");
        TaskItem itemBase = new TaskItem("ITEM-100", "Item compartilhado", 10, 100.0);

        TaskItem versaoUsuario1 = itemBase.atualizarHoras(8);
        TaskItem versaoUsuario2 = itemBase.atualizarValorHora(120.0);
        TaskItem versaoUsuario3 = itemBase.marcarConcluido();

        System.out.println("Item base:       " + itemBase);
        System.out.println("Versão usuário 1: " + versaoUsuario1);
        System.out.println("Versão usuário 2: " + versaoUsuario2);
        System.out.println("Versão usuário 3: " + versaoUsuario3);
        System.out.println("\n✓ Cada usuário tem sua própria versão - sem conflitos!");

        System.out.println("\n=== FIM DO EXERCÍCIO 3 ===");
    }

    /**
     * EXERCÍCIO 4 - Escolha de Tipos de Dados e Clareza na Modelagem
     */
    public static void exercicio4() {
        System.out.println("=== EXERCÍCIO 4: Escolha Adequada de Tipos de Dados ===\n");

        System.out.println("--- Criando TimeEntry com tipos adequados ---");

        LocalDateTime inicio1 = LocalDateTime.of(2024, 12, 5, 9, 0);
        LocalDateTime fim1 = LocalDateTime.of(2024, 12, 5, 13, 30);
        BigDecimal valor1 = new BigDecimal("150.00");

        TimeEntry entry1 = new TimeEntry(
                inicio1,
                fim1,
                valor1,
                "Implementação da API de autenticação",
                "João Silva");

        System.out.println("Entry 1 criado:");
        System.out.println(entry1);
        System.out.println("  UUID gerado: " + entry1.getId());
        System.out.println("  Duração: " + entry1.getDuracao());
        System.out.println("  Duração em horas: " + String.format("%.2f", entry1.getDuracaoEmHoras()));

        System.out.println("\n--- Demonstrando precisão do BigDecimal ---");

        LocalDateTime inicio2 = LocalDateTime.of(2024, 12, 5, 14, 0);
        LocalDateTime fim2 = LocalDateTime.of(2024, 12, 5, 16, 20);
        BigDecimal valor2 = new BigDecimal("175.50");

        TimeEntry entry2 = new TimeEntry(
                inicio2,
                fim2,
                valor2,
                "Code review e ajustes de bugs",
                "Maria Santos");

        System.out.println("Entry 2:");
        System.out.println(entry2);
        System.out.println("  Valor calculado com precisão: R$" + entry2.getValorTotal());

        System.out.println("\n--- Por que BigDecimal? ---");
        double duracaoDouble = entry2.getDuracaoEmHoras();
        double valorDouble = 175.50;
        double totalDouble = duracaoDouble * valorDouble;

        System.out.println("Cálculo com double: " + duracaoDouble + " * " + valorDouble + " = " + totalDouble);
        System.out.println("Cálculo com BigDecimal: " + entry2.getDuracaoEmHoras() + " * " + entry2.getValorHora()
                + " = " + entry2.getValorTotal());
        System.out.println("✓ BigDecimal garante precisão exata em valores monetários!");

        System.out.println("\n--- Testando Validações ---");

        try {
            LocalDateTime inicioInvalido = LocalDateTime.of(2024, 12, 5, 18, 0);
            LocalDateTime fimInvalido = LocalDateTime.of(2024, 12, 5, 16, 0);
            new TimeEntry(inicioInvalido, fimInvalido, valor1, "Teste", "João");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Validação de data fim antes de início: " + e.getMessage());
        }

        try {
            new TimeEntry(inicio1, fim1, new BigDecimal("-100"), "Teste", "João");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Validação de valor negativo: " + e.getMessage());
        }

        System.out.println("\n--- Demonstrando Type Safety com Enum ---");
        System.out.println("Status inicial: " + entry1.getStatus());

        TimeEntry entry1Submitted = entry1.atualizarStatus(TimeEntryStatus.SUBMITTED);
        System.out.println("Após submeter: " + entry1Submitted.getStatus());

        TimeEntry entry1Approved = entry1Submitted.atualizarStatus(TimeEntryStatus.APPROVED);
        System.out.println("Após aprovar: " + entry1Approved.getStatus());

        System.out.println("\n✓ Enum garante apenas valores válidos (DRAFT, SUBMITTED, APPROVED, REJECTED)");
        System.out.println("✓ Impossível ter erros como 'APROVED' ou 'approved' ou valores inválidos");

        System.out.println("\n--- Demonstrando Duration ---");
        System.out.println("Duration do entry1: " + entry1.getDuracao());
        System.out.println("  Em minutos: " + entry1.getDuracao().toMinutes());
        System.out.println("  Em segundos: " + entry1.getDuracao().toSeconds());
        System.out.println("  Em horas: " + String.format("%.2f", entry1.getDuracaoEmHoras()));
        System.out.println("✓ Duration oferece métodos claros, melhor que armazenar int/long");

        System.out.println("\n--- Relatório de Registros ---");
        TimeEntry[] entries = { entry1, entry2, entry1Approved };
        BigDecimal totalGeral = BigDecimal.ZERO;

        for (int i = 0; i < entries.length; i++) {
            System.out.println("\n" + (i + 1) + ". " + entries[i].getDescricao());
            System.out.println("   Responsável: " + entries[i].getResponsavel());
            System.out.println("   Duração: " + String.format("%.2f", entries[i].getDuracaoEmHoras()) + "h");
            System.out.println("   Valor: R$" + entries[i].getValorTotal());
            System.out.println("   Status: " + entries[i].getStatus());

            totalGeral = totalGeral.add(entries[i].getValorTotal());
        }

        System.out.println("\nTotal geral: R$" + totalGeral);
        System.out.println("✓ BigDecimal permite soma precisa de valores monetários");

        System.out.println("\n=== FIM DO EXERCÍCIO 4 ===");
    }
}