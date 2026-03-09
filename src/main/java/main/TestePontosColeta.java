package main;

import dao.PontoColetaDAO;
import model.PontoColeta;

import java.util.List;

public class TestePontosColeta {

    public static void main(String[] args) {

        PontoColetaDAO dao = new PontoColetaDAO();

        List<PontoColeta> pontos = dao.listar();

        for (PontoColeta p : pontos) {

            System.out.println(p.getEndereco());

        }

    }

}