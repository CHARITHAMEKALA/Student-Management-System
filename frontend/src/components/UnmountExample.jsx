import { useEffect } from "react";

function UnmountExample() {
  useEffect(() => {
    console.log("Component Mounted");

    const timer = setInterval(() => {
      console.log("Timer is running...");
    }, 2000);

    return () => {
      clearInterval(timer);
      console.log("Component Unmounted - Timer Cleaned Up");
    };
  }, []);

  return (
    <div>
      <h2>React Component Cleanup Example</h2>
      <p>Timer is running. Click Hide Component to test cleanup.</p>
    </div>
  );
}

export default UnmountExample;