async function loadStudentsForEvaluation() {
    const response = await fetch(`${API_URL}/students`);
    const students = await response.json();

    const select = document.getElementById("evaluationStudentId");
    select.innerHTML = `<option value="">Selecciona estudiante</option>`;

    students.forEach(s => {
        select.innerHTML += `<option value="${s.id}">${s.id} - ${s.fullName}</option>`;
    });
}

async function loadTeachersForEvaluation() {
    const response = await fetch(`${API_URL}/teachers`);
    const teachers = await response.json();

    const select = document.getElementById("evaluationTeacherId");
    select.innerHTML = `<option value="">Selecciona docente</option>`;

    teachers.forEach(t => {
        select.innerHTML += `<option value="${t.id}">${t.id} - ${t.fullName}</option>`;
    });
}

async function loadQuestionnairesForEvaluation() {
    const response = await fetch(`${API_URL}/questionnaires`);
    const questionnaires = await response.json();

    const select = document.getElementById("evaluationQuestionnaireId");
    select.innerHTML = `<option value="">Selecciona cuestionario</option>`;

    questionnaires.forEach(q => {
        select.innerHTML += `<option value="${q.id}">${q.id} - ${q.title}</option>`;
    });
}

async function loadEvaluationQuestions(questionnaireId) {
    const container = document.getElementById("evaluationQuestionsContainer");
    container.innerHTML = "";

    if (!questionnaireId) return;

    const response = await fetch(`${API_URL}/questionnaires/${questionnaireId}/questions`);
    const questions = await response.json();

    questions.forEach(q => {
        container.innerHTML += `
            <div class="card">
                <label><strong>${q.statement}</strong></label>
                <input type="number" min="1" max="${q.maxScore}" value="1" class="evaluation-score" data-question-id="${q.id}">
            </div>
        `;
    });
}

async function loadEvaluations() {
    const response = await fetch(`${API_URL}/evaluations`);
    const evaluations = await response.json();

    const tbody = document.getElementById("evaluationsTableBody");
    tbody.innerHTML = "";

    evaluations.forEach(e => {
        tbody.innerHTML += `
            <tr>
                <td>${e.id}</td>
                <td>${e.studentName}</td>
                <td>${e.teacherName}</td>
                <td>${e.questionnaireTitle}</td>
                <td>${e.finalScore}</td>
                <td>${e.generalComment}</td>
            </tr>
        `;
    });
}

function resetEvaluationForm() {
    document.getElementById("evaluationForm").reset();
    document.getElementById("evaluationQuestionsContainer").innerHTML = "";
    showMessage("evaluationMessage", "Formulario limpio.");
}

document.getElementById("evaluationQuestionnaireId").addEventListener("change", function () {
    loadEvaluationQuestions(this.value);
});

document.getElementById("evaluationForm").addEventListener("submit", async function (e) {
    e.preventDefault();

    const studentId = Number(document.getElementById("evaluationStudentId").value);
    const teacherId = Number(document.getElementById("evaluationTeacherId").value);
    const questionnaireId = Number(document.getElementById("evaluationQuestionnaireId").value);
    const generalComment = document.getElementById("evaluationGeneralComment").value;

    const answers = Array.from(document.querySelectorAll(".evaluation-score")).map(input => ({
        questionId: Number(input.dataset.questionId),
        selectedScore: Number(input.value)
    }));

    const payload = {
        studentId,
        teacherId,
        questionnaireId,
        generalComment,
        answers
    };

    const response = await fetch(`${API_URL}/evaluations`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload)
    });

    if (!response.ok) {
        showMessage("evaluationMessage", "No fue posible registrar la evaluación.");
        return;
    }

    showMessage("evaluationMessage", "Evaluación registrada correctamente.");
    resetEvaluationForm();
    loadEvaluations();
});

loadStudentsForEvaluation();
loadTeachersForEvaluation();
loadQuestionnairesForEvaluation();
loadEvaluations();