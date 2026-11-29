import java.sql.*;
import java.util.*;

class Order {
    int orderId;
    String customerName, productName, orderStatus;
    double totalAmount;

    Order(int id, String customer, String product, double amount, String status) {
        orderId = id;
        customerName = customer;
        productName = product;
        totalAmount = amount;
        orderStatus = status;
    }

    void display() {
        System.out.println(orderId + " " + customerName + " " +
            productName + " " + totalAmount + " " + orderStatus);
    }
}

public class Task19{
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/shopping";
        String user = "root", pass = "your_password";

        LinkedHashMap<Integer, Order> orderMap = new LinkedHashMap<>();
        LinkedList<Order> pendingList = new LinkedList<>();

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM orders");

            while (rs.next()) {
                Order o = new Order(
                    rs.getInt("order_id"),
                    rs.getString("customer_name"),
                    rs.getString("product_name"),
                    rs.getDouble("total_amount"),
                    rs.getString("order_status")
                );

                orderMap.put(o.orderId, o);

                if (o.orderStatus.equalsIgnoreCase("Pending"))
                    pendingList.add(o);
            }

            System.out.println("\nALL ORDERS");
            for (Order o : orderMap.values())
                o.display();

            System.out.println("\nPENDING ORDERS");
            for (Order o : pendingList)
                o.display();

            if (!pendingList.isEmpty()) {
                Order o = pendingList.removeFirst();

                String query = "UPDATE orders SET order_status=? WHERE order_id=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, "Processed");
                ps.setInt(2, o.orderId);

                if (ps.executeUpdate() > 0) {
                    o.orderStatus = "Processed";
                    System.out.println("\nOrder Processed Successfully!");
                    o.display();
                } else {
                    pendingList.addFirst(o);
                    System.out.println("Order Processing Failed!");
                }
                ps.close();
            } else {
                System.out.println("\nNo Pending Orders!");
            }

            System.out.println("\nREMAINING PENDING ORDERS");
            for (Order o : pendingList)
                o.display();

            rs.close();
            st.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}