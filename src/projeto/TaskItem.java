package projeto;

/**
 * Classe imutável que representa um item de trabalho dentro de uma tarefa.
 * Todos os atributos são final e validados no construtor.
 * Métodos de "atualização" retornam novas instâncias.
 */
public class TaskItem {

    private final String codigo;
    private final String descricao;
    private final int horasEstimadas;
    private final double valorHora;
    private final boolean concluido;

    /**
     * Construtor com validações
     */
    public TaskItem(String codigo, String descricao, int horasEstimadas, double valorHora) {

        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("Código não pode ser vazio");
        }
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("Descrição não pode ser vazia");
        }
        if (horasEstimadas < 0) {
            throw new IllegalArgumentException("Horas estimadas não podem ser negativas");
        }
        if (valorHora < 0) {
            throw new IllegalArgumentException("Valor hora não pode ser negativo");
        }

        this.codigo = codigo;
        this.descricao = descricao;
        this.horasEstimadas = horasEstimadas;
        this.valorHora = valorHora;
        this.concluido = false;
    }

    /**
     * Construtor privado completo (usado internamente para criar novas instâncias)
     */
    private TaskItem(String codigo, String descricao, int horasEstimadas, double valorHora, boolean concluido) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.horasEstimadas = horasEstimadas;
        this.valorHora = valorHora;
        this.concluido = concluido;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getHorasEstimadas() {
        return horasEstimadas;
    }

    public double getValorHora() {
        return valorHora;
    }

    public boolean isConcluido() {
        return concluido;
    }

    /**
     * Retorna um NOVO TaskItem com horas atualizadas
     */
    public TaskItem atualizarHoras(int novasHoras) {
        if (novasHoras < 0) {
            throw new IllegalArgumentException("Horas estimadas não podem ser negativas");
        }
        return new TaskItem(this.codigo, this.descricao, novasHoras, this.valorHora, this.concluido);
    }

    /**
     * Retorna um NOVO TaskItem marcado como concluído
     */
    public TaskItem marcarConcluido() {
        return new TaskItem(this.codigo, this.descricao, this.horasEstimadas, this.valorHora, true);
    }

    /**
     * Retorna um NOVO TaskItem marcado como não concluído
     */
    public TaskItem marcarPendente() {
        return new TaskItem(this.codigo, this.descricao, this.horasEstimadas, this.valorHora, false);
    }

    /**
     * Retorna um NOVO TaskItem com valor hora atualizado
     */
    public TaskItem atualizarValorHora(double novoValor) {
        if (novoValor < 0) {
            throw new IllegalArgumentException("Valor hora não pode ser negativo");
        }
        return new TaskItem(this.codigo, this.descricao, this.horasEstimadas, novoValor, this.concluido);
    }

    /**
     * Método PURO - apenas calcula e retorna o custo total
     * Não altera nenhum estado
     */
    public double calcularCustoTotal() {
        return horasEstimadas * valorHora;
    }

    @Override
    public String toString() {
        return String.format(
                "TaskItem{codigo='%s', descricao='%s', horas=%d, valorHora=R$%.2f, custo=R$%.2f, concluido=%s}",
                codigo, descricao, horasEstimadas, valorHora, calcularCustoTotal(), concluido);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        TaskItem taskItem = (TaskItem) o;
        return codigo.equals(taskItem.codigo);
    }

    @Override
    public int hashCode() {
        return codigo.hashCode();
    }
}