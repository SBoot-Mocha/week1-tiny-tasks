const API_URL = "http://localhost:8080/api/todos";

export async function getTodos() {
    const res = await fetch(API_URL);
    if (!res.ok) throw new Error("Error fetching todos");
    return res.json();
}
export async function getTaskById(id) {
    const res = await fetch(`${API_URL}/${id}`);
    if (!res.ok) return null;
    return res.json();
}


export async function addTodo(title, description) {
    const res = await fetch(API_URL, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ title, description }),
    });
    if (!res.ok) {
        const error = await res.json();
        throw new Error(error.error || "Error creating todo");
    }
    return res.json();
}

export async function toggleTodo(id) {
    const res = await fetch(`${API_URL}/${id}/toggle`, { method: "PATCH" });
    if (!res.ok) throw new Error("Todo not found");
    return res.json();
}

export async function deleteTodo(id) {
    const res = await fetch(`${API_URL}/${id}`, { method: "DELETE" });
    if (!res.ok) throw new Error("Todo not found");
}
