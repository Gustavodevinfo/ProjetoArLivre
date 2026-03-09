package main;

import dao.RelatoDAO;
import model.Relato;

public class TesteRelato {

    public static void main(String[] args) {

        Relato relato = new Relato();

        relato.setRua("Rua das Flores");
        relato.setNumero("120");
        relato.setCep("89200000");
        relato.setPontoReferencia("Próximo ao mercado");
        relato.setImpacto("Lixo acumulado");
        relato.setObservacao("Grande quantidade de entulho");
        relato.setTipoDescarte("Entulho");

        RelatoDAO dao = new RelatoDAO();
        dao.salvar(relato);

        System.out.println("Relato salvo");

    }

}