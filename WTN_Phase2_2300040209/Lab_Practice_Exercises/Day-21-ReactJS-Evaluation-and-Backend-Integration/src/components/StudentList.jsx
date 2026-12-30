import { useEffect, useState } from "react";
import axios from "axios";

export default function StudentList() {
  const [students, setStudents] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const API = "https://jsonplaceholder.typicode.com/users";

  useEffect(() => {
    axios.get(API)
      .then(response => setStudents(response.data))
      .catch(() => setError("Unable to load students"))
      .finally(() => setLoading(false));
  }, []);

  const addStudent = async () => {
    try {
      const response = await axios.post(API, {
        name: "New Student",
        email: "newstudent@example.com"
      });
      setStudents(previous => [...previous, response.data]);
    } catch {
      setError("Unable to add student");
    }
  };

  const deleteStudent = async (id) => {
    try {
      await axios.delete(`${API}/${id}`);
      setStudents(previous => previous.filter(student => student.id !== id));
    } catch {
      setError("Unable to delete student");
    }
  };

  if (loading) return <p>Loading students...</p>;

  return (
    <div>
      <h2>Student Management</h2>
      <button onClick={addStudent}>Add Student</button>
      {error && <p>{error}</p>}
      {students.map(student => (
        <div className="student" key={student.id}>
          <span>{student.name} - {student.email}</span>
          <button onClick={() => deleteStudent(student.id)}>Delete</button>
        </div>
      ))}
    </div>
  );
}

