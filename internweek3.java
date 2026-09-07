import java.io.*;
import java.util.*;

class Employee {
    int id;
    String name, dept;
    double salary;

    Employee(int i, String n, String d, double s) {
        id = i; name = n; dept = d; salary = s;
    }

    public String toString() {
        return id + "," + name + "," + dept + "," + salary;
    }
}

public class EmployeeManagementSystem {
    static ArrayList<Employee> employees = new ArrayList<>();

    static void save() throws IOException {
        FileWriter f = new FileWriter("employees.txt");
        for (Employee e : employees)
            f.write(e + "\n");
        f.close();
    }

    static void load() throws IOException {
        BufferedReader b = new BufferedReader(new FileReader("employees.txt"));
        String s;
        while ((s = b.readLine()) != null) {
            String[] x = s.split(",");
            employees.add(new Employee(
                Integer.parseInt(x[0]), x[1], x[2], Double.parseDouble(x[3])
            ));
        }
        b.close();
    }

    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Department: ");
            String dept = sc.nextLine();

            System.out.print("Salary: ");
            double salary = sc.nextDouble();

            if (id <= 0 || salary < 0)
                throw new IllegalArgumentException("Invalid input");

            employees.add(new Employee(id, name, dept, salary));
            save();

            System.out.println("\nEmployee saved!");
            employees.clear();
            load();

            System.out.println("\nEmployee Details:");
            for (Employee e : employees)
                System.out.println(e);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println("File error!");
        }
    }
}