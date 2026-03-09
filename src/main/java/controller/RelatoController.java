package controller;

import dao.RelatoDAO;
import model.Relato;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/relatos")
@CrossOrigin("*")
public class RelatoController {

    @PostMapping
    public Map<String, Object> salvar(@RequestBody Relato relato) {

        RelatoDAO dao = new RelatoDAO();
        dao.salvar(relato);

        Map<String, Object> resposta = new HashMap<>();
        resposta.put("success", true);
        resposta.put("message", "Relato enviado com sucesso");

        return resposta;
    }
}