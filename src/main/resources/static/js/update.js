function atualizarNome() {
    const input = document.getElementById("username-input");
    const editButton = document.getElementById("username-edit-button");
    const saveButton = document.getElementById("username-save-button");

    input.removeAttribute("readonly");
    input.focus();

    editButton.style.display = "none";
    saveButton.style.display = "inline-block";
}

function atualizarEmail() {
    const input = document.getElementById("email-input");
    const editButton = document.getElementById("email-edit-button");
    const saveButton = document.getElementById("email-save-button");

    input.removeAttribute("readonly");
    input.focus();

    editButton.style.display = "none";
    saveButton.style.display = "inline-block";
}

let editingTeam = false;

function editTeam() {
    editingTeam = true;

    document.querySelectorAll(".remove-form").forEach(form => {
        form.style.display = editingTeam ? "block" : "none";
    });

    cancelBtn = document.getElementById("cancel");
    cancelBtn.style.display = "block";
}

function cancelAction() {
    editingTeam = false;
    document.querySelectorAll(".remove-form").forEach(form => {
        form.style.display = editingTeam ? "block" : "none";
    });

    cancelBtn = document.getElementById("cancel");
    cancelBtn.style.display = "none";
}