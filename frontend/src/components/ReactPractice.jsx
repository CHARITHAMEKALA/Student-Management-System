import { useState } from "react";
import Welcome from "./Welcome";
import StudentCard from "./StudentCard";
import UseRefExample from "./UseRefExample";
import UseEffectExample from "./UseEffectExample";
import UnmountExample from "./UnmountExample";
import Counter from "./Counter";
import MarksCalculator from "./MarksCalculator";
import StudentSearch from "./StudentSearch";
import EventHandling from "./EventHandling";
import ClassLifecycleExample from "./ClassLifecycleExample";

function ReactPractice() {
  const [showComponent, setShowComponent] = useState(true);

  return (
    <div>
      <h1>Day-14 React Practice</h1>

      <Welcome />

      <StudentCard
        studentId="101"
        name="Charitha"
        department="ECE"
        marks={90}
      />

      <StudentCard
        studentId="102"
        name="Rahul"
        department="CSE"
        marks={85}
      />

      <UseRefExample />
      <Counter />
      <MarksCalculator />
      <StudentSearch />
      <EventHandling />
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

export default ReactPractice;
