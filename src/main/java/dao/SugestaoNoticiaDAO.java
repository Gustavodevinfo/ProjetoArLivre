package dao;

import database.Conexao;
import model.SugestaoNoticia;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class SugestaoNoticiaDAO {

    public void salvar(SugestaoNoticia noticia) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "INSERT INTO sugestoes_noticias (titulo, fonte, descricao) VALUES (?, ?, ?)";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, noticia.getTitulo());
            stmt.setString(2, noticia.getFonte());
            stmt.setString(3, noticia.getDescricao());

            stmt.execute();
            stmt.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}