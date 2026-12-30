type StudentId = number | string;

enum Department {
    ECE = "Electronics",
    CSE = "Computer Science",
    EEE = "Electrical"
}

function displayStudentDetails(id: StudentId, name: string, department: Department): void {
    console.log("Student ID:", id);
    console.log("Student Name:", name);
    console.log("Department:", department);
}

displayStudentDetails(103, "Charitha", Department.ECE);
displayStudentDetails("ST104", "Rahul", Department.CSE);
