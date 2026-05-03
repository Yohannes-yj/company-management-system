package company;

public class Employee {
    protected String name;
    protected int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }
    public double calculateBonus() {
        return 1000.0;
       }
       public final int getId() {
        return id;
       }
       public static void companyPolicy() {
        System.out.println("Company policy: Standard Employee policy: Work 9 to 5.");
       }
}