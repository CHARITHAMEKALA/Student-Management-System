import { useRef, useState } from "react";

function UncontrolledStudentRegistrationForm() {
  const nameRef = useRef(null);
  const rollRef = useRef(null);
  const emailRef = useRef(null);
  const departmentRef = useRef(null);
  const genderRef = useRef(null);

  const [student, setStudent] = useState(null);
  const [error, setError] = useState("");

  const handleSubmit = (event) => {
    event.preventDefault();

    const rollNumber = rollRef.current.value;
    const email = emailRef.current.value;

    if (!/^[A-Za-z0-9-]{3,15}$/.test(rollNumber)) {
      setError("Roll Number must be 3-15 characters.");
      setStudent(null);
      return;
    }

    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
      setError("Please enter a valid email address.");
      setStudent(null);
      return;
    }

    setError("");

    setStudent({
      studentName: nameRef.current.value,
      rollNumber,
      email,
      department: departmentRef.current.value,
      gender: genderRef.current.value
    });
  };

  return (
    <div>
      <h2>Uncontrolled Student Registration Form</h2>

      <form onSubmit={handleSubmit}>
        <input ref={nameRef} placeholder="Student Name" required />
        <br /><br />

        <input ref={rollRef} placeholder="Roll Number" required />
        <br /><br />

        <input ref={emailRef} type="email" placeholder="Email" required />
        <br /><br />

        <select ref={departmentRef} defaultValue="" required>
          <option value="">Select Department</option>
          <option value="ECE">ECE</option>
          <option value="CSE">CSE</option>
          <option value="IT">IT</option>
          <option value="EEE">EEE</option>
        </select>
        <br /><br />

        <select ref={genderRef} defaultValue="" required>
          <option value="">Select Gender</option>
          <option value="Female">Female</option>
          <option value="Male">Male</option>
          <option value="Other">Other</option>
        </select>
        <br /><br />

        <button type="submit">Register Student</button>
      </form>

      {error && <p style={{ color: "red" }}>{error}</p>}

      {student && (
        <div>
          <h3>Registered Student Details</h3>
          <p>Name: {student.studentName}</p>
          <p>Roll Number: {student.rollNumber}</p>
          <p>Email: {student.email}</p>
          <p>Department: {student.department}</p>
          <p>Gender: {student.gender}</p>
        </div>
      )}
    </div>
  );
}

export default UncontrolledStudentRegistrationForm;
