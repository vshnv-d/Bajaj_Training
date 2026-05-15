package com.training.org;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class CustomerDao {

    // 1. Add Customer
    public void addCustomer(Customer c) throws Exception {
        Connection con = DbCon.getConnection();
        String sql = "INSERT INTO customer VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, c.custId);
        ps.setString(2, c.custName);
        ps.setString(3, c.custAddress);
        ps.setString(4, c.custMobile);

        ps.executeUpdate();
        System.out.println("Customer Added Successfully");
    }
    

    // Add Bill
    public void addBill(Bill b) throws Exception {
        Connection con = DbCon.getConnection();
        String sql = "INSERT INTO bill VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, b.billId);
        ps.setInt(2, b.custId);
        ps.setString(3, b.product);
        ps.setInt(4, b.quantity);
        ps.setDouble(5, b.totalAmount);

        ps.executeUpdate();
    }

    // 2. Display Customers
    public void displayCustomers() throws Exception {
        Connection con = DbCon.getConnection();
        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM customer");

        while (rs.next()) {
            System.out.println(
                rs.getInt(1) + " " +
                rs.getString(2) + " " +
                rs.getString(3) + " " +
                rs.getString(4)
            );
        }
    }

    // 3. Find Customer
    public void findCustomer(int id) throws Exception {
        Connection con = DbCon.getConnection();

        String sql = "SELECT * FROM customer WHERE custId=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Found: " + rs.getString("custName"));
        } else {
            System.out.println("Customer Not Found");
        }
    }

    // 5. Most Valuable Customers
    public void mostValuableCustomers() throws Exception {
        Connection con = DbCon.getConnection();

        String sql = "SELECT c.custName, SUM(b.totalAmount) AS total " +
                     "FROM customer c JOIN bill b ON c.custId=b.custId " +
                     "GROUP BY c.custId ORDER BY total DESC";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            System.out.println(rs.getString(1) + " -> " + rs.getDouble(2));
        }
    }
}
