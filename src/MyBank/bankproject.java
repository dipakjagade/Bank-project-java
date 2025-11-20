package MyBank;
import java.sql.*;
import java.util.Scanner;

public class bankproject {

    String url = "jdbc:mysql://localhost:3306/dipakbank";
    String user = "root";
    String password = "Dipak@1195";
    Scanner sc = new Scanner(System.in);

  
    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, user, password);
    }


    void addCustomer() {
        System.out.println("Add customer");

        try (Connection conn = getConnection()) {

            String sql = "INSERT INTO customer (ac_no, cname, balance) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            System.out.print("Enter Account Number: ");
            int acc = sc.nextInt();

            System.out.print("Enter Name of Customer: ");
            String name = sc.next();

            System.out.print("Enter Balance: ");
            double bal = sc.nextDouble();

            ps.setInt(1, acc);
            ps.setString(2, name);
            ps.setDouble(3, bal);

            int rows = ps.executeUpdate();

            if (rows > 0) System.out.println("Record inserted successfully!");
            else System.out.println("Failed to insert record.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    
    public void creditMoney() {
        System.out.println("Credit money");

        try (Connection conn = getConnection()) {

            System.out.print("Enter Account Number: ");
            int accNo = sc.nextInt();

            System.out.print("Enter Amount to Deposit: ");
            double amount = sc.nextDouble();

            String checkQuery = "SELECT balance FROM customer WHERE ac_no = ?";
            PreparedStatement psCheck = conn.prepareStatement(checkQuery);
            psCheck.setInt(1, accNo);
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                double currentBalance = rs.getDouble("balance");
                double newBalance = currentBalance + amount;

                String updateQuery = "UPDATE customer SET balance = ? WHERE ac_no = ?";
                PreparedStatement psUpdate = conn.prepareStatement(updateQuery);
                psUpdate.setDouble(1, newBalance);
                psUpdate.setInt(2, accNo);

                psUpdate.executeUpdate();

                System.out.println("Amount credited successfully!");
                System.out.println("Updated Balance: " + newBalance);

            } else {
                System.out.println("Account not found!");
            }

        } catch (Exception e) {
            System.out.println("Error during credit operation!");
            e.printStackTrace();
        }
    }


    public void debitMoney() {
        System.out.println("Debit money");

        try (Connection conn = getConnection()) {

            System.out.print("Enter Account Number: ");
            int accNo = sc.nextInt();

            System.out.print("Enter Amount to Withdraw: ");
            double amount = sc.nextDouble();

            String checkQuery = "SELECT balance FROM customer WHERE ac_no = ?";
            PreparedStatement psCheck = conn.prepareStatement(checkQuery);
            psCheck.setInt(1, accNo);
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                double currentBalance = rs.getDouble("balance");

                if (currentBalance >= amount) {
                    double newBalance = currentBalance - amount;

                    String updateQuery = "UPDATE customer SET balance = ? WHERE ac_no = ?";
                    PreparedStatement psUpdate = conn.prepareStatement(updateQuery);
                    psUpdate.setDouble(1, newBalance);
                    psUpdate.setInt(2, accNo);
                    psUpdate.executeUpdate();

                    System.out.println("Amount debited successfully!");
                    System.out.println("Updated Balance: " + newBalance);

                } else {
                    System.out.println("Insufficient balance!");
                }

            } else {
                System.out.println("Account not found!");
            }

        } catch (Exception e) {
            System.out.println("Error during debit operation!");
            e.printStackTrace();
        }
    }

  
    public void checkBalance() {
        System.out.println("Check Balance");

        try (Connection conn = getConnection()) {

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM customer");

            System.out.println("Acc_No   Name      Balance");
            System.out.println("-------------------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("ac_no") + "   " +
                        rs.getString("cname") + "   " +
                        rs.getDouble("balance")
                );
            }

        } catch (Exception e) {
            System.out.println("Error showing balance!");
            e.printStackTrace();
        }
    }
}
