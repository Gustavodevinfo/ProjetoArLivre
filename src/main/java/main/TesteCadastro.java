package main;

import dao.UsuarioDAO;
import model.Usuario;

public class TesteCadastro {

    public static void main(String[] args) {

        Usuario usuario = new Usuario();

        usuario.setNome("Joao");
        usuario.setTelefone("11999999999");
        usuario.setEmail("joao@email.com");
        usuario.setSenha("123456");

        UsuarioDAO dao = new UsuarioDAO();
        dao.cadastrar(usuario);

        System.out.println("Usuario cadastrado");

    }

}