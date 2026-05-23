package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import config.Dbconfig;
import entity.Customer;

public class CustomerService {

    // INSERT CUSTOMER
    public void addCustomer(Customer customer) throws SQLException {

        String sql = "INSERT INTO customers(name, phone) VALUES (?, ?)";

        Connection conn = Dbconfig.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, customer.getName());
        ps.setString(2, customer.getPhone());

        ps.executeUpdate();

        ps.close();
        conn.close();
    }

    // FETCH ALL CUSTOMERS
    public List<Customer> getAllCustomers() throws SQLException {

        List<Customer> list = new ArrayList<>();

        String sql = "SELECT * FROM customers";

        Connection conn = Dbconfig.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            Customer customer = new Customer(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("phone")
            );
            list.add(customer);
        }

        rs.close();
        st.close();
        conn.close();

        return list;
    }
}
