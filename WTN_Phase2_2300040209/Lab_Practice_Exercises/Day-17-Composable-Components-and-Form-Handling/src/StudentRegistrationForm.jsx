import { useState } from "react";

function StudentRegistrationForm() {
  const [student, setStudent] = useState({
    studentName: "",
    rollNumber: "",
    email: "",
    department: "",
    gender: ""
  });

  const [submittedStudent, setSubmittedStudent] = useState(null);
  const [error, setError] = useState("");

  const handleChange = (event) => {
    const { name, value } = event.target;
    setStudent({ ...student, [name]: value });
  };

  const handleSubmit = (event) => {
    event.preventDefault();

    if (!/^[A-Za-z0-9-]{3,15}$/.test(student.rollNumber)) {
      setError("Roll Number must be 3-15 characters (letters, numbers or hyphens).");
      setSubmittedStudent(null);
      return;
    }

    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(student.email)) {
      setError("Please enter a valid email address.");
      setSubmittedStudent(null);
      return;
    }

    setError("");
    setSubmittedStudent(student);
  };

  return (
    <div>
      <h2>Student Registration Form</h2>

      <form onSubmit={handleSubmit}>
        <input name="studentName" placeholder="Student Name" value={student.studentName} onChange={handleChange} required />
        <br /><br />

        <input name="rollNumber" placeholder="Roll Number" value={student.rollNumber} onChange={handleChange} required />
        <br /><br />

        <input type="email" name="email" placeholder="Email" value={student.email} onChange={handleChange} required />
        <br /><br />

        <select name="department" value={student.department} onChange={handleChange} required>
          <option value="">Select Department</option>
          <option value="ECE">ECE</option>
          <option value="CSE">CSE</option>
          <option value="IT">IT</option>
          <option value="EEE">EEE</option>
        </select>
        <br /><br />

        <select name="gender" value={student.gender} onChange={handleChange} required>
          <option value="">Select Gender</option>
          <option value="Female">Female</option>
          <option value="Male">Male</option>
          <option value="Other">Other</option>
        </select>
        <br /><br />

        <button type="submit">Register Student</button>
      </form>

      {error && <p style={{ color: "red" }}>{error}</p>}

      {submittedStudent && (
        <div>
          <h3>Registered Student Details</h3>
          <p>Name: {submittedStudent.studentName}</p>
          <p>Roll Number: {submittedStudent.rollNumber}</p>
          <p>Email: {submittedStudent.email}</p>
          <p>Department: {submittedStudent.department}</p>
          <p>Gender: {submittedStudent.gender}</p>
        </div>
      )}
    </div>
  );
}

export default StudentRegistrationForm;
