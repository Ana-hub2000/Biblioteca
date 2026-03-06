package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {

    public static Connection conectar() {
        Connection conn = null;

        try {
            String url = "jdbc:postgresql://localhost:5432/biblioteca";
            String usuario = "postgres";
            String senha = "1234"; // sua senha do PostgreSQL

            conn = DriverManager.getConnection(url, usuario, senha);
            System.out.println("Conectado!");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return conn;
    }
}