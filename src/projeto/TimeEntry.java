package projeto;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * Classe que representa um registro de horas trabalhadas.
 * Demonstra a escolha adequada de tipos de dados para clareza e precisão.
 */
public class TimeEntry {

    /**
     * TIPO: UUID
     * JUSTIFICATIVA: Identificador único universal, mais robusto que String
     * simples,
     * evita colisões, padrão amplamente aceito para IDs distribuídos
     */
    private final UUID id;

    /**
     * TIPO: LocalDateTime
     * JUSTIFICATIVA: Tipo específico do Java 8+ para data/hora, imutável,
     * rico em funcionalidades, evita confusão entre data e timestamp numérico
     */
    private final LocalDateTime dataHoraInicio;
    private final LocalDateTime dataHoraFim;

    /**
     * TIPO: Duration
     * JUSTIFICATIVA: Tipo específico para representar intervalos de tempo,
     * evita usar int/long (que seria em segundos? minutos?),
     * semântica clara e métodos úteis para manipulação
     */
    private final Duration duracao;

    /**
     * TIPO: BigDecimal
     * JUSTIFICATIVA: Precisão decimal exata para valores monetários.
     * float/double têm problemas de arredondamento (ex: 0.1 + 0.2 != 0.3),
     * BigDecimal garante cálculos financeiros precisos e confiáveis
     */
    private final BigDecimal valorHora;
    private final BigDecimal valorTotal;

    /**
     * TIPO: String
     * JUSTIFICATIVA: Texto livre, variável em tamanho, adequado para descrições
     */
    private final String descricao;

    /**
     * TIPO: String (simplificado - poderia ser User)
     * JUSTIFICATIVA: Para este exercício, String é suficiente para nome do
     * responsável
     */
    private final String responsavel;

    /**
     * TIPO: TimeEntryStatus (enum)
     * JUSTIFICATIVA: Conjunto fixo de valores possíveis, type-safe,
     * evita erros de digitação e valores inválidos
     */
    private final TimeEntryStatus status;

    /**
     * Construtor principal
     */
    public TimeEntry(LocalDateTime dataHoraInicio, LocalDateTime dataHoraFim,
            BigDecimal valorHora, String descricao, String responsavel) {

        if (dataHoraInicio == null || dataHoraFim == null) {
            throw new IllegalArgumentException("Datas não podem ser nulas");
        }
        if (dataHoraFim.isBefore(dataHoraInicio)) {
            throw new IllegalArgumentException("Data fim deve ser posterior à data início");
        }
        if (valorHora == null || valorHora.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor hora deve ser positivo");
        }
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("Descrição não pode ser vazia");
        }
        if (responsavel == null || responsavel.trim().isEmpty()) {
            throw new IllegalArgumentException("Responsável não pode ser vazio");
        }

        this.id = UUID.randomUUID();
        this.dataHoraInicio = dataHoraInicio;
        this.dataHoraFim = dataHoraFim;
        this.duracao = Duration.between(dataHoraInicio, dataHoraFim);
        this.valorHora = valorHora;
        this.valorTotal = calcularValorTotal();
        this.descricao = descricao;
        this.responsavel = responsavel;
        this.status = TimeEntryStatus.DRAFT;
    }

    /**
     * Construtor privado completo (para criar novas instâncias com status
     * diferente)
     */
    private TimeEntry(UUID id, LocalDateTime dataHoraInicio, LocalDateTime dataHoraFim,
            Duration duracao, BigDecimal valorHora, BigDecimal valorTotal,
            String descricao, String responsavel, TimeEntryStatus status) {
        this.id = id;
        this.dataHoraInicio = dataHoraInicio;
        this.dataHoraFim = dataHoraFim;
        this.duracao = duracao;
        this.valorHora = valorHora;
        this.valorTotal = valorTotal;
        this.descricao = descricao;
        this.responsavel = responsavel;
        this.status = status;
    }

    /**
     * Calcula valor total baseado na duração e valor por hora.
     * Demonstra o uso de BigDecimal para cálculos financeiros precisos.
     */
    private BigDecimal calcularValorTotal() {

        double horasTrabalhadas = duracao.toMinutes() / 60.0;

        BigDecimal horas = BigDecimal.valueOf(horasTrabalhadas);
        return valorHora.multiply(horas).setScale(2, RoundingMode.HALF_UP);
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getDataHoraInicio() {
        return dataHoraInicio;
    }

    public LocalDateTime getDataHoraFim() {
        return dataHoraFim;
    }

    public Duration getDuracao() {
        return duracao;
    }

    /**
     * Retorna duração em horas decimais para facilitar exibição
     */
    public double getDuracaoEmHoras() {
        return duracao.toMinutes() / 60.0;
    }

    public BigDecimal getValorHora() {
        return valorHora;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public TimeEntryStatus getStatus() {
        return status;
    }

    /**
     * Retorna novo TimeEntry com status atualizado
     */
    public TimeEntry atualizarStatus(TimeEntryStatus novoStatus) {
        if (novoStatus == null) {
            throw new IllegalArgumentException("Status não pode ser nulo");
        }
        return new TimeEntry(this.id, this.dataHoraInicio, this.dataHoraFim,
                this.duracao, this.valorHora, this.valorTotal,
                this.descricao, this.responsavel, novoStatus);
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format(
                "TimeEntry{id=%s, responsavel='%s', inicio=%s, fim=%s, duracao=%.2fh, valorHora=R$%s, valorTotal=R$%s, status=%s, descricao='%s'}",
                id.toString().substring(0, 8) + "...",
                responsavel,
                dataHoraInicio.format(formatter),
                dataHoraFim.format(formatter),
                getDuracaoEmHoras(),
                valorHora,
                valorTotal,
                status,
                descricao);
    }
}