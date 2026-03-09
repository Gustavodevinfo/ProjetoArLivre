package dao;

import database.Conexao;
import model.Tutorial;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TutorialDAO {

    public List<Tutorial> listar() {

        List<Tutorial> tutoriais = new ArrayList<>();

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM tutoriais";

            PreparedStatement stmt = conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Tutorial t = new Tutorial();

                t.setId(rs.getInt("id"));
                t.setLink(rs.getString("link"));

                tutoriais.add(t);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return tutoriais;

    }

}