package biblioteca.persistencia;

import biblioteca.modelo.Usuario;
import java.util.List;

public interface UsuarioRepository {

    void inserir(Usuario usuario);

    List<Usuario> listar();

    boolean existeCpf(int cpf);

    void remover(int cpf);
    
    List<Usuario> buscar(String termo);
    
    void atualizar(Usuario usuario);
    
}
