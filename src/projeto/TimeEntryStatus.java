package projeto;

/**
 * Enum representando os possíveis status de um registro de horas.
 * 
 * Justificativa: Usar enum ao invés de String garante:
 * - Type safety (apenas valores válidos podem ser atribuídos)
 * - Autocomplete na IDE
 * - Evita erros de digitação ("SUBMMITED" vs "SUBMITTED")
 * - Facilita refatoração
 */
public enum TimeEntryStatus {
    DRAFT,
    SUBMITTED,
    APPROVED,
    REJECTED
}