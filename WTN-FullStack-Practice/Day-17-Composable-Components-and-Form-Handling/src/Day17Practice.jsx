import StudentRegistrationForm from "./StudentRegistrationForm";
import UncontrolledStudentRegistrationForm from "./UncontrolledStudentRegistrationForm";

function Day17Practice() {
  return (
    <div>
      <h1>Day-17 Composable Components and Form Handling</h1>

      <h2>Controlled Student Registration Form</h2>
      <StudentRegistrationForm />

      <hr />

      <h2>Uncontrolled Student Registration Form</h2>
      <UncontrolledStudentRegistrationForm />
    </div>
  );
}

export default Day17Practice;
