package main;

import dao.NoticiaDAO;
import model.Noticia;

import java.util.List;

public class TesteNoticias {

    public static void main(String[] args) {

        NoticiaDAO dao = new NoticiaDAO();

        List<Noticia> noticias = dao.listar();

        for (Noticia n : noticias) {

            System.out.println(n.getTitulo());
            System.out.println(n.getFonte());
            System.out.println(n.getDescricao());
            System.out.println("-----------");

        }

    }

}