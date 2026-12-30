function displayData<T>(data: T): void {
    console.log("Value:", data);
}

displayData<number>(100);
displayData<string>("TypeScript Generics");
displayData<boolean>(true);

function getFirst<T>(items: T[]): T | undefined {
    return items[0];
}

console.log("First number:", getFirst<number>([10, 20, 30]));
console.log("First name:", getFirst<string>(["Charitha", "Student"]));
