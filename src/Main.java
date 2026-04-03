import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Employee.printCompanyInfo();

        int count = 0;
        while (true) {
            try {
                System.out.print("Хэдэн ажилтан бүртгэх вэ? ");
                count = input.nextInt();
                if (count > 0) break;
                System.out.println("Ажилчны тоо 0-ээс их байх ёстой!");
            } catch (InputMismatchException e) {
                System.out.println("Алдаа: Зөвхөн бүхэл тоо оруулна уу!");
                input.nextLine();             }
        }
        input.nextLine(); 
        for (int i = 1; i <= count; i++) {
            System.out.println("\n--- " + i + "-р ажилтны мэдээллийг оруулна уу ---");

            String lastName = "";
            while (lastName.trim().isEmpty()) {
                System.out.print("Овог: ");
                lastName = input.nextLine();
                if (lastName.trim().isEmpty()) System.out.println("Мэдээлэл дутуу байна! Овог оруулна уу.");
            }

            String firstName = "";
            while (firstName.trim().isEmpty()) {
                System.out.print("Нэр: ");
                firstName = input.nextLine();
                if (firstName.trim().isEmpty()) System.out.println("Мэдээлэл дутуу байна! Нэр оруулна уу.");
            }

            int age = 0;
            while (true) {
                try {
                    System.out.print("Нас: ");
                    age = input.nextInt();
                    if (age > 17 && age < 60) break;
                    System.out.println("Нас 18-60-ийн хооронд байх ёстой!");
                } catch (InputMismatchException e) {
                    System.out.println("Алдаа: Насыг тоогоор оруулна уу!");
                    input.nextLine();
                }
            }
            input.nextLine(); // Buffer

            System.out.print("Албан тушаал: ");
            String position = input.nextLine();

            double rate = 0;
            while (true) {
                try {
                    System.out.print("Цагийн хөлс: ");
                    rate = input.nextDouble();
                    if (rate >= 0) break;
                    System.out.println("Цалин 0-ээс бага байж болохгүй!");
                } catch (InputMismatchException e) {
                    System.out.println("Алдаа: Тоо оруулна уу!");
                    input.nextLine();
                }
            }

            int hours = 0;
            while (true) {
                try {
                    System.out.print("Ажилласан цаг: ");
                    hours = input.nextInt();
                    if (hours >= 0) break;
                    System.out.println("Цаг 0-ээс бага байж болохгүй!");
                } catch (InputMismatchException e) {
                    System.out.println("Алдаа: Тоо оруулна уу!");
                    input.nextLine();
                }
            }
            input.nextLine(); // Buffer

            Employee emp = new Employee(firstName, lastName, age, position, rate, hours);
            emp.displayInfo();
        }

        System.out.println("\nБүртгэл амжилттай дууслаа.");
        input.close();
    }
}