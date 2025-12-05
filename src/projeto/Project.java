package projeto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * Classe imutável que representa um Projeto no sistema de gestão ágil.
 * Todos os atributos são final e não existem setters.
 * Operações que "modificam" o projeto retornam uma nova instância.
 */
public class Project {

    private final String id;
    private final String nome;
    private final String descricao;
    private final List<Sprint> sprints;

    /**
     * Construtor principal - ID gerado automaticamente
     */
    public Project(String nome, String descricao) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.descricao = descricao;
        this.sprints = new ArrayList<>();
    }

    /**
     * Construtor privado usado internamente para criar novas instâncias
     */
    private Project(String id, String nome, String descricao, List<Sprint> sprints) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.sprints = new ArrayList<>(sprints);
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    /**
     * Retorna uma cópia imutável da lista de sprints
     */
    public List<Sprint> getSprints() {
        return Collections.unmodifiableList(sprints);
    }

    /**
     * Adiciona um sprint ao projeto.
     * Retorna uma NOVA instância de Project com o sprint adicionado.
     */
    public Project adicionarSprint(Sprint sprint) {
        if (sprint == null) {
            throw new IllegalArgumentException("Sprint não pode ser nulo");
        }

        List<Sprint> novosSprints = new ArrayList<>(this.sprints);
        novosSprints.add(sprint);

        return new Project(this.id, this.nome, this.descricao, novosSprints);
    }

    /**
     * Remove um sprint do projeto pelo nome.
     * Retorna uma NOVA instância de Project sem o sprint removido.
     */
    public Project removerSprint(String nomeSprint) {
        if (nomeSprint == null || nomeSprint.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do sprint não pode ser vazio");
        }

        List<Sprint> novosSprints = new ArrayList<>();
        for (Sprint sprint : this.sprints) {
            if (!sprint.getNome().equals(nomeSprint)) {
                novosSprints.add(sprint);
            }
        }

        return new Project(this.id, this.nome, this.descricao, novosSprints);
    }

    /**
     * Lista todos os sprints do projeto (imprime no console)
     */
    public void listarSprints() {
        System.out.println("\n=== Sprints do Projeto: " + nome + " ===");
        if (sprints.isEmpty()) {
            System.out.println("Nenhum sprint cadastrado.");
        } else {
            for (int i = 0; i < sprints.size(); i++) {
                System.out.println((i + 1) + ". " + sprints.get(i).getNome());
            }
        }
    }

    @Override
    public String toString() {
        return "Project{" +
                "id='" + id + '\'' +
                ", nome='" + nome + '\'' +
                ", descricao='" + descricao + '\'' +
                ", sprints=" + sprints.size() +
                '}';
    }
}