import http from "node:http";

const server = http.createServer((req, res) => {
  res.setHeader("Content-Type", "application/json");

  if (req.url === "/") {
    res.end(JSON.stringify({ message: "Welcome to Day 20 Node.js Server!" }));
  } else if (req.url === "/students") {
    res.end(JSON.stringify([
      { id: 1, name: "Charitha", course: "React" },
      { id: 2, name: "Student 2", course: "Node.js" }
    ]));
  } else {
    res.statusCode = 404;
    res.end(JSON.stringify({ error: "Route not found" }));
  }
});

server.listen(3000, () => {
  console.log("Node.js server running at http://localhost:3000");
});
