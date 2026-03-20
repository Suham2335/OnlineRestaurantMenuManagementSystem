package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import pojos.MenuItem;

public class MenuItemDatabase {

    private String DRIVER = "com.mysql.cj.jdbc.Driver";
    private String HOST = "localhost";
    private int PORT = 3306;
    private String USER = "root";
    private String PASS = "suham2335.";
    private String DB = "restaurant_db";
    private String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB;

    
    public List<MenuItem> all() {
    	System.out.println("Method called");

        Connection conn;
        String sql = "SELECT * FROM menu_item";
        PreparedStatement ps;
        ResultSet rs;

        List<MenuItem> items = null;

        try {
            Class.forName(DRIVER);
            conn = DriverManager.getConnection(URL, USER, PASS);

            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            items = new ArrayList<MenuItem>();

            while (rs.next()) {
                MenuItem item = new MenuItem();
                item.setItemId(rs.getInt("item_id"));
                item.setName(rs.getString("name"));
                item.setDescription(rs.getString("description"));
                item.setPrice(rs.getDouble("price"));
                item.setAvailable(rs.getBoolean("available"));

                items.add(item);
            }

            conn.close();
            System.out.println("Connection Closed Successfully");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        return items;
    }
    
    // =========================
    // SEARCH MENU ITEM
    // =========================
    public MenuItem search(int id) {

        Connection conn;
        String sql = "SELECT * FROM menu_item WHERE item_id=?";
        PreparedStatement ps;
        ResultSet rs;

        MenuItem item = null;

        try {
            Class.forName(DRIVER);
            conn = DriverManager.getConnection(URL, USER, PASS);

            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            rs = ps.executeQuery();

            while (rs.next()) {
                item = new MenuItem();
                item.setItemId(id);
                item.setName(rs.getString("name"));
                item.setDescription(rs.getString("description"));
                item.setPrice(rs.getDouble("price"));
                item.setAvailable(rs.getBoolean("available"));
            }

            conn.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        return item;
    }

   
    public boolean save(MenuItem item) {

        Connection conn;
        PreparedStatement ps;
        String sql = "INSERT INTO menu_item VALUES (?, ?, ?, ?, ?, ?)";

        boolean result;

        try {
            Class.forName(DRIVER);
            conn = DriverManager.getConnection(URL, USER, PASS);

            ps = conn.prepareStatement(sql);
            ps.setInt(1, item.getItemId());
            ps.setString(2, item.getName());
            ps.setString(3, item.getDescription());
            ps.setDouble(4, item.getPrice());
            ps.setBoolean(5, item.isAvailable());
            ps.setInt(6, item.getCategoryId()); // IMPORTANT

            ps.executeUpdate();

            conn.close();
            System.out.println("Inserted Successfully");

            result = true;

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            result = false;
        }

        return result;
    }

    
    public boolean update(MenuItem item) {

        Connection conn;
        PreparedStatement ps;

        String sql = "UPDATE menu_item SET name=?, description=?, price=?, available=?, category_id=? WHERE item_id=?";

        boolean result;

        try {
            Class.forName(DRIVER);
            conn = DriverManager.getConnection(URL, USER, PASS);

            ps = conn.prepareStatement(sql);

            ps.setString(1, item.getName());
            ps.setString(2, item.getDescription());
            ps.setDouble(3, item.getPrice());
            ps.setBoolean(4, item.isAvailable());
            ps.setInt(5, item.getCategoryId());
            ps.setInt(6, item.getItemId());

            ps.executeUpdate();

            conn.close();
            System.out.println("Updated Successfully");

            result = true;

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            result = false;
        }

        return result;
    }

   
    public boolean delete(int id) {

        Connection conn;
        PreparedStatement ps;

        String sql = "DELETE FROM menu_item WHERE item_id=?";

        boolean result;

        try {
            Class.forName(DRIVER);
            conn = DriverManager.getConnection(URL, USER, PASS);

            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();

            conn.close();
            System.out.println("Deleted Successfully");

            result = true;

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            result = false;
        }

        return result;
    }
}
