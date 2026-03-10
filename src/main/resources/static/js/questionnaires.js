async function loadQuestionnaires() {
    const response = await fetch(`${API_URL}/questionnaires`);
    const questionnaires = await response.json();

    const tbody = document.getElementById("questionnairesTableBody");
    tbody.innerHTML = "";

    questionnaires.forEach(q => {
        tbody.innerHTML += `
            <tr>
                <td>${q.id}</td>
                <td>${q.title}</td>
                <td>${q.description ?? ""}</td>
                <td>${q.active ? "Sí" : "No"}</td>
                <td class="row-actions">
                    <button onclick='editQuestionnaire(${JSON.stringify(q)})'>Editar</button>
                    <button class="danger" onclick='deleteQuestionnaire(${q.id})'>Eliminar</button>
                </td>
            </tr>
        `;
    });
}

function editQuestionnaire(questionnaire) {
    document.getElementById("questionnaireId").value = questionnaire.id;
    document.getElementById("questionnaireTitle").value = questionnaire.title;
    document.getElementById("questionnaireDescription").value = questionnaire.description ?? "";
    document.getElementById("questionnaireActive").value = String(questionnaire.active);
    showMessage("questionnaireMessage", "Modo edición activado.");
}

function resetQuestionnaireForm() {
    document.getElementById("questionnaireForm").reset();
    document.getElementById("questionnaireId").value = "";
    showMessage("questionnaireMessage", "Formulario limpio.");
}

async function deleteQuestionnaire(id) {
    if (!confirm("¿Deseas eliminar este cuestionario?")) return;

    await fetch(`${API_URL}/questionnaires/${id}`, {
        method: "DELETE"
    });

    showMessage("questionnaireMessage", "Cuestionario eliminado correctamente.");
    loadQuestionnaires();
}

document.getElementById("questionnaireForm").addEventListener("submit", async function (e) {
    e.preventDefault();

    const id = document.getElementById("questionnaireId").value;

    const payload = {
        title: document.getElementById("questionnaireTitle").value,
        description: document.getElementById("questionnaireDescription").value,
        active: document.getElementById("questionnaireActive").value === "true"
    };

    if (id) {
        await fetch(`${API_URL}/questionnaires/${id}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
        showMessage("questionnaireMessage", "Cuestionario actualizado correctamente.");
    } else {
        await fetch(`${API_URL}/questionnaires`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
        showMessage("questionnaireMessage", "Cuestionario creado correctamente.");
    }

    resetQuestionnaireForm();
    loadQuestionnaires();
});

loadQuestionnaires();