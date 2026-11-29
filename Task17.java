import java.sql.*;
import java.util.*;
public class Task17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/companydb";
        String username = "root";
        String password = "Admin@123";
        TreeMap<Integer, Double> employeeMap = new TreeMap<>();
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected Successfully!");
            String selectQuery = "SELECT * FROM employees";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(selectQuery);
            while (rs.next()) {
                int id = rs.getInt("employee_id");
                String name = rs.getString("employee_name");
                String department = rs.getString("department");
                double salary = rs.getDouble("salary");
                employeeMap.put(id, salary);
            }
            System.out.println("\n===== EMPLOYEE SALARY RECORDS =====");
            for (Map.Entry<Integer, Double> entry :employeeMap.entrySet()) {
                System.out.println(
                    "Employee ID: " + entry.getKey() +
                    " Salary: " + entry.getValue()
                );
            }
            System.out.print("\nEnter Employee ID to search: ");
            int searchId = sc.nextInt();
            if (employeeMap.containsKey(searchId)) {
                System.out.println(
                    "Employee Salary: Rs." +
                    employeeMap.get(searchId)
                );
            } else {
                System.out.println("Employee Not Found!");
            }
            double highestSalary = Collections.max(employeeMap.values());
            double lowestSalary = Collections.min(employeeMap.values());
            System.out.println("\nHighest Salary: Rs." + highestSalary);
            System.out.println("Lowest Salary: Rs." + lowestSalary);
            double total = 0;
            for (double salary : employeeMap.values()) {
                total = total + salary;
            }
            double average = total / employeeMap.size();
            System.out.println("Average Salary: Rs." + average);
            System.out.println("\n===== EMPLOYEES ABOVE Rs.50000 =====");
            String highSalaryQuery = "SELECT * FROM employees WHERE salary > 50000";
            Statement st2 = con.createStatement();
            ResultSet rs2 = st2.executeQuery(highSalaryQuery);
            while (rs2.next()) {
                System.out.println(
                    rs2.getInt("employee_id") + " " +
                    rs2.getString("employee_name") + " " +
                    rs2.getString("department") + " " +
                    rs2.getDouble("salary")
                );
            }
            System.out.print("\nEnter Employee ID to update: ");
            int updateId = sc.nextInt();
            System.out.print("Enter New Salary: ");
            double newSalary = sc.nextDouble();
            String updateQuery ="UPDATE employees SET salary = ? WHERE employee_id = ?";
            PreparedStatement ps = con.prepareStatement(updateQuery);
            ps.setDouble(1, newSalary);
            ps.setInt(2, updateId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                employeeMap.put(updateId, newSalary);
                System.out.println("Salary Updated Successfully!");
            } else {
                System.out.println("Employee ID Not Found!");
            }
            System.out.println("\n===== FINAL EMPLOYEE SALARY RECORDS =====");
            for (Map.Entry<Integer, Double> entry :employeeMap.entrySet()) {
                System.out.println(
                    "Employee ID: " + entry.getKey() +
                    " Salary: " + entry.getValue()
                );
            }
            rs.close();
            rs2.close();
            st.close();
            st2.close();
            ps.close();
            con.close();
            sc.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
