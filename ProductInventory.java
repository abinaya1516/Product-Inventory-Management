package javaproject;
import java.sql.*;
import java.util.Scanner;



public class ProductInventory {
	static final String url = "jdbc:mysql://localhost:3306/inventoryd";
    static final String user = "root";
    static final String pass = "";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== PRODUCT INVENTORY MENU ===");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addProduct(sc);
                case 2 -> viewProducts();
                case 3 -> updateProduct(sc);
                case 4 -> deleteProduct(sc);
                case 5 -> {
                    System.out.println("Thank you!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid Option!");
            }
        }
    }

    // Add Product
    public static void addProduct(Scanner sc) {
        try (Connection con = DriverManager.getConnection(url, user, pass)) {

            System.out.print("Enter Product Name: ");
            sc.nextLine();
            String name = sc.nextLine();

            System.out.print("Enter Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();

            System.out.print("Enter Category: ");
            sc.nextLine();
            String category = sc.nextLine();

            String sql = "INSERT INTO products(name, price, quantity, category) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, name);
            pst.setDouble(2, price);
            pst.setInt(3, qty);
            pst.setString(4, category);

            pst.executeUpdate();
            System.out.println("Product Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Product List
    public static void viewProducts() {
        try (Connection con = DriverManager.getConnection(url, user, pass)) {
            String sql = "SELECT * FROM products";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n=== PRODUCT LIST ===");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("product_id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getDouble("price") + " | " +
                    rs.getInt("quantity") + " | " +
                    rs.getString("category")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update Product
    public static void updateProduct(Scanner sc) {
        try (Connection con = DriverManager.getConnection(url, user, pass)) {

            System.out.print("Enter Product ID to Update: ");
            int id = sc.nextInt();

            System.out.print("Enter New Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter New Quantity: ");
            int qty = sc.nextInt();

            String sql = "UPDATE products SET price=?, quantity=? WHERE product_id=?";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setDouble(1, price);
            pst.setInt(2, qty);
            pst.setInt(3, id);

            pst.executeUpdate();
            System.out.println("Product Updated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Product
    public static void deleteProduct(Scanner sc) {
        try (Connection con = DriverManager.getConnection(url, user, pass)) {

            System.out.print("Enter Product ID to Delete: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM products WHERE product_id=?";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, id);
            pst.executeUpdate();

            System.out.println("Product Deleted!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

