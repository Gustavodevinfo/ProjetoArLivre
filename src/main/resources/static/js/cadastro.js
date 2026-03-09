document.getElementById("cadastroForm").addEventListener("submit", async function (e) {
    e.preventDefault();

    const body = {
        nome: document.getElementById("nome").value,
        telefone: document.getElementById("telefone").value,
        email: document.getElementById("email").value,
        senha: document.getElementById("senha").value
    };

    const mensagem = document.getElementById("mensagem");

    try {
        const response = await fetch(`${API_BASE}/cadastro`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(body)
        });

        const data = await response.json();
        mensagem.textContent = data.message;

        if (data.success) {
            setTimeout(() => {
                window.location.href = "/login/index.html";
            }, 1000);
        }
    } catch (error) {
        mensagem.textContent = "Erro ao cadastrar.";
    }
});