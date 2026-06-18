package biblioteca.persistencia;

import biblioteca.modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class UsuarioRepositoryPostgres
        implements UsuarioRepository {

    private final ConexaoFactory conexaoFactory =
            new ConexaoFactory();
    
    
@Override
public void atualizar(Usuario usuario) {

    String sql = "UPDATE usuario SET "
            + "nome = ?, "
            + "telefone = ?, "
            + "email = ?, "
            + "tipo_usuario_codigo = ? "
            + "WHERE cpf = ?";

    try (Connection conexao = conexaoFactory.conectar();
         PreparedStatement stmt = conexao.prepareStatement(sql)) {

        stmt.setString(1, usuario.getNome());
        stmt.setLong(2, Long.parseLong(usuario.getTelefone()));
        stmt.setString(3, usuario.getEmail());
        stmt.setInt(4, usuario.getTipoUsuarioCodigo());
        stmt.setInt(5, usuario.getCpf());

        stmt.executeUpdate();

    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
}


    @Override
    public void inserir(Usuario usuario) {

        String sql =
                "INSERT INTO usuario " +
                "(nome, cpf, telefone, email, tipo_usuario_codigo) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (
                Connection conexao =
                        conexaoFactory.conectar();

                PreparedStatement comando =
                        conexao.prepareStatement(sql)
        ) {

            comando.setString(1, usuario.getNome());
            comando.setInt(2, usuario.getCpf());
            comando.setLong(
            3,
            Long.parseLong(usuario.getTelefone())
            );
            comando.setString(4, usuario.getEmail());
            comando.setInt(5, usuario.getTipoUsuarioCodigo());

            comando.executeUpdate();

            System.out.println(
                    "Usuário inserido com sucesso!");

        } catch (SQLException e) {

            throw new RuntimeException(e);

        }
    }

    @Override
    public List<Usuario> listar() {

        List<Usuario> usuarios =
                new ArrayList<>();

        String sql =
                "SELECT * FROM usuario ORDER BY nome";

        try (
                Connection conexao =
                        conexaoFactory.conectar();

                PreparedStatement comando =
                        conexao.prepareStatement(sql);

                ResultSet rs =
                        comando.executeQuery()
        ) {

            while (rs.next()) {

                Usuario usuario =
                        new Usuario(
                                rs.getString("nome"),
                                rs.getInt("cpf"),
                                rs.getString("telefone"),
                                rs.getString("email"),
                                rs.getInt("tipo_usuario_codigo")
                        );

                usuarios.add(usuario);
            }

        } catch (SQLException e) {

            throw new RuntimeException(e);

        }

        return usuarios;
    }

    @Override
    public boolean existeCpf(int cpf) {

        String sql =
                "SELECT COUNT(*) FROM usuario WHERE cpf = ?";

        try (
                Connection conexao =
                        conexaoFactory.conectar();

                PreparedStatement comando =
                        conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, cpf);

            ResultSet rs =
                    comando.executeQuery();

            rs.next();

            return rs.getInt(1) > 0;

        } catch (SQLException e) {

            throw new RuntimeException(e);

        }
    }
    
    
@Override
public void remover(int cpf) {

    String sql = "DELETE FROM usuario WHERE cpf = ?";

    try (Connection conn = conexaoFactory.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, cpf);
        stmt.executeUpdate();

    } catch (Exception e) {
        throw new RuntimeException(e);
    }
}

    
    
@Override
public List<Usuario> buscar(String termo) {

    List<Usuario> lista = new ArrayList<>();

    String sql = "SELECT * FROM usuario WHERE "
            + "CAST(cpf AS TEXT) LIKE ? OR "
            + "nome ILIKE ? OR "
            + "email ILIKE ?";

    try (Connection conn = conexaoFactory.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        String busca = "%" + termo + "%";

        stmt.setString(1, busca);
        stmt.setString(2, busca);
        stmt.setString(3, busca);

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            lista.add(new Usuario(
                    rs.getString("nome"),
                    rs.getInt("cpf"),
                    rs.getString("telefone"),
                    rs.getString("email"),
                    rs.getInt("tipo_usuario_codigo")
            ));
        }

    } catch (Exception e) {
        throw new RuntimeException(e);
    }

    return lista;
}

}
