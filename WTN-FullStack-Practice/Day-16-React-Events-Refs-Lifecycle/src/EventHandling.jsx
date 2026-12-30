import { useState } from "react";

function EventHandling() {
  const [name, setName] = useState("");
  const [message, setMessage] = useState("");
  const [submittedName, setSubmittedName] = useState("");

  // onClick event
  const handleClick = () => {
    setMessage("Button clicked successfully!");
  };

  // onChange event
  const handleChange = (event) => {
    setName(event.target.value);
  };

  // onSubmit event
  const handleSubmit = (event) => {
    event.preventDefault();
    setSubmittedName(name);
  };

  return (
    <div>
      <h2>React Event Handling</h2>

      <button onClick={handleClick}>
        Click Me
      </button>

      <p>{message}</p>

      <form onSubmit={handleSubmit}>
        <input
          type="text"
          placeholder="Enter your name"
          value={name}
          onChange={handleChange}
          required
        />

        <button type="submit">Submit</button>
      </form>

      {submittedName && (
        <h3>Welcome, {submittedName}!</h3>
      )}
    </div>
  );
}

export default EventHandling;