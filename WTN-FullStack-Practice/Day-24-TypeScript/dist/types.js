var Department;
(function (Department) {
    Department["ECE"] = "Electronics";
    Department["CSE"] = "Computer Science";
    Department["EEE"] = "Electrical";
})(Department || (Department = {}));
function displayStudentDetails(id, name, department) {
    console.log("Student ID:", id);
    console.log("Student Name:", name);
    console.log("Department:", department);
}
displayStudentDetails(103, "Charitha", Department.ECE);
displayStudentDetails("ST104", "Rahul", Department.CSE);
export {};
//# sourceMappingURL=types.js.map