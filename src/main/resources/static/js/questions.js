async function loadQuestionnairesSelect() {
    const response = await fetch(`${API_URL}/questionnaires`);
    const questionnaires = await response.json();

    const select = document.getElementById("questionQuestionnaireId");
    select.innerHTML = `<option value="">Selecciona cuestionario</option>`;

    questionnaires.forEach(q => {
        select.innerHTML += `<option value="${q.id}">${q.id} - ${q.title}</option>`;
    });
}

async function loadQuestions() {
    const response = await fetch(`${API_URL}/questions`);
    const questions = await response.json();

    const tbody = document.getElementById("questionsTableBody");
    tbody.innerHTML = "";

    questions.forEach(q => {
        tbody.innerHTML += `
            <tr>
                <td>${q.id}</td>
                <td>${q.statement}</td>
                <td>${q.orderNumber}</td>
                <td>${q.maxScore}</td>
                <td>${q.questionnaireId}</td>
                <td class="row-actions">
                    <button onclick='editQuestion(${JSON.stringify(q)})'>Editar</button>
                    <button class="danger" onclick='deleteQuestion(${q.id})'>Eliminar</button>
                </td>
            </tr>
        `;
    });
}

function editQuestion(question) {
    document.getElementById("questionId").value = question.id;
    document.getElementById("questionStatement").value = question.statement;
    document.getElementById("questionOrderNumber").value = question.orderNumber;
    document.getElementById("questionMaxScore").value = question.maxScore;
    document.getElementById("questionQuestionnaireId").value = question.questionnaireId;
    showMessage("questionMessage", "Modo edición activado.");
}

function resetQuestionForm() {
    document.getElementById("questionForm").reset();
    document.getElementById("questionId").value = "";
    showMessage("questionMessage", "Formulario limpio.");
}

async function deleteQuestion(id) {
    if (!confirm("¿Deseas eliminar esta pregunta?")) return;

    await fetch(`${API_URL}/questions/${id}`, {
        method: "DELETE"
    });

    showMessage("questionMessage", "Pregunta eliminada correctamente.");
    loadQuestions();
}

document.getElementById("questionForm").addEventListener("submit", async function (e) {
    e.preventDefault();

    const id = document.getElementById("questionId").value;

    const payload = {
        statement: document.getElementById("questionStatement").value,
        orderNumber: Number(document.getElementById("questionOrderNumber").value),
        maxScore: Number(document.getElementById("questionMaxScore").value),
        questionnaireId: Number(document.getElementById("questionQuestionnaireId").value)
    };

    if (id) {
        await fetch(`${API_URL}/questions/${id}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
        showMessage("questionMessage", "Pregunta actualizada correctamente.");
    } else {
        await fetch(`${API_URL}/questions`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
        showMessage("questionMessage", "Pregunta creada correctamente.");
    }

    resetQuestionForm();
    loadQuestions();
});

loadQuestionnairesSelect();
loadQuestions();