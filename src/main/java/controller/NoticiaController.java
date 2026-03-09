package controller;

import dao.NoticiaDAO;
import dao.SugestaoNoticiaDAO;
import model.Noticia;
import model.SugestaoNoticia;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/noticias")
@CrossOrigin("*")
public class NoticiaController {

    @GetMapping
    public List<Noticia> listarNoticias() {
        NoticiaDAO dao = new NoticiaDAO();
        return dao.listar();
    }

    @PostMapping("/sugestao")
    public Map<String, Object> sugerirNoticia(@RequestBody SugestaoNoticia noticia) {
        SugestaoNoticiaDAO dao = new SugestaoNoticiaDAO();
        dao.salvar(noticia);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Sugestão enviada com sucesso");

        return response;
    }
}