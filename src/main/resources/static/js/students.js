async function loadStudents() {
    const response = await fetch(`${API_URL}/students`);
    const students = await response.json();

    const tbody = document.getElementById("studentsTableBody");
    tbody.innerHTML = "";

    students.forEach(student => {
        tbody.innerHTML += `
            <tr>
                <td>${student.id}</td>
                <td>${student.fullName}</td>
                <td>${student.email}</td>
                <td>${student.enrollment}</td>
                <td>${student.active ? "Sí" : "No"}</td>
                <td class="row-actions">
                    <button onclick='editStudent(${JSON.stringify(student)})'>Editar</button>
                    <button class="danger" onclick='deleteStudent(${student.id})'>Eliminar</button>
                </td>
            </tr>
        `;
    });
}

function editStudent(student) {
    document.getElementById("studentId").value = student.id;
    document.getElementById("studentFullName").value = student.fullName;
    document.getElementById("studentEmail").value = student.email;
    document.getElementById("studentEnrollment").value = student.enrollment;
    document.getElementById("studentActive").value = String(student.active);
    showMessage("studentMessage", "Modo edición activado.");
}

function resetStudentForm() {
    document.getElementById("studentForm").reset();
    document.getElementById("studentId").value = "";
    showMessage("studentMessage", "Formulario limpio.");
}

async function deleteStudent(id) {
    if (!confirm("¿Deseas eliminar este estudiante?")) return;

    await fetch(`${API_URL}/students/${id}`, {
        method: "DELETE"
    });

    showMessage("studentMessage", "Estudiante eliminado correctamente.");
    loadStudents();
}

document.getElementById("studentForm").addEventListener("submit", async function (e) {
    e.preventDefault();

    const id = document.getElementById("studentId").value;

    const payload = {
        fullName: document.getElementById("studentFullName").value,
        email: document.getElementById("studentEmail").value,
        enrollment: document.getElementById("studentEnrollment").value,
        active: document.getElementById("studentActive").value === "true"
    };

    if (id) {
        await fetch(`${API_URL}/students/${id}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
        showMessage("studentMessage", "Estudiante actualizado correctamente.");
    } else {
        await fetch(`${API_URL}/students`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
        showMessage("studentMessage", "Estudiante creado correctamente.");
    }

    resetStudentForm();
    loadStudents();
});

loadStudents();