let originalRowData = {};
let tasks = readTasksFromTable();

function readTasksFromTable() {
    const tasks = [];
    const rows = document.querySelectorAll("#task-table-id tbody tr");

    rows.forEach(row => {
        const cells = row.querySelectorAll("td");

        const task = {
            id: Number(cells[0].innerText.trim()),
            description: cells[1].innerText.trim(),
            status: cells[2].innerText.trim()
        };

        tasks.push(task);
    });

    return tasks;
}

function updateTask(btn) {
    const row = btn.closest("tr");
    const cells = row.querySelectorAll("td");
    const taskId = Number(cells[0].innerText);

    originalRowData[taskId] = {
        description: cells[1].innerText,
        status: cells[2].innerText
    };

    cells[1].innerHTML = `<input type="text" name="description" value="${originalRowData[taskId].description}">`;
    cells[2].innerHTML = `
        <select name="status">
            <option value="IN_PROGRESS" ${originalRowData[taskId].status === "IN_PROGRESS" ? "selected" : ""}>IN_PROGRESS</option>
            <option value="DONE" ${originalRowData[taskId].status === "DONE" ? "selected" : ""}>DONE</option>
            <option value="PAUSED" ${originalRowData[taskId].status === "PAUSED" ? "selected" : ""}>PAUSED</option>
        </select>
    `;

    cells[3].innerHTML = `
        <button onclick="saveTask(this)">Save</button>
        <button onclick="cancelEdit(this)">Cancel</button>
    `;
}

function saveTask(btn) {
    const row = btn.closest("tr");
    const cells = row.querySelectorAll("td");
    const taskId = Number(cells[0].innerText);

    const descriptionInput = row.querySelector("input[name='description']");
    const statusSelect = row.querySelector("select[name='status']");

    const formData = new URLSearchParams();
    formData.append("description", descriptionInput.value.trim());
    formData.append("status", statusSelect.value);

    fetch(`/tasks/update/${taskId}`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded',
        },
        body: formData.toString()
    }).then(response => {
        if (response.ok) {
            cells[1].innerText = descriptionInput.value.trim();
            cells[2].innerText = statusSelect.value;

            cells[3].innerHTML = `
                <button type="button" onclick="updateTask(this)">Update</button>
                <button type="button" onclick="deleteTask(this)">Delete</button>
            `;

            delete originalRowData[taskId];
        } else {
            alert('Error updating task');
        }
    }).catch(err => {
        alert('An error occurred: ' + err.message);
    });
}

function cancelEdit(btn) {
    const row = btn.closest("tr");
    const cells = row.querySelectorAll("td");
    const taskId = Number(cells[0].innerText);

    if (originalRowData[taskId]) {
        cells[1].innerText = originalRowData[taskId].description;
        cells[2].innerText = originalRowData[taskId].status;
        cells[3].innerHTML = `
            <button type="button" onclick="updateTask(this)">Update</button>
            <button type="button" onclick="deleteTask(this)">Delete</button>
        `;
        delete originalRowData[taskId];
    }
}

function deleteTask(btn) {
    const row = btn.closest("tr");
    const cells = row.querySelectorAll("td");
    const taskId = Number(cells[0].innerText);

    if (!confirm(`Do you want to remove task with ID ${taskId}?`)) {
        return;
    }

    fetch(`/tasks/delete/${taskId}`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded',
        }
    }).then(response => {
        if (response.ok) {
            row.remove();
            tasks = tasks.filter(t => t.id !== taskId);
            window.location.reload();
        } else {
            alert('Error removing task on server');
        }
    }).catch(error => {
        alert('Network error: ' + error.message);
    });
}
