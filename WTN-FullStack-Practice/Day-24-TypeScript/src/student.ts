interface Student {
    id: number;
    name: string;
    department: string;
    marks: number;
}

class CollegeStudent implements Student {
    constructor(
        public id: number,
        public name: string,
        public department: string,
        public marks: number
    ) {}

    display(): void {
        console.log("ID:", this.id);
        console.log("Name:", this.name);
        console.log("Department:", this.department);
        console.log("Marks:", this.marks);
    }
}

const student = new CollegeStudent(102, "Charitha", "ECE", 95);
student.display();
