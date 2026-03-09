package dao;

import database.Conexao;
import model.Noticia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class NoticiaDAO {

    public List<Noticia> listar() {

        List<Noticia> noticias = new ArrayList<>();

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM noticias";

            PreparedStatement stmt = conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Noticia n = new Noticia();

                n.setId(rs.getInt("id"));
                n.setTitulo(rs.getString("titulo"));
                n.setFonte(rs.getString("fonte"));
                n.setDescricao(rs.getString("descricao"));

                noticias.add(n);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return noticias;

    }

}