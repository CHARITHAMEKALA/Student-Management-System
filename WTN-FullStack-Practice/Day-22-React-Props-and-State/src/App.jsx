import StudentCard from "./components/StudentCard";
import Counter from "./components/Counter";
import MarksCalculator from "./components/MarksCalculator";
import StudentSearch from "./components/StudentSearch";
import "./App.css";

function App() {
  return (
    <div className="app">
      <h1>Student Management System</h1>

      <StudentCard
        studentId="101"
        studentName="Charitha"
        department="ECE"
        marks={95}
      />

      <StudentCard
        studentId="102"
        studentName="Rahul"
        department="CSE"
        marks={88}
      />

      <Counter />

      <MarksCalculator />

      <StudentSearch />
    </div>
  );
}

export default App;