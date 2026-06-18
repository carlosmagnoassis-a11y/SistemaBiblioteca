/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoFactory {

    private static final String URL =
        "jdbc:postgresql://pg-471d29b-carlosmagnoassis.b.aivencloud.com:21855/Biblioteca2?sslmode=require";

    private static final String USUARIO =
        "avnadmin";

    private static final String SENHA =
        " ";

    static Connection getConnection() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public Connection conectar() {

        try {

            Class.forName("org.postgresql.Driver");

            return DriverManager.getConnection(
                    URL,
                    USUARIO,
                    SENHA);

        } catch (ClassNotFoundException e) {

            throw new RuntimeException(
                    "Driver PostgreSQL não encontrado",
                    e);

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Erro ao conectar ao banco",
                    e);

        }
    }
}