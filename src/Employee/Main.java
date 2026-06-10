package Employee;

public class Main {
    public static void main(String[] args) {
        Employee employee1 = new Employee("Jane Doe", 30, 3000, "Providence");
        Employee employee2 = new Employee("John Smith", 34, 4000, "Seattle");
        employee1.raiseSalary(100);
        System.out.println(employee1.salary);
        System.out.println(employee2.salary);
    }
}
