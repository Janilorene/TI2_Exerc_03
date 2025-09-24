package service;

import dao.UsuarioDAO;
import model.Usuario;
import spark.ModelAndView;
import spark.Request;
import spark.Response;
import spark.template.freemarker.FreeMarkerEngine;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UsuarioService {

    private UsuarioDAO usuarioDAO;

    public UsuarioService() {
        this.usuarioDAO = new UsuarioDAO(); // inicializa o DAO
    }

    // Rota: GET /usuario -> lista todos
    public Object getAll(Request request, Response response, FreeMarkerEngine engine) {
        List<Usuario> usuarios = usuarioDAO.getAll();

        Map<String, Object> model = new HashMap<>();
        model.put("usuarios", usuarios);

        return engine.render(new ModelAndView(model, "list.ftl"));
    }

 // Rota: GET /usuario/new -> exibe formulário de cadastro
    public Object form(Request request, Response response, FreeMarkerEngine engine) {
        Map<String, Object> model = new HashMap<>();

        Usuario usuario = new Usuario();
        usuario.setNome("");
        usuario.setEmail("");
        usuario.setSenha("");

        model.put("usuario", usuario);
        return engine.render(new ModelAndView(model, "form.ftl"));
    }



    // Rota: POST /usuario -> insere no banco
    public Object add(Request request, Response response, FreeMarkerEngine engine) {
        String nome = request.queryParams("nome");
        String email = request.queryParams("email");
        String senha = request.queryParams("senha");

        Usuario usuario = new Usuario(nome, email, senha);
        usuarioDAO.insert(usuario);

        response.redirect("/usuario");
        return null;
    }

    // Rota: GET /usuario/:id -> abre formulário para editar
    public Object get(Request request, Response response, FreeMarkerEngine engine) {
        int id = Integer.parseInt(request.params(":id"));
        Usuario usuario = usuarioDAO.get(id);

        if (usuario == null) {
            response.status(404);
            return "Usuário não encontrado";
        }

        Map<String, Object> model = new HashMap<>();
        model.put("usuario", usuario);

        return engine.render(new ModelAndView(model, "form.ftl"));
    }

    // Rota: POST /usuario/update/:id -> atualiza
    public Object update(Request request, Response response, FreeMarkerEngine engine) {
        int id = Integer.parseInt(request.params(":id"));
        Usuario usuario = usuarioDAO.get(id);

        if (usuario != null) {
            usuario.setNome(request.queryParams("nome"));
            usuario.setEmail(request.queryParams("email"));
            usuario.setSenha(request.queryParams("senha"));
            usuarioDAO.update(usuario);
            response.redirect("/usuario");
        } else {
            response.status(404);
            return "Usuário não encontrado";
        }

        return null;
    }

    // Rota: GET /usuario/delete/:id -> remove
    public Object remove(Request request, Response response, FreeMarkerEngine engine) {
        int id = Integer.parseInt(request.params(":id"));
        Usuario usuario = usuarioDAO.get(id);

        if (usuario != null) {
            usuarioDAO.delete(id);
            response.redirect("/usuario");
        } else {
            response.status(404);
            return "Usuário não encontrado";
        }

        return null;
    }
}