<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <title>Formulário de Usuário</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow-sm">
        <div class="card-header bg-primary text-white">
            <h3 class="mb-0">Formulário de Usuário</h3>
        </div>
        <div class="card-body">

            <form action="<#if usuario.id?? && (usuario.id > 0)>/usuario/update/${usuario.id}<#else>/usuario</#if>" method="post">
                <#if usuario.id?? && (usuario.id > 0)>
                    <input type="hidden" name="id" value="${usuario.id}">
                </#if>

                <div class="mb-3">
                    <label for="nome" class="form-label">Nome</label>
                    <input type="text" id="nome" name="nome" class="form-control" value="${(usuario.nome)!}" required>
                </div>

                <div class="mb-3">
                    <label for="email" class="form-label">E-mail</label>
                    <input type="email" id="email" name="email" class="form-control" value="${(usuario.email)!}" required>
                </div>

                <div class="mb-3">
                    <label for="senha" class="form-label">Senha</label>
                    <input type="password" id="senha" name="senha" class="form-control" value="${(usuario.senha)!}" required>
                </div>

                <button type="submit" class="btn btn-success">Salvar</button>
                <a href="/usuario" class="btn btn-secondary">Voltar à lista</a>
            </form>

        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
