import { useState } from "react";

function StudentSearch() {
  const [search, setSearch] = useState("");

  const students = [
    { id: 101, name: "Charitha", department: "ECE" },
    { id: 102, name: "Rahul", department: "CSE" },
    { id: 103, name: "Priya", department: "IT" },
    { id: 104, name: "Arjun", department: "EEE" },
  ];

  const filteredStudents = students.filter((student) =>
    student.name.toLowerCase().includes(search.toLowerCase())
  );

  return (
    <div className="student-card">
      <h2>Student Search</h2>

      <input
        type="text"
        placeholder="Search student by name"
        value={search}
        onChange={(e) => setSearch(e.target.value)}
      />

      {filteredStudents.length > 0 ? (
        filteredStudents.map((student) => (
          <p key={student.id}>
            {student.id} - {student.name} - {student.department}
          </p>
        ))
      ) : (
        <p>No student found</p>
      )}
    </div>
  );
}

export default StudentSearch;