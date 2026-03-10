const API_URL = "http://localhost:8080/api";

function showMessage(elementId, text) {
    const el = document.getElementById(elementId);
    if (!el) return;
    el.innerText = text;
}

function clearFormFields(formId) {
    document.getElementById(formId).reset();
}