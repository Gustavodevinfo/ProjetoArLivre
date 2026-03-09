package main;

import dao.TutorialDAO;
import model.Tutorial;

import java.util.List;

public class TesteTutoriais {

    public static void main(String[] args) {

        TutorialDAO dao = new TutorialDAO();

        List<Tutorial> tutoriais = dao.listar();

        for (Tutorial t : tutoriais) {

            System.out.println(t.getLink());

        }

    }

}