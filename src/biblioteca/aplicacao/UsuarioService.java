
package biblioteca.aplicacao;

import biblioteca.modelo.Usuario;
import biblioteca.persistencia.UsuarioRepository;
import biblioteca.persistencia.UsuarioRepositoryPostgres;

import java.util.List;

public class UsuarioService {

    private final UsuarioRepository repository;

    // ✅ Construtor principal (injeção)
    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    // ✅ Construtor padrão (usa o Postgres)
    public UsuarioService() {
        this.repository = new UsuarioRepositoryPostgres();
    }

    // ✅ Inserir usuário
    public void inserir(
            String nome,
            String cpf,
            String telefone,
            String email,
            String tipoUsuario) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome obrigatório");
        }

        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("CPF obrigatório");
        }

        int cpfConvertido;

        try {
            cpfConvertido = Integer.parseInt(cpf);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("CPF inválido");
        }

        if (repository.existeCpf(cpfConvertido)) {
            throw new IllegalArgumentException("CPF já cadastrado");
        }

        int tipo;

        try {
            tipo = Integer.parseInt(tipoUsuario);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Tipo de usuário inválido");
        }

        Usuario usuario = new Usuario(
                nome,
                cpfConvertido,
                telefone,
                email,
                tipo
        );

        repository.inserir(usuario);
    }

    // ✅ Listar usuários
    public List<Usuario> listar() {
        return repository.listar();
    }
    
    
public void excluir(int cpf) {
    repository.remover(cpf);
}

public List<Usuario> buscar(String termo) {
    return repository.buscar(termo);
}

public void atualizar(
        String nome,
        String cpf,
        String telefone,
        String email,
        String tipoUsuario) {

    int cpfConvertido = Integer.parseInt(cpf);

    Usuario usuario = new Usuario(
            nome,
            cpfConvertido,
            telefone,
            email,
            Integer.parseInt(tipoUsuario)
    );

    repository.atualizar(usuario);
}


}
