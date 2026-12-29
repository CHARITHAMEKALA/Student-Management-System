import { useState } from "react";

function MarksCalculator() {
  const [marks1, setMarks1] = useState("");
  const [marks2, setMarks2] = useState("");
  const [marks3, setMarks3] = useState("");

  const total =
    Number(marks1) + Number(marks2) + Number(marks3);

  const average = total / 3;

  const result =
    average >= 40 ? "Pass" : "Fail";

  return (
    <div>
      <h2>Student Marks Calculator</h2>

      <input
        type="number"
        placeholder="Subject 1 Marks"
        value={marks1}
        onChange={(e) => setMarks1(e.target.value)}
      />

      <br /><br />

      <input
        type="number"
        placeholder="Subject 2 Marks"
        value={marks2}
        onChange={(e) => setMarks2(e.target.value)}
      />

      <br /><br />

      <input
        type="number"
        placeholder="Subject 3 Marks"
        value={marks3}
        onChange={(e) => setMarks3(e.target.value)}
      />

      <h3>Total Marks: {total}</h3>
      <h3>Average: {average.toFixed(2)}</h3>
      <h3>Result: {result}</h3>
    </div>
  );
}

export default MarksCalculator;