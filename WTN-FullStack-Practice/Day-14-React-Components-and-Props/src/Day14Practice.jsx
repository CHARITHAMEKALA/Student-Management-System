import Welcome from "./Welcome";
import StudentCard from "./StudentCard";
import Counter from "./Counter";
import MarksCalculator from "./MarksCalculator";
import StudentSearch from "./StudentSearch";

function Day14Practice() {
  return (
    <div>
      <h1>Day-14 React Components and JSX Practice</h1>
      <Welcome />
      <StudentCard studentId="101" name="Charitha" department="ECE" marks={90} />
      <StudentCard studentId="102" name="Rahul" department="CSE" marks={85} />
      <Counter />
      <MarksCalculator />
      <StudentSearch />
    </div>
  );
}

export default Day14Practice;
