(function () {
    "use strict";

    const COOKIE_NAME = "tema";
    const COOKIE_MAX_AGE = 60 * 60 * 24 * 365;

    function lerCookie(nome) {
        const prefixo = nome + "=";
        const item = document.cookie.split("; ").find(function (cookie) {
            return cookie.startsWith(prefixo);
        });
        return item ? decodeURIComponent(item.substring(prefixo.length)) : null;
    }

    function aplicarTema(tema) {
        const temaValido = tema === "escuro" ? "escuro" : "claro";
        document.documentElement.dataset.tema = temaValido;

        const botao = document.getElementById("alternar-tema");
        if (botao) {
            const proximoTema = temaValido === "escuro" ? "claro" : "escuro";
            const rotulo = proximoTema === "escuro" ? "Ativar tema escuro" : "Ativar tema claro";
            botao.setAttribute("aria-label", rotulo);
            botao.setAttribute("title", rotulo);
            botao.innerHTML = '<span class="tema-icone" aria-hidden="true">' +
                (proximoTema === "escuro" ? "☾" : "☀") +
                '</span><span>' + (proximoTema === "escuro" ? "Tema escuro" : "Tema claro") + '</span>';
        }
    }

    function salvarTema(tema) {
        const secure = window.location.protocol === "https:" ? "; Secure" : "";
        document.cookie = COOKIE_NAME + "=" + encodeURIComponent(tema) +
            "; Max-Age=" + COOKIE_MAX_AGE + "; Path=/; SameSite=Lax" + secure;
    }

    const temaSalvo = lerCookie(COOKIE_NAME);
    aplicarTema(temaSalvo === "escuro" ? "escuro" : "claro");

    document.addEventListener("DOMContentLoaded", function () {
        aplicarTema(lerCookie(COOKIE_NAME) === "escuro" ? "escuro" : "claro");
        const botao = document.getElementById("alternar-tema");
        if (!botao) return;

        botao.addEventListener("click", function () {
            const temaAtual = document.documentElement.dataset.tema;
            const novoTema = temaAtual === "escuro" ? "claro" : "escuro";
            salvarTema(novoTema);
            aplicarTema(novoTema);
        });
    });
})();
