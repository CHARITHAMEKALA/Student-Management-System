import Counter from "./components/Counter";
import Timer from "./components/Timer";
import FocusInput from "./components/FocusInput";
import "./App.css";

function App() {
  return (
    <div className="App">
      <h1>Day 23 - React Hooks Practice</h1>

      <Counter />
      <hr />

      <Timer />
      <hr />

      <FocusInput />
    </div>
  );
}

export default App;