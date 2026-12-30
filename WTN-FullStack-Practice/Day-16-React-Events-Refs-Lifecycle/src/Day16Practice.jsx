import { useState } from "react";
import EventHandling from "./EventHandling";
import UseRefExample from "./UseRefExample";
import ClassLifecycleExample from "./ClassLifecycleExample";
import UseEffectExample from "./UseEffectExample";
import UnmountExample from "./UnmountExample";

function Day16Practice() {
  const [showComponent, setShowComponent] = useState(true);

  return (
    <div>
      <h1>Day-16 React Events, Refs and Lifecycle</h1>
      <EventHandling />
      <UseRefExample />
      <ClassLifecycleExample />
      <UseEffectExample />

      <h2>Component Mount and Unmount</h2>
      <button onClick={() => setShowComponent(!showComponent)}>
        {showComponent ? "Hide Component" : "Show Component"}
      </button>
      {showComponent && <UnmountExample />}
    </div>
  );
}

export default Day16Practice;
