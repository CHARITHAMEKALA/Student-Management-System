import StudentCard from "../../Day-14-React-Components-and-Props/src/StudentCard";

function StudentList() {
  const students = [
    { studentId: 101, name: "Charitha", department: "ECE", marks: 90 },
    { studentId: 102, name: "Rahul", department: "CSE", marks: 85 },
    { studentId: 103, name: "Priya", department: "IT", marks: 92 },
    { studentId: 104, name: "Arjun", department: "EEE", marks: 78 },
    { studentId: 105, name: "Sneha", department: "ECE", marks: 88 },
  ];

  return (
    <section>
      <h2>Student List</h2>

      {students.map((student) => (
        <StudentCard
          key={student.studentId}
          studentId={student.studentId}
          name={student.name}
          department={student.department}
          marks={student.marks}
        />
      ))}
    </section>
  );
}

export default StudentList;
