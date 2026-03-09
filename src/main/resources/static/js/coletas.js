async function carregarColetas() {
    const container = document.getElementById("listaColetas");
    container.innerHTML = "<p>Carregando pontos de coleta...</p>";

    try {
        const response = await fetch(`${API_BASE}/coletas`);
        const coletas = await response.json();

        container.innerHTML = "";

        if (coletas.length === 0) {
            container.innerHTML = "<p>Nenhum ponto encontrado.</p>";
            return;
        }

        coletas.forEach(ponto => {
            const item = document.createElement("div");
            item.className = "list-item";
            item.innerHTML = `📍 ${ponto.endereco}`;
            container.appendChild(item);
        });
    } catch (error) {
        container.innerHTML = "<p>Erro ao carregar pontos de coleta.</p>";
    }
}

carregarColetas();