async function loadTeachers() {
    const response = await fetch(`${API_URL}/teachers`);
    const teachers = await response.json();

    const tbody = document.getElementById("teachersTableBody");
    tbody.innerHTML = "";

    teachers.forEach(teacher => {
        tbody.innerHTML += `
            <tr>
                <td>${teacher.id}</td>
                <td>${teacher.fullName}</td>
                <td>${teacher.email}</td>
                <td>${teacher.employeeNumber}</td>
                <td>${teacher.subject}</td>
                <td>${teacher.active ? "Sí" : "No"}</td>
                <td class="row-actions">
                    <button onclick='editTeacher(${JSON.stringify(teacher)})'>Editar</button>
                    <button class="danger" onclick='deleteTeacher(${teacher.id})'>Eliminar</button>
                </td>
            </tr>
        `;
    });
}

function editTeacher(teacher) {
    document.getElementById("teacherId").value = teacher.id;
    document.getElementById("teacherFullName").value = teacher.fullName;
    document.getElementById("teacherEmail").value = teacher.email;
    document.getElementById("teacherEmployeeNumber").value = teacher.employeeNumber;
    document.getElementById("teacherSubject").value = teacher.subject;
    document.getElementById("teacherActive").value = String(teacher.active);
    showMessage("teacherMessage", "Modo edición activado.");
}

function resetTeacherForm() {
    document.getElementById("teacherForm").reset();
    document.getElementById("teacherId").value = "";
    showMessage("teacherMessage", "Formulario limpio.");
}

async function deleteTeacher(id) {
    if (!confirm("¿Deseas eliminar este docente?")) return;

    await fetch(`${API_URL}/teachers/${id}`, {
        method: "DELETE"
    });

    showMessage("teacherMessage", "Docente eliminado correctamente.");
    loadTeachers();
}

document.getElementById("teacherForm").addEventListener("submit", async function (e) {
    e.preventDefault();

    const id = document.getElementById("teacherId").value;

    const payload = {
        fullName: document.getElementById("teacherFullName").value,
        email: document.getElementById("teacherEmail").value,
        employeeNumber: document.getElementById("teacherEmployeeNumber").value,
        subject: document.getElementById("teacherSubject").value,
        active: document.getElementById("teacherActive").value === "true"
    };

    if (id) {
        await fetch(`${API_URL}/teachers/${id}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
        showMessage("teacherMessage", "Docente actualizado correctamente.");
    } else {
        await fetch(`${API_URL}/teachers`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
        showMessage("teacherMessage", "Docente creado correctamente.");
    }

    resetTeacherForm();
    loadTeachers();
});

loadTeachers();