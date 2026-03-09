package controller;

import dao.TutorialDAO;
import model.Tutorial;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tutoriais")
@CrossOrigin("*")
public class TutorialController {

    @GetMapping
    public List<Tutorial> listar() {
        TutorialDAO dao = new TutorialDAO();
        return dao.listar();
    }
}