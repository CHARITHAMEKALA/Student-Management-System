function StudentCard({ studentId, name, department, marks }) {
  return (
    <div>
      <h2>{name}</h2>
      <p>Student ID: {studentId}</p>
      <p>Department: {department}</p>
      <p>Marks: {marks}</p>
    </div>
  );
}

export default StudentCard;
