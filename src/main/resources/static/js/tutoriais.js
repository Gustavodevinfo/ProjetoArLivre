async function carregarTutoriais() {
    const container = document.getElementById("listaTutoriais");
    container.innerHTML = "<p>Carregando tutoriais...</p>";

    try {
        const response = await fetch(`${API_BASE}/tutoriais`);
        const tutoriais = await response.json();

        container.innerHTML = "";

        if (tutoriais.length === 0) {
            container.innerHTML = "<p>Nenhum tutorial encontrado.</p>";
            return;
        }

        tutoriais.forEach(tutorial => {
            const item = document.createElement("div");
            item.className = "list-item";
            item.innerHTML = `<a href="${tutorial.link}" target="_blank">🎬 ${tutorial.link}</a>`;
            container.appendChild(item);
        });
    } catch (error) {
        container.innerHTML = "<p>Erro ao carregar tutoriais.</p>";
    }
}

carregarTutoriais();