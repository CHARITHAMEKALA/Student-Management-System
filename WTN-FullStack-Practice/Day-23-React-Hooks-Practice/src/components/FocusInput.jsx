import { useRef, useState } from "react";

function FocusInput() {
  const inputRef = useRef(null);
  const [message, setMessage] = useState("Click the button to focus input");

  const handleFocus = () => {
    inputRef.current.focus();
    setMessage("Input focused successfully!");
  };

  return (
    <div>
      <h2>useRef Hook - Focus Input</h2>

      <input
        ref={inputRef}
        type="text"
        placeholder="Enter your name"
        onFocus={() => setMessage("Input is active now!")}
      />

      <button type="button" onClick={handleFocus}>
        Focus Input
      </button>

      <p>{message}</p>
    </div>
  );
}

export default FocusInput;