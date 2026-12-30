import { useEffect } from "react";

function withLogger(WrappedComponent) {
  function WithLogger(props) {
    useEffect(() => {
      console.log(`${WrappedComponent.name} component rendered`);
    });

    return <WrappedComponent {...props} />;
  }

  WithLogger.displayName = `withLogger(${WrappedComponent.name})`;

  return WithLogger;
}

export default withLogger;
