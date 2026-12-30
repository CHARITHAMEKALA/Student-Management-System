function StudentCard({ studentId, studentName, department, marks }) {
  return (
    <div className="student-card">
      <h2>Student Details</h2>
      <p><strong>Student ID:</strong> {studentId}</p>
      <p><strong>Student Name:</strong> {studentName}</p>
      <p><strong>Department:</strong> {department}</p>
      <p><strong>Marks:</strong> {marks}</p>
    </div>
  );
}

export default StudentCard;