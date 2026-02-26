import java.util.Scanner;
class Account {
    int acc_no;
    double balance;
    void input(Scanner sc) {
        System.out.println("Enter Account Number:");
        acc_no = sc.nextInt();
        System.out.println("Enter Balance:");
        balance = sc.nextDouble();
    }
    void show() {
        System.out.println("Account No: " + acc_no);
        System.out.println("Balance: " + balance);
    }
}
class Person extends Account {
    String name;
    long aadhaar_no;
    void input(Scanner sc) {
        System.out.println("Enter Name:");
        name = sc.next();
        System.out.println("Enter Aadhar Number:");
        aadhaar_no = sc.nextLong();
        super.input(sc);
    }
    void show() {
        System.out.println("Name: " + name);
        System.out.println("Aadhar No: " + aadhaar_no);
        super.show();
    }
}
public class PersonAccount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Person p[] = new Person[3];
        for (int i = 0; i < 3; i++) {
            System.out.println("\nEnter details of Person " + (i + 1));
            p[i] = new Person();
            p[i].input(sc);
        }
        System.out.println("\n--- Person Details ---");
        for (int i = 0; i < 3; i++) {
            System.out.println("\nPerson " + (i + 1));
            p[i].show();
        }
        sc.close();
    }
}