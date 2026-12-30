import { useState } from "react";

function Counter({ render }) {
  const [count, setCount] = useState(0);

  return (
    <div>
      {render(count, () => setCount(count + 1))}
    </div>
  );
}

function RenderPropsExample() {
  return (
    <div>
      <h2>Render Props Example</h2>

      <Counter
        render={(count, increment) => (
          <div>
            <h3>Count: {count}</h3>
            <button onClick={increment}>Increment</button>
          </div>
        )}
      />
    </div>
  );
}

export default RenderPropsExample;
