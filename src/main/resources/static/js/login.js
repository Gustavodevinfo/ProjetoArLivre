document.getElementById("loginForm").addEventListener("submit", async function (e) {
    e.preventDefault();

    const email = document.getElementById("email").value;
    const senha = document.getElementById("senha").value;
    const mensagem = document.getElementById("mensagem");

    try {
        const response = await fetch(`${API_BASE}/login`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ email, senha })
        });

        const data = await response.json();
        mensagem.textContent = data.message;

        if (data.success) {
            window.location.href = "/menu/index.html";
        }
    } catch (error) {
        mensagem.textContent = "Erro ao conectar com o servidor.";
    }
});