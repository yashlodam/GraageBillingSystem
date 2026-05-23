package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import config.Dbconfig;
import entity.Invoice;

public class InvoiceService {

    // ADD INVOICE
    public void addInvoice(Invoice invoice) throws SQLException {

        String sql = "INSERT INTO invoices (customer_id, vehicle_id, service_id) VALUES (?, ?, ?)";

        try (Connection conn = Dbconfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, invoice.getCustomerId());
            ps.setInt(2, invoice.getVehicleId());
            ps.setInt(3, invoice.getServiceId());

            ps.executeUpdate();
        }
    }

    // GET ALL INVOICES
    public List<Invoice> getAllInvoices() throws SQLException {

        List<Invoice> list = new ArrayList<>();

        String sql = "SELECT invoice_id, customer_id, vehicle_id, service_id FROM invoices";

        try (Connection conn = Dbconfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Invoice invoice = new Invoice(
                        rs.getInt("invoice_id"),
                        rs.getInt("customer_id"),
                        rs.getInt("vehicle_id"),
                        rs.getInt("service_id")
                );
                list.add(invoice);
            }
        }

        return list;
    }
}
