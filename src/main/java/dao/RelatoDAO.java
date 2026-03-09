package dao;

import database.Conexao;
import model.Relato;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class RelatoDAO {

    public void salvar(Relato relato) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "INSERT INTO relatos (rua, numero, cep, ponto_referencia, impacto, observacao, tipo_descarte) VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, relato.getRua());
            stmt.setString(2, relato.getNumero());
            stmt.setString(3, relato.getCep());
            stmt.setString(4, relato.getPontoReferencia());
            stmt.setString(5, relato.getImpacto());
            stmt.setString(6, relato.getObservacao());
            stmt.setString(7, relato.getTipoDescarte());

            stmt.execute();
            stmt.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}