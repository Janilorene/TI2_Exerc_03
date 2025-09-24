package app;

import static spark.Spark.*;

import service.UsuarioService;
import spark.template.freemarker.FreeMarkerEngine;
import freemarker.template.Configuration;

public class Aplicacao {

    private static UsuarioService usuarioService = new UsuarioService();

    public static void main(String[] args) {
        port(7070);

        // Configuração do FreeMarker
        Configuration freeMarkerConfig = new Configuration(Configuration.VERSION_2_3_31);
        freeMarkerConfig.setClassForTemplateLoading(Aplicacao.class, "/freemarker");
        FreeMarkerEngine engine = new FreeMarkerEngine(freeMarkerConfig);

        get("/", (req, res) -> "Servidor Spark rodando!");

        // Rotas do usuário
        get("/usuario", (req, res) -> usuarioService.getAll(req, res, engine));
        get("/usuario/new", (req, res) -> usuarioService.form(req, res, engine));
        post("/usuario", (req, res) -> usuarioService.add(req, res, engine));
        get("/usuario/:id", (req, res) -> usuarioService.get(req, res, engine));
        post("/usuario/update/:id", (req, res) -> usuarioService.update(req, res, engine));
        get("/usuario/delete/:id", (req, res) -> usuarioService.remove(req, res, engine));
    }
}
