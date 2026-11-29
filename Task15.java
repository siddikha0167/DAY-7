import java.sql.*;

import java.util.*;

public class Task15 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/college";

        String username = "root";

        String password = "Admin@123";

        LinkedHashSet<String> students = new LinkedHashSet<>();

        try {

            Connection con = DriverManager.getConnection( url, username, password);

            System.out.println("Database Connected Successfully!");

            String selectQuery =  "SELECT student_name FROM students ORDER BY student_id";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(selectQuery);

            while (rs.next()) {

                students.add(rs.getString("student_name"));}

            System.out.println("\nStudent Names: " + students);

            int choice;

            do {

                System.out.println("\n===== STUDENT NAME MANAGEMENT =====");

                System.out.println("1. Display Student Names");

                System.out.println("2. Search Student Name");

                System.out.println("3. Add Student Name");

                System.out.println("4. Remove Student Name");

                System.out.println("5. Count Unique Student Names");

                System.out.println("6. Exit");

                System.out.print("Enter your choice: ");

                choice = sc.nextInt();

                sc.nextLine();

                switch (choice) {

                    case 1:

                        System.out.println("\nStudent Names:");

                        for (String name : students) {

                            System.out.println(name);

                        }

                        break;

                    case 2:

                        System.out.print("Enter student name to search: ");

                        String search = sc.nextLine();

                        if (students.contains(search)) {

                            System.out.println("Student Found!");

                        } else {

                            System.out.println("Student Not Found!");

                        }

                        break;

                    case 3:

                        System.out.print("Enter new student name: ");

                        String newName = sc.nextLine();

                        if (!students.contains(newName)) {

                            String insertQuery =  "INSERT INTO students(student_name) VALUES(?)";

                            PreparedStatement ps =  con.prepareStatement(insertQuery);

                            ps.setString(1, newName);

                            ps.executeUpdate();

                            students.add(newName);

                            System.out.println("Student Added Successfully!");

                            ps.close();

                        } else {

                            System.out.println("Student Name Already Exists!");

                        }

                        break;

                    case 4:

                        System.out.print("Enter student name to remove: ");

                        String remove = sc.nextLine();

                        if (students.remove(remove)) {

                            System.out.println("Student Removed Successfully!");

                        } else {

                            System.out.println("Student Not Found!");

                        }

                        break;

                    case 5:

                        System.out.println( "Total Unique Student Names: " + students.size());

                        break;

                    case 6:

                        System.out.println("Program Exited!");

                        break;

                    default:

                        System.out.println("Invalid Choice!");

                }

            } while (choice != 6);

            rs.close();

            st.close();

            con.close();

            sc.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

}