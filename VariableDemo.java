class Employee {
    // Instance variables (declared inside the class, outside any method)
    // Each object gets its own copy, and they have default values (e.g., 0, null)
    String name;
    double baseSalary;

    Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    void calculateTotalSalary(double bonusPercentage) {
        // 'bonusPercentage' and 'totalSalary' are local variables
        // They exist ONLY inside calculateTotalSalary() and must be initialized before use
        double bonusAmount = baseSalary * (bonusPercentage / 100);
        double totalSalary = baseSalary + bonusAmount;

        System.out.println("Employee: " + name);
        System.out.println("Base Salary (Instance): " + baseSalary);
        System.out.println("Bonus (Local): " + bonusAmount);
        System.out.println("Total Salary: " + totalSalary);
        System.out.println("---------------------------");
    }
}

public class VariableDemo {
    public static void main(String[] args) {
        // 'emp1' and 'emp2' are local reference variables inside main()
        Employee emp1 = new Employee("Samiul", 40000);
        Employee emp2 = new Employee("Tania", 50000);

        emp1.calculateTotalSalary(10); // 10% bonus
        emp2.calculateTotalSalary(15); // 15% bonus
    }
}