class CollegeStudent {
    id;
    name;
    department;
    marks;
    constructor(id, name, department, marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }
    display() {
        console.log("ID:", this.id);
        console.log("Name:", this.name);
        console.log("Department:", this.department);
        console.log("Marks:", this.marks);
    }
}
const student = new CollegeStudent(102, "Charitha", "ECE", 95);
student.display();
export {};
//# sourceMappingURL=student.js.map