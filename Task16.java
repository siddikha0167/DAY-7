import java.sql.*;import java.util.*;
class Product {
    int productId;
    String productName;
    double price;
    int stock;
    Product(int productId, String productName,
            double price, int stock) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.stock = stock;
    }
    public void display() {
        System.out.println(productId + "  " +productName + "  " +price + "  " +stock);
    }
}
public class Task16 {
       public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/shoppingdb";
        String username = "root";
        String password = "Admin@123";
        ArrayList<Product> productList = new ArrayList<>();
        HashMap<Integer, Double> priceMap = new HashMap<>();
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected Successfully!");
            String selectQuery = "SELECT * FROM products";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(selectQuery);
            while (rs.next()) {
                int id = rs.getInt("productId");
                String name = rs.getString("productName");
                double price = rs.getDouble("price");
                int stock = rs.getInt("stock");
                Product p = new Product(id, name, price, stock);
                productList.add(p);
                priceMap.put(id, price);
            }
            System.out.println("\n===== ALL PRODUCTS =====");
            for (Product p : productList) {
                p.display();
            }
            System.out.print("\nEnter Product ID to search: ");
            int searchId = sc.nextInt();
            if (priceMap.containsKey(searchId)) {
                System.out.println("Product Price: Rs." + priceMap.get(searchId));
            } else {
                System.out.println("Product Not Found!");
            }
            System.out.println("\n===== PRODUCTS ABOVE Rs.5000 =====");
            for (Product p : productList) {
                if (p.price > 5000) {
                    p.display();
                }
            }
            System.out.print("\nEnter Product ID to update: ");
            int updateId = sc.nextInt();
            System.out.print("Enter New Price: ");
            double newPrice = sc.nextDouble();
            String updateQuery ="UPDATE products SET price = ? WHERE productId = ?";
            PreparedStatement ps = con.prepareStatement(updateQuery);
            ps.setDouble(1, newPrice);
            ps.setInt(2, updateId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                boolean found = false;
                for (Product p : productList) {
                    if (p.productId == updateId) {
                        p.price = newPrice;
                        priceMap.put(updateId, newPrice);
                        found = true;
                        break;
                    }
                }
                if (found) {
                    System.out.println("Product Price Updated Successfully!");
                }
            } else {
                System.out.println("Product ID Not Found!");
            }
            System.out.println("\n===== FINAL PRODUCT LIST =====");
            for (Product p : productList) {
                p.display();
            }
            System.out.println("\n===== FINAL PRICE MAP =====");
            System.out.println(priceMap);
            rs.close();
            st.close();
            ps.close();
            con.close();
            sc.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
