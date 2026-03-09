async function carregarNoticias() {
    const container = document.getElementById("listaNoticias");

    if (!container) {
        console.error("Elemento #listaNoticias não encontrado no HTML.");
        return;
    }

    container.innerHTML = "<p>Carregando notícias...</p>";

    try {
        const response = await fetch(`${API_BASE}/noticias`);

        if (!response.ok) {
            throw new Error("Erro ao buscar notícias");
        }

        const noticias = await response.json();

        container.innerHTML = "";

        if (noticias.length === 0) {
            container.innerHTML = "<p>Nenhuma notícia encontrada.</p>";
            return;
        }

        noticias.forEach(noticia => {
            const card = document.createElement("div");
            card.className = "card-noticia";
            card.innerHTML = `
                <h3>${noticia.titulo}</h3>
                <p>${noticia.descricao}</p>
                <small>Fonte: ${noticia.fonte}</small>
            `;
            container.appendChild(card);
        });
    } catch (error) {
        console.error(error);
        container.innerHTML = "<p>Erro ao carregar notícias.</p>";
    }
}

carregarNoticias();
