package main;

import database.Conexao;
import java.sql.Connection;

public class Teste {

    public static void main(String[] args) {

        Connection conn = Conexao.conectar();

        if (conn != null) {
            System.out.println("Conectado com sucesso");
        } else {
            System.out.println("Erro na conexão");
        }

    }

}