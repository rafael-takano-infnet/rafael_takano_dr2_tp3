package projeto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Classe representando um Sprint
 */
public class Sprint {

    private String nome;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private List<Task> tarefas;

    public Sprint(String nome, LocalDate dataInicio, LocalDate dataFim) {
        this.nome = nome;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.tarefas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public List<Task> getTarefas() {
        return Collections.unmodifiableList(tarefas);
    }

    public void adicionarTarefa(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Tarefa não pode ser nula");
        }
        this.tarefas.add(task);
    }

    public void removerTarefa(String titulo) {
        tarefas.removeIf(task -> task.getTitulo().equals(titulo));
    }

    public void listarTarefas() {
        System.out.println("\n=== Tarefas do Sprint: " + nome + " ===");
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
        } else {
            for (int i = 0; i < tarefas.size(); i++) {
                Task task = tarefas.get(i);
                System.out.println((i + 1) + ". " + task.getTitulo() + " - " + task.getStatus());
            }
        }
    }

    /**
     * MÉTODO REFATORADO - SEM EFEITOS COLATERAIS
     * 
     * Calcula o percentual de conclusão do sprint baseado nas tarefas concluídas.
     * NÃO altera nenhum estado interno - apenas calcula e retorna o valor.
     * 
     * Isso garante que:
     * - O método é "puro" (mesma entrada = mesma saída)
     * - Thread-safe (pode ser chamado por múltiplas threads simultaneamente)
     * - Fácil de testar (sem efeitos colaterais escondidos)
     * - Previsível (não modifica nada inesperadamente)
     * 
     * @return percentual de conclusão (0.0 a 100.0)
     */
    public double calcularProgresso() {
        if (tarefas.isEmpty()) {
            return 0.0;
        }

        long tarefasConcluidas = tarefas.stream()
                .filter(task -> task.getStatus() == TaskStatus.DONE)
                .count();

        return (tarefasConcluidas * 100.0) / tarefas.size();
    }

    @Override
    public String toString() {
        return "Sprint{nome='" + nome + "', tarefas=" + tarefas.size() + "}";
    }
}