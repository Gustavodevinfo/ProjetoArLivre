package main;

import dao.SugestaoNoticiaDAO;
import model.SugestaoNoticia;

public class TesteNoticia {

    public static void main(String[] args) {

        SugestaoNoticia noticia = new SugestaoNoticia();

        noticia.setTitulo("Mutirão de limpeza na cidade");
        noticia.setFonte("Portal Ambiental");
        noticia.setDescricao("Moradores organizam ação para limpeza de áreas públicas.");

        SugestaoNoticiaDAO dao = new SugestaoNoticiaDAO();
        dao.salvar(noticia);

        System.out.println("Sugestão enviada");

    }

}
