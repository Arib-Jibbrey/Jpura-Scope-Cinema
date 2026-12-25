import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTable;
import java.sql.ResultSetMetaData;


public class EmployeeFunctions {
    
    public static void loadMovies(JTable table) {

        DefaultTableModel moviesTable = (DefaultTableModel) table.getModel();

        // Clear existing rows
        moviesTable.setRowCount(0);

        String sql = "SELECT * FROM movies";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                moviesTable.addRow(new Object[]{
                    rs.getString("movie_id"),
                    rs.getString("movie_name"),
                    rs.getString("release_date"),
                    rs.getString("genre"),
                    rs.getString("description")
                       
                });

            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public static void loadShows(JTable table){
        DefaultTableModel showsTable = (DefaultTableModel) table.getModel();

        // Clear existing rows
        showsTable.setRowCount(0);

        String sql = "SELECT * FROM shows";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                showsTable.addRow(new Object[]{
                    rs.getString("show_id"),
                    rs.getString("movie_id"),
                    rs.getString("show_date"),
                    rs.getString("show_time"),
                    rs.getString("price")
                       
                });

            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public static void loadSnacks(JTable table){
        DefaultTableModel snacksTable = (DefaultTableModel)table.getModel();
        
        //clear table
        snacksTable.setRowCount(0);
        
        String sql = "SELECT * FROM snacks";
        
        try(Connection con = DbConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery()) {
            
            while (rs.next()){
                snacksTable.addRow(new Object[]{
                    rs.getString("snack_id"),
                    rs.getString("snack_name"),
                    rs.getString("price")
                       
                });
                
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public static void loadBookings(JTable table, boolean filter, String id){
        DefaultTableModel bookingsTable = (DefaultTableModel) table.getModel();
        
        //clear table
        bookingsTable.setRowCount(0);
        
        //String id = txtFilterShow.getText();
        String sql;
        if(!filter){
            sql = "SELECT * FROM bookings";
        } else{
            sql = "SELECT * FROM bookings WHERE show_id = ?";
        }
        
        try(Connection con = DbConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(sql)) {
            
            ResultSet rs;
            if(filter){
                pst.setString(1, id);
                rs = pst.executeQuery();
                
                
            }
            else{
                rs = pst.executeQuery();   
            }
            
            while (rs.next()){
                bookingsTable.addRow(new Object[]{
                    rs.getString("booking_id"),
                    rs.getString("show_id"),
                    rs.getString("customer_id"),
                    rs.getString("seat_number"),
                    rs.getString("payment"),
                    rs.getString("payment_status"),
                    rs.getString("issued_status")
                });
                
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
        
    }
    
    public static void loadSnackRequests(JTable table) {

    DefaultTableModel snackRequests = (DefaultTableModel) table.getModel();

    // Clear existing rows
    snackRequests.setRowCount(0);

    String sql = "SELECT * FROM snacks_request";

    try (Connection con = DbConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql);
         ResultSet rs = pst.executeQuery()) {

        while (rs.next()) {

            snackRequests.addRow(new Object[]{
                rs.getInt("request_id"),
                rs.getInt("customer_id"),
                rs.getString("snack_name"),
                rs.getInt("quantity"),
                rs.getString("issued_status")
            });

        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}

    
    
public static void searchTable(String tableName, String columnName,JTextField searchField, JTable table) {

    String searchText = searchField.getText().trim();

    if (searchText.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Enter something to search!");
        return;
    }

    // Prevent SQL injection through table and column names
    if (!tableName.matches("[a-zA-Z0-9_]+") ||
        !columnName.matches("[a-zA-Z0-9_]+")) {

        JOptionPane.showMessageDialog(null, "Invalid table or column name!");
        return;
    }

    String sql = "SELECT * FROM `" + tableName + "` WHERE `" +
                 columnName + "` LIKE ?";

    try (Connection con = DbConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setString(1, "%" + searchText + "%");

        try (ResultSet rs = pst.executeQuery()) {

            DefaultTableModel model = new DefaultTableModel() {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return column != 0;
                }
            };

            ResultSetMetaData rsmd = rs.getMetaData();

            int columnCount = rsmd.getColumnCount();

            // Add column names
            for (int i = 1; i <= columnCount; i++) {
                model.addColumn(rsmd.getColumnName(i));
            }

            // Add matching records
            while (rs.next()) {

                Object[] row = new Object[columnCount];

                for (int i = 1; i <= columnCount; i++) {
                    row[i - 1] = rs.getObject(i);
                }

                model.addRow(row);
            }

            table.setModel(model);

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(null, "No matching records found!");
            }
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}
}


