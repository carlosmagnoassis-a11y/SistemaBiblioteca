import biblioteca.persistencia.ConexaoFactory;
import java.sql.Connection;

public class TesteConexao {

    public static void main(String[] args) {

        try {

            Connection conexao =
                    new ConexaoFactory().conectar();

            System.out.println(
                    "Conectado com sucesso!");

            conexao.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }
}
