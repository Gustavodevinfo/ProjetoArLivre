document.getElementById("sugestaoForm").addEventListener("submit", async function (e) {
    e.preventDefault();

    const body = {
        titulo: document.getElementById("titulo").value,
        fonte: document.getElementById("fonte").value,
        descricao: document.getElementById("descricao").value
    };

    const mensagem = document.getElementById("mensagem");

    try {
        const response = await fetch(`${API_BASE}/noticias/sugestao`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(body)
        });

        const data = await response.json();
        mensagem.textContent = data.message;
        document.getElementById("sugestaoForm").reset();
    } catch (error) {
        mensagem.textContent = "Erro ao enviar sugestão.";
    }
});