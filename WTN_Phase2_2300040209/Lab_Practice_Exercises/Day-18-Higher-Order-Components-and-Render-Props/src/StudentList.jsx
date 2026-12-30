function StudentList({ students }) {
  return (
    <div>
      <h2>Student List</h2>

      {students.map((student) => (
        <p key={student.studentId}>
          {student.studentId} - {student.studentName} - {student.department}
        </p>
      ))}
    </div>
  );
}

export default StudentList;
