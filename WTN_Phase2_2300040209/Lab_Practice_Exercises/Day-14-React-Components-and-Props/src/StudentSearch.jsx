import { useState } from "react";

function StudentSearch() {
  const [search, setSearch] = useState("");

  const students = [
    { id: 101, name: "Charitha", department: "ECE" },
    { id: 102, name: "Rahul", department: "CSE" },
    { id: 103, name: "Priya", department: "IT" },
    { id: 104, name: "Arjun", department: "EEE" },
    { id: 105, name: "Sneha", department: "CSE" }
  ];

  const filteredStudents = students.filter((student) =>
    student.name.toLowerCase().includes(search.toLowerCase())
  );

  return (
    <div>
      <h2>Student Search</h2>

      <input
        type="text"
        placeholder="Search student by name"
        value={search}
        onChange={(e) => setSearch(e.target.value)}
      />

      {filteredStudents.length > 0 ? (
        filteredStudents.map((student) => (
          <div key={student.id}>
            <h3>{student.name}</h3>
            <p>Student ID: {student.id}</p>
            <p>Department: {student.department}</p>
          </div>
        ))
      ) : (
        <p>No students found.</p>
      )}
    </div>
  );
}

export default StudentSearch;