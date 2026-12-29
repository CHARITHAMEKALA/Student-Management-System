import { useRef, useState } from "react";

function UseRefExample() {
  const inputRef = useRef(null);
  const [message, setMessage] = useState("");

  const handleFocus = () => {
    inputRef.current.focus();
    setMessage("Input field focused successfully!");
  };

  const handleClear = () => {
    inputRef.current.value = "";
    setMessage("Input field cleared!");
  };

  return (
    <div>
      <h2>React useRef Example</h2>

      <input
        ref={inputRef}
        type="text"
        placeholder="Enter your name"
      />

      <br /><br />

      <button onClick={handleFocus}>
        Focus Input
      </button>

      <button onClick={handleClear}>
        Clear Input
      </button>

      <p>{message}</p>
    </div>
  );
}

export default UseRefExample;