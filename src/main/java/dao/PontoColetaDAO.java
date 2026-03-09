package dao;

import database.Conexao;
import model.PontoColeta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PontoColetaDAO {

    public List<PontoColeta> listar() {

        List<PontoColeta> pontos = new ArrayList<>();

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM pontos_coleta";

            PreparedStatement stmt = conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                PontoColeta p = new PontoColeta();

                p.setId(rs.getInt("id"));
                p.setEndereco(rs.getString("endereco"));

                pontos.add(p);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return pontos;

    }

}