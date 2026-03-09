package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {

    public static Connection conectar() {

        try {

            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ar_livre?useSSL=false&serverTimezone=UTC",
                    "root",
                    "123456"
            );

            return conn;

        } catch (Exception e) {

            e.printStackTrace();
            return null;

        }

    }

}