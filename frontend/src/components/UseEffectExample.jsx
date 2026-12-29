import { useEffect, useState } from "react";

function UseEffectExample() {
  const [count, setCount] = useState(0);
  const [message, setMessage] = useState("Component is mounted");

  // ComponentDidMount equivalent
  useEffect(() => {
    console.log("Component Mounted");

    // ComponentWillUnmount equivalent
    return () => {
      console.log("Component Unmounted");
    };
  }, []);

  // ComponentDidUpdate equivalent
  useEffect(() => {
    if (count > 0) {
      setMessage(`Count updated to ${count}`);
      console.log("Component Updated");
    }
  }, [count]);

  return (
    <div>
      <h2>React Lifecycle using useEffect</h2>

      <h3>Count: {count}</h3>

      <button onClick={() => setCount(count + 1)}>
        Increase Count
      </button>

      <p>{message}</p>
    </div>
  );
}

export default UseEffectExample;