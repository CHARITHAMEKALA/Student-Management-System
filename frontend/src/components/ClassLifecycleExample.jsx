import { Component } from "react";

class ClassLifecycleExample extends Component {
  constructor(props) {
    super(props);
    this.state = { count: 0 };
  }

  componentDidMount() {
    console.log("componentDidMount: Component mounted");
  }

  componentDidUpdate() {
    console.log("componentDidUpdate: Component updated");
  }

  componentWillUnmount() {
    console.log("componentWillUnmount: Component will unmount");
  }

  render() {
    return (
      <div>
        <h2>Class Component Lifecycle</h2>
        <h3>Count: {this.state.count}</h3>
        <button
          onClick={() => this.setState({ count: this.state.count + 1 })}
        >
          Update Count
        </button>
      </div>
    );
  }
}

export default ClassLifecycleExample;
