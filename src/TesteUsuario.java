import biblioteca.modelo.Usuario;
import biblioteca.persistencia.UsuarioRepositoryPostgres;

public class TesteUsuario {

    public static void main(String[] args) {

        UsuarioRepositoryPostgres repo =
                new UsuarioRepositoryPostgres();

        repo.listar().forEach(usuario -> {

            System.out.println(
                    usuario.getCpf()
                    + " - "
                    + usuario.getNome()
                    + " - "
                    + usuario.getEmail());

        });

    }
}