import withLogger from "./withLogger";
import StudentList from "./StudentList";
import CourseList from "./CourseList";
import RenderPropsExample from "./RenderPropsExample";

const LoggedStudentList = withLogger(StudentList);
const LoggedCourseList = withLogger(CourseList);

const students = [
  { studentId: 101, studentName: "Charitha", department: "ECE" },
  { studentId: 102, studentName: "Rahul", department: "CSE" },
  { studentId: 103, studentName: "Priya", department: "IT" }
];

const courses = [
  { courseId: 1, courseName: "Java" },
  { courseId: 2, courseName: "React JS" },
  { courseId: 3, courseName: "Spring Boot" }
];

function Day18Practice() {
  return (
    <div>
      <h1>Day 18 - Higher Order Components and Render Props</h1>

      <h2>Higher Order Component Example</h2>
      <LoggedStudentList students={students} />
      <LoggedCourseList courses={courses} />

      <hr />

      <RenderPropsExample />

      <hr />

      <h2>Component Comparison</h2>
      <p><b>Normal Component:</b> A component that directly renders UI.</p>
      <p><b>Higher Order Component:</b> A function that takes a component and returns an enhanced component.</p>
      <p><b>Render Props:</b> A technique where a component receives a function as a prop to control rendering.</p>
    </div>
  );
}

export default Day18Practice;
