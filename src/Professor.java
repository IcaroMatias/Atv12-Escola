public class Professor {
    private int id;
    private String nome;
    private String email;
    private String senha;
    private String disciplina;


    public Professor(String nome, String email, String senha, String disciplina) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.disciplina = disciplina;
    }

    public Professor(int id, String nome, String email, String senha, String disciplina) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.disciplina = disciplina;

    }

    // GETTERS
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getSenha() { return senha; }
    public String getDisciplina() { return disciplina; }

    // SETTERS
    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setEmail(String email) { this.email = email; }
    public void setSenha(String senha) { this.senha = senha; }
    public void setDisciplina(String disciplina) { this.disciplina = disciplina; }
}
