import { useRef, useState } from "react";

function UseRefExample() {
  const inputRef = useRef(null);
  const [message, setMessage] = useState("");

  const handleFocus = () => {
    inputRef.current.focus();
    setMessage("Input field focused successfully!");
  };

  const handleRead = () => {
    setMessage("Entered Value: " + inputRef.current.value);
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

      <button onClick={handleFocus}>Focus Input</button>
      <button onClick={handleRead}>Read Value</button>
      <button onClick={handleClear}>Clear Input</button>

      <p>{message}</p>
    </div>
  );
}

export default UseRefExample;
