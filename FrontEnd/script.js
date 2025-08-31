const apiUrl = "http://localhost:8080/api/todos";

async function fetchTodos(show = false) {
    const res = await fetch(apiUrl);
    const todos = await res.json();
    const ul = document.getElementById("todoList");
    ul.innerHTML = "";

    if (show) {
        todos.forEach(todo => {
            const li = document.createElement("li");
            li.textContent = todo.task;

            const delBtn = document.createElement("button");
            delBtn.textContent = "Delete";
            delBtn.onclick = () => deleteTodo(todo.id);

            li.appendChild(delBtn);
            ul.appendChild(li);
        });
    }
}

async function addTodo() {
    const task = document.getElementById("taskInput").value;
    if (!task) return;

    await fetch(apiUrl, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ task, completed: false })
    });

    document.getElementById("taskInput").value = "";
    document.getElementById("message").innerText = "Task added successfully!";
}

function viewTodos() {
    document.getElementById("message").innerText = "";
    fetchTodos(true);
}

async function deleteTodo(id) {
    await fetch(`${apiUrl}/${id}`, { method: "DELETE" });
    viewTodos(); // refresh list after deletion
}
