import java.util.*;
class Employee {
int id;
String name;
double basicSalary;
double tax;
Employee(int id, String name, double basicSalary) {
this.id = id;
this.name = name;
this.basicSalary = basicSalary;
this.tax = basicSalary * 0.1; // 10% tax deduction
}
double calculateNetSalary() {
return basicSalary - tax;
}
public String toString() {
return id + " | " + name + " | " + basicSalary + " | " + calculateNetSalary();
}
}
public class Index {
static List<Employee> employees = new ArrayList<>();
static Scanner scanner = new Scanner(System.in);
public static void main(String[] args) {
while (true) {
System.out.println("\n===== Employee Payroll System =====");
System.out.println("1. Add Employee");
System.out.println("2. View Employees");
System.out.println("3. Search Employee by ID");
System.out.println("4. Remove Employee by ID");
System.out.println("5. Exit");
System.out.print("Enter your choice: ");
if (!scanner.hasNextInt()) {
System.out.println("Invalid input! Please enter a valid number.");
scanner.next(); // Consume invalid input
continue;
}
int choice = scanner.nextInt();
scanner.nextLine(); // Consume newline

switch (choice) {
case 1:
addEmployee();
break;


case 2:
viewEmployees();
break;
case 3:
searchEmployee();
break;
case 4:
removeEmployee();
break;
case 5:
System.out.println("Exiting Employee Payroll System...");
scanner.close();
return;
default:
System.out.println("Invalid choice! Please enter a number between 1 and 5.");
}
}
}
static void addEmployee() {
System.out.println("\n=== Add Employee ===");
System.out.print("Enter Employee ID: ");


while (!scanner.hasNextInt()) {
System.out.println("Invalid input! Please enter a valid number.");
scanner.next();
}
int id = scanner.nextInt();
scanner.nextLine(); // Consume newline
for (Employee emp : employees) {
if (emp.id == id) {
System.out.println("Error: Employee ID already exists!");
return;
}
}
System.out.print("Enter Name: ");
String name = scanner.nextLine();
System.out.print("Enter Basic Salary: ");
while (!scanner.hasNextDouble()) {
System.out.println("Invalid input! Please enter a valid salary.");
scanner.next();
}

double salary = scanner.nextDouble();
scanner.nextLine(); // Consume newline

Employee emp = new Employee(id, name, salary);
employees.add(emp);
System.out.println("Employee added successfully!");
}
static void viewEmployees() {
System.out.println("\n=== Employee List ===");
if (employees.isEmpty()) {
System.out.println("No employees found!");
return;
}
System.out.println("ID | Name | Basic Salary | Net Salary");
for (Employee emp : employees) {
System.out.println(emp);
}
}
static void searchEmployee() {
System.out.print("\nEnter Employee ID to search: ");
while (!scanner.hasNextInt()) {
System.out.println("Invalid input! Please enter a valid number.");
scanner.next();
}


int id = scanner.nextInt();
scanner.nextLine(); // Consume newline
for (Employee emp : employees) {
if (emp.id == id) {
System.out.println("Employee Found: " + emp);
return;
}
}
System.out.println("Employee not found!");
}
static void removeEmployee() {
System.out.print("\nEnter Employee ID to remove: ");
while (!scanner.hasNextInt()) {
System.out.println("Invalid input! Please enter a valid number.");
scanner.next();
}
int id = scanner.nextInt();
scanner.nextLine(); // Consume newline
Iterator<Employee> iterator = employees.iterator();
while (iterator.hasNext()) {
if (iterator.next().id == id) {
iterator.remove();

System.out.println("Employee removed successfully!");
return;
}
}
System.out.println("Employee not found!");
}
}