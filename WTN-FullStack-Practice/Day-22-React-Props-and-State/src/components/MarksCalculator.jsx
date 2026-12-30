import { useState } from "react";

function MarksCalculator() {
  const [marks, setMarks] = useState(["", "", ""]);
  const [result, setResult] = useState(null);

  const handleChange = (index, value) => {
    const updatedMarks = [...marks];
    updatedMarks[index] = value;
    setMarks(updatedMarks);
    setResult(null);
  };

  const calculate = () => {
    if (marks.some((mark) => mark === "" || Number(mark) < 0 || Number(mark) > 100)) {
      alert("Enter valid marks between 0 and 100");
      return;
    }

    const total = marks.reduce((sum, mark) => sum + Number(mark), 0);
    const average = total / marks.length;

    setResult({
      total,
      average,
      status: marks.every((mark) => Number(mark) >= 35) ? "Pass" : "Fail",
    });
  };

  return (
    <div className="student-card">
      <h2>Marks Calculator</h2>

      {marks.map((mark, index) => (
        <p key={index}>
          Subject {index + 1}:{" "}
          <input
            type="number"
            min="0"
            max="100"
            value={mark}
            onChange={(e) => handleChange(index, e.target.value)}
          />
        </p>
      ))}

      <button onClick={calculate}>Calculate</button>

      {result && (
        <div>
          <p>Total: {result.total}</p>
          <p>Average: {result.average.toFixed(2)}</p>
          <p>Result: {result.status}</p>
        </div>
      )}
    </div>
  );
}

export default MarksCalculator;