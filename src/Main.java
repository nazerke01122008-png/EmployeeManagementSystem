
public class Main {
    public static void main(String[] args) {

        Employee[] employees = new Employee[3];

        // First employee
        employees[0] = new Employee();
        employees[0].setFirstName("Ali");
        employees[0].setLastName("Smith");
        employees[0].setSalary(2500);

        // Second employee
        employees[1] = new Employee("John", "Brown", 3000);

        // Third employee
        employees[2] = new Employee();
        employees[2].setFirstName("Sara");
        employees[2].setLastName("Green");
        employees[2].setSalary(3500);

        // Display all employees
        for (int i = 0; i < employees.length; i++) {
            System.out.println(employees[i]);
        }
    }
}
