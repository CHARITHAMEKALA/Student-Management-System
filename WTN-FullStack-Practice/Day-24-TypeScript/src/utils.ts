export function calculateTotal(marks: number[]): number {
    return marks.reduce((total, mark) => total + mark, 0);
}

export function greetStudent(name: string): string {
    return `Welcome, ${name}!`;
}
