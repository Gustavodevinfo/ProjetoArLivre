package controller;

import dao.PontoColetaDAO;
import model.PontoColeta;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coletas")
@CrossOrigin("*")
public class PontoColetaController {

    @GetMapping
    public List<PontoColeta> listar() {
        PontoColetaDAO dao = new PontoColetaDAO();
        return dao.listar();
    }
}