<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <title>Lista de Usuários</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h1>Usuários Cadastrados</h1>
        <a href="/usuario/new" class="btn btn-primary">➕ Novo Usuário</a>
    </div>

    <#if usuarios?has_content>
        <div class="card shadow-sm">
            <div class="card-body p-0">
                <table class="table table-striped mb-0">
                    <thead class="table-dark">
                        <tr>
                            <th>ID</th>
                            <th>Nome</th>
                            <th>Email</th>
                            <th class="text-center">Ações</th>
                        </tr>
                    </thead>
                    <tbody>
                        <#list usuarios as u>
                            <tr>
                                <td>${u.id}</td>
                                <td>${u.nome}</td>
                                <td>${u.email}</td>
                                <td class="text-center">
                                    <a href="/usuario/${u.id}" class="btn btn-sm btn-warning">✏️ Editar</a>
                                    <a href="/usuario/delete/${u.id}" class="btn btn-sm btn-danger">🗑️ Excluir</a>
                                </td>
                            </tr>
                        </#list>
                    </tbody>
                </table>
            </div>
        </div>
    <#else>
        <div class="alert alert-info">Nenhum usuário cadastrado.</div>
    </#if>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
