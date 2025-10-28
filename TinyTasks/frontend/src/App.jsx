import './App.css'
import { useEffect, useState } from "react";
import { getTodos, addTodo, toggleTodo, deleteTodo, getTaskById } from "./services/taskService";

function App() {
    const [todos, setTodos] = useState([]);
    const [searchId, setSearchId] = useState(""); 
    const [foundTask, setFoundTask] = useState(null); 
    const [title, setTitle] = useState("");
    const [description, setDescription] = useState("");
    const [error, setError] = useState("");
    const [errorId, setErrorId] = useState("");

    useEffect(() => {
        getTodos().then(setTodos).catch(console.error);
    }, []);

    const handleAdd = async () => {
        try {
            const newTodo = await addTodo(title, description);
            setTodos([...todos, newTodo]);
            setTitle("");
            setDescription("");
        } catch (err) {
            setError(err.message);
        }
    };

    const handleToggle = async (id) => {
        const updated = await toggleTodo(id);
        setTodos(todos.map((t) => (t.id === updated.id ? updated : t)));
    };

    const handleDelete = async (id) => {
        await deleteTodo(id);
        setTodos(todos.filter((t) => t.id !== id));
    };

    const handleFind = async () => {
    try {
        const task = await getTaskById(searchId);
        if (task) {
            setFoundTask(task);
            setErrorId("");
        } else {
            setFoundTask(null);
            setErrorId("Task not found");
        }
    } catch (err) {
        setFoundTask(null);
        setErrorId("Error fetching task");
    }
};


    return (
        <div className="min-h-screen bg-gray-100 flex flex-col items-center p-8">
            <h1 className="text-3xl font-bold mb-6 text-blue-600">TinyTasks</h1>

            <div className="flex mb-4">
                <input
                    className="border rounded-l px-4 py-2"
                    value={title}
                    onChange={(e) => setTitle(e.target.value)}
                    placeholder="New task..."
                />
                <input
                    className="border rounded-l px-4 py-2"
                    value={description}
                    onChange={(e) => setDescription(e.target.value)}
                    placeholder="New task description..."
                />
                <button className="bg-blue-500 text-white px-4 rounded-r" onClick={handleAdd}>
                    Add
                </button>
            </div>

            {error && <p className="text-red-500 mb-4">{error}</p>}

            <ul className="w-full max-w-md">
                {todos.map((todo) => (
                    <li
                        key={todo.id}
                        className="flex justify-between items-center bg-white p-3 mb-2 shadow rounded"
                    >
                        <span
                            onClick={() => handleToggle(todo.id)}
                            className={`cursor-pointer ${todo.done ? "line-through text-gray-400" : ""}`}
                        >
                            {todo.title}
                        </span>
                        <button
                            onClick={() => handleDelete(todo.id)}
                            className="text-red-500 hover:text-red-700"
                        >
                            ✕
                        </button>
                    </li>
                ))}
            </ul>

            <div className="flex mb-4">
                <input
                    className="border rounded-l px-4 py-2"
                    value={searchId}
                    onChange={(e) => setSearchId(e.target.value)}
                    placeholder="Buscar task por id..."
                />
                <button className="bg-blue-500 text-white px-4 rounded-r" onClick={handleFind}>
                    Buscar
                </button>
            </div>

            {errorId && <p className="text-red-500 mb-4">{errorId}</p>}

            {foundTask && (
                <ul className="w-full max-w-md">
                    <li
                        key={foundTask.id}
                        className="flex justify-between items-center bg-white p-3 mb-2 shadow rounded"
                    >
                        <span
                            onClick={() => handleToggle(foundTask.id)}
                            className={`cursor-pointer ${foundTask.done ? "line-through text-gray-400" : ""}`}
                        >
                            {foundTask.title}
                        </span>
                        <button
                            onClick={() => handleDelete(foundTask.id)}
                            className="text-red-500 hover:text-red-700"
                        >
                            ✕
                        </button>
                    </li>
                </ul>
            )}
        </div>
    );
}

export default App;

