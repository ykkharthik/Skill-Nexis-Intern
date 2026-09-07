import java.io.*;
import java.util.*;

public class ATM {
    static Scanner sc = new Scanner(System.in);
    static double balance = 5000;
    static ArrayList<String> history = new ArrayList<>();
    static final int PIN = 1234;

    static void save() throws IOException {
        FileWriter f = new FileWriter("atm.txt");
        f.write(balance + "\n");
        for (String s : history) f.write(s + "\n");
        f.close();
    }

    static void load() throws IOException {
        File f = new File("atm.txt");
        if (!f.exists()) return;
        BufferedReader b = new BufferedReader(new FileReader(f));
        balance = Double.parseDouble(b.readLine());
        String s;
        while ((s = b.readLine()) != null) history.add(s);
        b.close();
    }

    public static void main(String[] args) {
        try {
            load();

            System.out.print("Enter PIN: ");
            if (sc.nextInt() != PIN) {
                System.out.println("Invalid PIN");
                return;
            }

            int ch;
            do {
                System.out.println("\n1.Withdraw  2.Deposit  3.Balance  4.History  5.Exit");
                ch = sc.nextInt();

                switch (ch) {
                    case 1:
                        System.out.print("Amount: ");
                        double w = sc.nextDouble();
                        if (w <= 0 || w > balance) throw new Exception("Invalid amount");
                        balance -= w;
                        history.add("Withdraw: " + w);
                        System.out.println("Withdrawal successful");
                        break;

                    case 2:
                        System.out.print("Amount: ");
                        double d = sc.nextDouble();
                        if (d <= 0) throw new Exception("Invalid amount");
                        balance += d;
                        history.add("Deposit: " + d);
                        System.out.println("Deposit successful");
                        break;

                    case 3:
                        System.out.println("Balance: " + balance);
                        break;

                    case 4:
                        for (String s : history) System.out.println(s);
                        break;

                    case 5:
                        save();
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }
            } while (ch != 5);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}