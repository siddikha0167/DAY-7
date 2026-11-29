import java.sql.*;
import java.util.*;
class Book {
    int bookId, availableCopies;
    String bookName, author, category;
    Book(int id, String name, String author, int copies, String category) {
        this.bookId = id;
        this.bookName = name;
        this.author = author;
        this.availableCopies = copies;
        this.category = category;
    }
    void display() {
        System.out.println(bookId+" "+bookName+" "+author+" "+
                           availableCopies+" "+category);
    }
}
public class Task18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/librarydb";
        String user = "root", pass = "Admin@123";
        ArrayList<Book> bookList = new ArrayList<>();
        HashSet<String> authorSet = new HashSet<>();
        try {
            Connection con = DriverManager.getConnection(url,user,pass);
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM books");
            while(rs.next()) {
                Book b = new Book(
                    rs.getInt("bookId"),
                    rs.getString("bookName"),
                    rs.getString("author"),
                    rs.getInt("availableCopies"),
                    rs.getString("category")
                );
                bookList.add(b);
                authorSet.add(b.author);
            }
            System.out.println("\nALL BOOKS");
            for(Book b : bookList) b.display();
            System.out.println("\nUNIQUE AUTHORS");
            for(String a : authorSet) System.out.println(a);
            System.out.print("\nEnter Book ID to search: ");
            int id = sc.nextInt();
            boolean found = false;
            for(Book b : bookList) {
                if(b.bookId == id) {
                    b.display();
                    found = true;
                    break;
                }
            }
            if(!found) System.out.println("Book Not Found");
            sc.nextLine();
            System.out.print("Enter category: ");
            String cat = sc.nextLine();
            for(Book b : bookList)
                if(b.category.equalsIgnoreCase(cat)) b.display();
            System.out.print("Enter Book ID to update: ");
            int uid = sc.nextInt();
            System.out.print("Enter new copies: ");
            int copies = sc.nextInt();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE books SET availableCopies=? WHERE bookId=?");
            ps.setInt(1,copies);
            ps.setInt(2,uid);
            if(ps.executeUpdate()>0) {
                for(Book b : bookList)
                    if(b.bookId==uid) b.availableCopies=copies;
                System.out.println("Updated Successfully");
            } else System.out.println("Book Not Found");
            System.out.print("Enter Book ID to delete: ");
            int did = sc.nextInt();
            PreparedStatement ps2 = con.prepareStatement(
                "DELETE FROM books WHERE bookId=?");
            ps2.setInt(1,did);
            if(ps2.executeUpdate()>0) {
                bookList.removeIf(b -> b.bookId==did);
                authorSet.clear();
                for(Book b : bookList) authorSet.add(b.author);
                System.out.println("Deleted Successfully");
            } else System.out.println("Book Not Found");
            System.out.println("\nFINAL BOOK LIST");
            for(Book b : bookList) b.display();
            System.out.println("\nFINAL UNIQUE AUTHORS");
            for(String a : authorSet) System.out.println(a);
            rs.close();
            st.close();
            ps.close();
            ps2.close();
            con.close();
            sc.close();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}
