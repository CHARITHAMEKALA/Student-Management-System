function StudentDetails({ studentId, name, department, marks }) {
  return (
    <section>
      <h2>Student Details</h2>
      <p>Student ID: {studentId}</p>
      <p>Name: {name}</p>
      <p>Department: {department}</p>
      <p>Marks: {marks}</p>
    </section>
  );
}

export default StudentDetails;