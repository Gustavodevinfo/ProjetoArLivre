package controller;

import dao.UsuarioDAO;
import model.Usuario;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/cadastro")
@CrossOrigin("*")
public class CadastroController {

    @PostMapping
    public Map<String, Object> cadastrar(@RequestBody Usuario usuario) {

        UsuarioDAO dao = new UsuarioDAO();
        dao.cadastrar(usuario);

        Map<String, Object> resposta = new HashMap<>();
        resposta.put("success", true);
        resposta.put("message", "Usuário cadastrado com sucesso");

        return resposta;
    }
}