public class Employee {
    private String firstName;
    private String lastName;
    private int age;
    private String position;
    private double hourlyRate;
    private int workedHours;

    public Employee(String firstName, String lastName, int age, String position, double hourlyRate, int workedHours) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.position = position;
        this.hourlyRate = hourlyRate;
        this.workedHours = workedHours;
    }

    private double calculateBonus() {
        if (this.workedHours > 160) {
            return (this.workedHours - 160) * (this.hourlyRate * 1.5);
        }
        return 0;
    }

    private String getPerformanceLevel() {
        int level = workedHours / 20;
        switch (level) {
            case 10: case 9: case 8: return "Маш сайн";
            case 7: case 6: return "Сайн";
            default: return "Дундаж";
        }
    }

    public static void printCompanyInfo() {
        System.out.println("\n=== IT Solutions LLC Мэдээллийн систем ===");
    }

    public void displayInfo() {
        double totalSalary = (workedHours * hourlyRate) + calculateBonus();
        System.out.println("\n--- Ажилтны мэдээлэл ---");
        System.out.println("Нэр: " + lastName + " " + firstName);
        System.out.println("Нас: " + age);
        System.out.println("Албан тушаал: " + position);
        System.out.println("Гүйцэтгэл: " + getPerformanceLevel());
        System.out.println("Нийт цалин: " + totalSalary + "₮");
        System.out.println("-------------------------");
    }
}