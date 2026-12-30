let studentId: number = 101;
let studentName: string = "Charitha";
let department: string = "ECE";
let marks: number[] = [85, 90, 95];

function displayStudent(id: number, name: string, dept: string, scores: number[]): void {
    console.log("Student ID:", id);
    console.log("Student Name:", name);
    console.log("Department:", dept);
    console.log("Marks:", scores);
    console.log("Average:", scores.reduce((a, b) => a + b, 0) / scores.length);
}

displayStudent(studentId, studentName, department, marks);
