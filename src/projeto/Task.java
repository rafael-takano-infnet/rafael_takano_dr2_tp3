package projeto;

/**
 * Classe simples representando uma Tarefa
 */
public class Task {

    private String titulo;
    private TaskStatus status;

    public Task(String titulo, TaskStatus status) {
        this.titulo = titulo;
        this.status = status;
    }

    public String getTitulo() {
        return titulo;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Task{titulo='" + titulo + "', status=" + status + "}";
    }
}