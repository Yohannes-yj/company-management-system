package company;

class Manager extends Employee {
    string department;

    public Manager(String name, int id, String department) {
        super(name, id);
        this.department = department;
    }
    @Override
    public double calculateBonus() {
        return super.calculateBonus() + 4000.0;

}
    public static void companypolicy() {
        System.out.println("Manager policy: Ensure team meets deadlines.");
    }
    class Developer extends Employee {
        string programmingLanguage;
        public Developer(String name, int id, String programmingLanguage) {
            super(name, id);
            this.programmingLanguage = programmingLanguage;
        }
    }
    class SeniorDeveloper extends Developer {
        public SeniorDeveloper(String name, int id, String programmingLanguage) {
            super(name, id, programmingLanguage);
        }
    
    }
    final class Executive extends Manager {
        public Executive(String name, int id, String department) {
            super(name, id, department);
        }
    }
    class Intern extends Employee{}
    public class MainSystem {
    public static void main(String[] args) {
        System.out.println("--- Mini Project #2 Execution ---");

        Manager mgr = new Manager("Alice", 101, "IT");
        System.out.println("Manager: " + mgr.name + ", ID: " + mgr.getId()); 
        System.out.println("Manager Bonus: $" + mgr.calculateBonus()); 

        SeniorDeveloper dev = new SeniorDeveloper("Bob", 102, "Java");
        System.out.println("Dev: " + dev.name + ", Language: " + dev.programmingLanguage);
        
        System.out.println("\n--- Method Hiding Demonstration ---");
        Employee.companyPolicy(); 
        Manager.companyPolicy();  

        System.out.println("\n--- Implicit super() Demonstration ---");
        Intern newIntern = new Intern(); 
    }
}
