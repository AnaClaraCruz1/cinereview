$(function () {
    const api = "/api";
    let filmeSelecionado = null;

    function avisar(texto, erro) {
        $("#mensagem").text(texto).toggleClass("erro", Boolean(erro)).stop(true, true).show();
    }

    function limparFilme() {
        $("#form-filme")[0].reset();
        $("#filme-id").val("");
        $("#titulo-form-filme").text("Cadastrar filme");
    }

    function limparAnalise() {
        $("#form-analise")[0].reset();
        $("#analise-id").val("");
    }

    function carregarFilmes() {
        $.ajax({
            url: api + "/filmes",
            method: "GET",
            dataType: "json"
        }).done(function (filmes) {
            const corpo = $("#lista-filmes").empty();
            if (!filmes.length) {
                corpo.append($("<tr>").append($("<td>").attr("colspan", 4).text("Nenhum filme cadastrado.")));
                return;
            }
            filmes.forEach(function (filme) {
                const linha = $("<tr>");
                linha.append($("<td>").text(filme.titulo));
                linha.append($("<td>").text(filme.genero));
                linha.append($("<td>").text(filme.anoLancamento));
                const acoes = $("<td>");
                acoes.append($("<button>").addClass("btn btn-pequeno").attr("type", "button")
                    .attr("data-acao", "analises").attr("data-id", filme.id).text("Análises"));
                acoes.append($("<button>").addClass("btn btn-pequeno").attr("type", "button")
                    .attr("data-acao", "editar-filme").attr("data-id", filme.id).text("Editar"));
                acoes.append($("<button>").addClass("btn btn-pequeno btn-perigo").attr("type", "button")
                    .attr("data-acao", "excluir-filme").attr("data-id", filme.id).text("Excluir"));
                linha.append(acoes);
                corpo.append(linha);
            });
        }).fail(function (xhr) {
            avisar("Não foi possível carregar os filmes. Verifique se a aplicação está em execução.", true);
            $("#lista-filmes").empty().append($("<tr>").append($("<td>").attr("colspan", 4).text("Falha ao consultar a API.")));
        });
    }

    function carregarTodasAnalises() {\n        $.ajax({ url: api + "/analises", method: "GET", dataType: "json" })\n            .done(function (analises) {\n                const corpo = $("#lista-analises").empty();\n                if (!analises.length) {\n                    corpo.append($("<tr>").append($("<td>").attr("colspan", 3).text("Nenhuma análise cadastrada.")));\n                    return;\n                }\n                analises.forEach(function (analise) {\n                    const linha = $("<tr>");\n                    linha.append($("<td>").text("Filme #" + analise.filmeId + " — " + analise.analise));\n                    linha.append($("<td>").text(Number(analise.nota).toFixed(1) + " / 10"));\n                    const acoes = $("<td>");\n                    acoes.append($("<button>").addClass("btn btn-pequeno").attr("type", "button")\n                        .attr("data-acao", "editar-analise").attr("data-id", analise.id).text("Editar"));\n                    acoes.append($("<button>").addClass("btn btn-pequeno btn-perigo").attr("type", "button")\n                        .attr("data-acao", "excluir-analise").attr("data-id", analise.id).text("Excluir"));\n                    linha.append(acoes);\n                    corpo.append(linha);\n                });\n            }).fail(function () { avisar("Erro ao consultar todas as análises.", true); });\n    }\n\n    function carregarAnalises(filmeId, titulo) {
        filmeSelecionado = filmeId;
        $("#filme-selecionado").text(titulo);
        $("#area-analises").prop("hidden", false);
        limparAnalise();
        $.ajax({
            url: api + "/filmes/" + filmeId + "/analises",
            method: "GET",
            dataType: "json"
        }).done(function (analises) {
            const corpo = $("#lista-analises").empty();
            if (!analises.length) {
                corpo.append($("<tr>").append($("<td>").attr("colspan", 3).text("Este filme ainda não possui análises.")));
                return;
            }
            analises.forEach(function (analise) {
                const linha = $("<tr>");
                linha.append($("<td>").text(analise.analise));
                linha.append($("<td>").text(Number(analise.nota).toFixed(1) + " / 10"));
                const acoes = $("<td>");
                acoes.append($("<button>").addClass("btn btn-pequeno").attr("type", "button")
                    .attr("data-acao", "editar-analise").attr("data-id", analise.id).text("Editar"));
                acoes.append($("<button>").addClass("btn btn-pequeno btn-perigo").attr("type", "button")
                    .attr("data-acao", "excluir-analise").attr("data-id", analise.id).text("Excluir"));
                linha.append(acoes);
                corpo.append(linha);
            });
        }).fail(function () {
            avisar("Erro ao consultar as análises deste filme.", true);
        });
    }

    $("#form-filme").on("submit", function (evento) {
        evento.preventDefault();
        const id = $("#filme-id").val();
        const dados = {
            titulo: $("#filme-titulo").val().trim(),
            sinopse: $("#filme-sinopse").val().trim(),
            genero: $("#filme-genero").val().trim(),
            anoLancamento: Number($("#filme-ano").val())
        };
        $.ajax({
            url: api + "/filmes" + (id ? "/" + id : ""),
            method: id ? "PUT" : "POST",
            contentType: "application/json",
            data: JSON.stringify(dados)
        }).done(function () {
            avisar(id ? "Filme atualizado com sucesso." : "Filme cadastrado com sucesso.");
            limparFilme();
            carregarFilmes();
            if (id && filmeSelecionado === id) {
                carregarAnalises(id, $("#filme-selecionado").text());
            }
        }).fail(function (xhr) {
            avisar("Não foi possível salvar o filme. Confira os campos obrigatórios e os dados informados.", true);
        });
    });

    $("#form-analise").on("submit", function (evento) {
        evento.preventDefault();
        if (!filmeSelecionado) return;
        const id = $("#analise-id").val();
        const dados = {
            analise: $("#analise-texto").val().trim(),
            nota: Number($("#analise-nota").val())
        };
        $.ajax({
            url: id ? api + "/analises/" + id : api + "/filmes/" + filmeSelecionado + "/analises",
            method: id ? "PUT" : "POST",
            contentType: "application/json",
            data: JSON.stringify(dados)
        }).done(function () {
            avisar(id ? "Análise atualizada com sucesso." : "Análise cadastrada com sucesso.");
            limparAnalise();
            carregarAnalises(filmeSelecionado, $("#filme-selecionado").text());
        }).fail(function () {
            avisar("Não foi possível salvar a análise. Confira o texto e a nota entre 0 e 10.", true);
        });
    });

    $(document).on("click", "[data-acao]", function () {
        const id = String($(this).attr("data-id"));
        const acao = $(this).attr("data-acao");

        if (acao === "analises") {
            const titulo = $(this).closest("tr").children().first().text();
            carregarAnalises(id, titulo);
        }

        if (acao === "editar-filme") {
            $.getJSON(api + "/filmes/" + id).done(function (filme) {
                $("#filme-id").val(filme.id);
                $("#filme-titulo").val(filme.titulo);
                $("#filme-sinopse").val(filme.sinopse);
                $("#filme-genero").val(filme.genero);
                $("#filme-ano").val(filme.anoLancamento);
                $("#titulo-form-filme").text("Editar filme");
                window.scrollTo({ top: 0, behavior: "smooth" });
            }).fail(function () { avisar("Filme não encontrado.", true); });
        }

        if (acao === "excluir-filme" && window.confirm("Deseja realmente excluir este filme? As análises vinculadas também serão removidas.")) {
            $.ajax({ url: api + "/filmes/" + id, method: "DELETE" }).done(function () {
                avisar("Filme excluído com sucesso.");
                if (filmeSelecionado === id) {
                    filmeSelecionado = null;
                    $("#area-analises").prop("hidden", true);
                }
                carregarFilmes();
            }).fail(function () { avisar("Não foi possível excluir o filme.", true); });
        }

        if (acao === "editar-analise") {
            $.getJSON(api + "/analises/" + id).done(function (analise) {
                $("#analise-id").val(analise.id);
                $("#analise-texto").val(analise.analise);
                $("#analise-nota").val(analise.nota);
                $("#form-analise")[0].scrollIntoView({ behavior: "smooth", block: "center" });
            }).fail(function () { avisar("Análise não encontrada.", true); });
        }

        if (acao === "excluir-analise" && window.confirm("Deseja realmente excluir esta análise?")) {
            $.ajax({ url: api + "/analises/" + id, method: "DELETE" }).done(function () {
                avisar("Análise excluída com sucesso.");
                carregarAnalises(filmeSelecionado, $("#filme-selecionado").text());
            }).fail(function () { avisar("Não foi possível excluir a análise.", true); });
        }
    });

    $("#listar-todas-analises").on("click", carregarTodasAnalises);\n    $("#cancelar-filme").on("click", limparFilme);
    $("#cancelar-analise").on("click", limparAnalise);
    carregarFilmes();
});
