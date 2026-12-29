import React from "react";
import { createRoot } from "react-dom/client";
import ReactPractice from "./components/ReactPractice";

createRoot(document.getElementById("root")).render(
  <React.StrictMode>
    <ReactPractice />
  </React.StrictMode>
);
