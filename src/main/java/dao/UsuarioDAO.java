package dao;

import database.Conexao;
import model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {

    public void cadastrar(Usuario usuario) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "INSERT INTO usuarios (nome, telefone, email, senha) VALUES (?, ?, ?, ?)";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getTelefone());
            stmt.setString(3, usuario.getEmail());
            stmt.setString(4, usuario.getSenha());

            stmt.execute();
            stmt.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public boolean login(String email, String senha) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM usuarios WHERE email = ? AND senha = ?";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, email);
            stmt.setString(2, senha);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;

    }

}