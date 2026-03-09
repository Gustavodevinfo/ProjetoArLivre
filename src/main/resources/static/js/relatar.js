document.getElementById("relatoForm").addEventListener("submit", async function (e) {
    e.preventDefault();

    const body = {
        rua: document.getElementById("rua").value,
        numero: document.getElementById("numero").value,
        cep: document.getElementById("cep").value,
        pontoReferencia: document.getElementById("pontoReferencia").value,
        impacto: document.getElementById("impacto").value,
        observacao: document.getElementById("observacao").value,
        tipoDescarte: document.getElementById("tipoDescarte").value
    };

    const mensagem = document.getElementById("mensagem");

    try {
        const response = await fetch(`${API_BASE}/relatos`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(body)
        });

        const data = await response.json();
        mensagem.textContent = data.message;
        document.getElementById("relatoForm").reset();
    } catch (error) {
        mensagem.textContent = "Erro ao enviar relato.";
    }
});