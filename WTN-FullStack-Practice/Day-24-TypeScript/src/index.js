"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
let studentId = 101;
let studentName = "Charitha";
let department = "ECE";
let marks = [85, 90, 95];
function displayStudent(id, name, dept, scores) {
    console.log("Student ID:", id);
    console.log("Student Name:", name);
    console.log("Department:", dept);
    console.log("Marks:", scores);
    console.log("Average:", scores.reduce((a, b) => a + b, 0) / scores.length);
}
displayStudent(studentId, studentName, department, marks);
//# sourceMappingURL=index.js.map