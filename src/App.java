package biblioteca;

import biblioteca.aplicacao.UsuarioService;
import biblioteca.persistencia.UsuarioRepositoryPostgres;
import biblioteca.ui.UsuarioFrame;

public class App {

    public static void main(String[] args) {

        UsuarioService service =
                new UsuarioService(
                        new UsuarioRepositoryPostgres());

        java.awt.EventQueue.invokeLater(() -> {

            new UsuarioFrame(service)
                    .setVisible(true);

        });

    }
    
    

}
