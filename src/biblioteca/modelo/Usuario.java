package biblioteca.modelo;

public class Usuario {

    private String nome;
    private int cpf;
    private String telefone;
    private String email;
    private int tipoUsuarioCodigo;

    public Usuario(String nome,
                   int cpf,
                   String telefone,
                   String email,
                   int tipoUsuarioCodigo) {

        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
        this.tipoUsuarioCodigo = tipoUsuarioCodigo;
    }

    public String getNome() {
        return nome;
    }

    public int getCpf() {
        return cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    public int getTipoUsuarioCodigo() {
        return tipoUsuarioCodigo;
    }
}

