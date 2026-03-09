package controller;

import dao.UsuarioDAO;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/login")
@CrossOrigin("*")
public class LoginController {

    @PostMapping
    public Map<String, Object> login(@RequestBody Map<String, String> body) {

        String email = body.get("email");
        String senha = body.get("senha");

        UsuarioDAO dao = new UsuarioDAO();
        boolean sucesso = dao.login(email, senha);

        Map<String, Object> resposta = new HashMap<>();
        resposta.put("success", sucesso);
        resposta.put("message", sucesso ? "Login realizado com sucesso" : "Email ou senha inválidos");

        return resposta;
    }
}