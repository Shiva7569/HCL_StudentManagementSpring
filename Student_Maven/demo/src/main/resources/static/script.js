const baseUrl = "http://localhost:8081/students";

function addStudent() {
    const student = {
        id: document.getElementById("id").value,
        firstName: document.getElementById("firstName").value,
        lastName: document.getElementById("lastName").value,
        type: document.getElementById("type").value,
        dateOfJoining: document.getElementById("date").value
    };

    fetch(baseUrl, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(student)
    }).then(() => alert("Student Added Successfully"));
}

function loadStudents() {
    fetch(baseUrl)
        .then(res => res.json())
        .then(data => displayStudents(data));
}

function loadSorted(type) {
    fetch(baseUrl + "/" + type)
        .then(res => res.json())
        .then(data => displayStudents(data));
}

function displayStudents(students) {
    const tbody = document.querySelector("#studentTable tbody");
    if (!tbody) return;

    tbody.innerHTML = "";
    students.forEach(s => {
        tbody.innerHTML += `
            <tr>
                <td>${s.id}</td>
                <td>${s.firstName}</td>
                <td>${s.lastName}</td>
                <td>${s.type}</td>
                <td>${s.dateOfJoining}</td>
                <td>
                    <button onclick="deleteStudent(${s.id})" class="danger-btn">Delete</button>
                </td>
            </tr>
        `;
    });
}

function deleteStudent(id) {
    fetch(baseUrl + "/" + id, { method: "DELETE" })
        .then(() => loadStudents());
}

function updateStudent() {
    const id = document.getElementById("updateId").value;

    const updated = {
        firstName: document.getElementById("updateFirst").value,
        lastName: document.getElementById("updateLast").value,
        type: document.getElementById("updateType").value,
        dateOfJoining: document.getElementById("updateDate").value
    };

    fetch(baseUrl + "/" + id, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(updated)
    }).then(() => alert("Student Updated Successfully"));
}
