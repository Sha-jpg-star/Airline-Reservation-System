
package javaapplication12.View;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import javaapplication12.DAO.BookingDAO;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javaapplication12.Model.Booking;


public class BookingForm extends javax.swing.JFrame {
BookingDAO bdao = new BookingDAO();
    DefaultTableModel model;
  
    public BookingForm() {
        initComponents();
           model = (DefaultTableModel) bookingTable.getModel();
        bdao.loadBookings(model);
   

   
   
        cmbflightid();
    }
 
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtAirline = new javax.swing.JTextField();
        txtOrigin = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtDestination = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        pe = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        ppn = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        bookingTable = new javax.swing.JTable();
        txtSearch = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jButton10 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        txtBookingId = new javax.swing.JTextField();
        pn = new javax.swing.JTextField();
        cmbflightid = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(153, 255, 153));
        jPanel1.setMinimumSize(new java.awt.Dimension(1000, 800));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Flight ID :");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 80, 20));

        jLabel2.setText("Airline :");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, 60, 20));

        jLabel3.setText("Origin Airport :");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 210, 100, 20));
        jPanel1.add(txtAirline, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 150, 150, 30));
        jPanel1.add(txtOrigin, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 200, 150, 30));

        jLabel4.setText("Destination Airport :");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 260, 110, 20));
        jPanel1.add(txtDestination, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 250, 150, 30));

        jLabel5.setText("Booking ID:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 110, 140, 30));

        jLabel6.setText("Passenger Name :");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 160, 140, 20));

        jLabel7.setText("Passenger Email :");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 210, 130, 20));
        jPanel1.add(pe, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 210, 170, 30));

        jLabel8.setText("Passenger Phone :");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 260, 130, 20));
        jPanel1.add(ppn, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 260, 170, 30));

        jButton1.setBackground(new java.awt.Color(0, 204, 51));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Add");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 300, -1, -1));

        jButton2.setBackground(new java.awt.Color(0, 204, 51));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Update");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 300, -1, -1));

        jButton3.setBackground(new java.awt.Color(0, 204, 51));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Delete");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 300, -1, -1));

        jButton4.setBackground(new java.awt.Color(0, 204, 51));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Clear");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 300, -1, -1));

        bookingTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Booking ID ", "Flight ID", "Airline", "Origin", "Destination", "Name", "Email", "Phone"
            }
        ));
        bookingTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bookingTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(bookingTable);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 400, 780, 320));

        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchKeyReleased(evt);
            }
        });
        jPanel1.add(txtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 360, 240, 30));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel10.setText("Booking");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 30, 90, 30));

        jLabel11.setText("Search :");
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 360, 70, 30));

        jButton10.setText("Log Out");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 30, -1, -1));

        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton5.setText("Back to Dashboard");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        txtBookingId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBookingIdActionPerformed(evt);
            }
        });
        jPanel1.add(txtBookingId, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 102, 170, 30));
        jPanel1.add(pn, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 152, 170, 30));

        cmbflightid.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbflightid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbflightidActionPerformed(evt);
            }
        });
        jPanel1.add(cmbflightid, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 100, 150, 30));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 830, 770));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtBookingIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBookingIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBookingIdActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
   try {
        Booking b = new Booking(
            txtBookingId.getText(),
            cmbflightid.getSelectedItem().toString(),
            txtAirline.getText(),
            txtOrigin.getText(),
            txtDestination.getText(),
            pn.getText(),
           pe.getText(),
            ppn.getText()
        );

        bdao.addBooking(b);
        bdao.loadBookings(model);
        clearFields();

        
        JOptionPane.showMessageDialog(
            this,
            "Booking successfully added!",
            "Success",
            JOptionPane.INFORMATION_MESSAGE
        );

    } catch (Exception e) {

        
        JOptionPane.showMessageDialog(
            this,
            "Booking add failed!\n" + e.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
   
    }//GEN-LAST:event_jButton1ActionPerformed

    private void bookingTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bookingTableMouseClicked
       int row = bookingTable.getSelectedRow();
        txtBookingId.setText(bookingTable.getValueAt(row, 0).toString());
        cmbflightid.setSelectedItem(bookingTable.getValueAt(row, 1).toString());
        txtAirline.setText(bookingTable.getValueAt(row, 2).toString());
        txtOrigin.setText(bookingTable.getValueAt(row, 3).toString());
        txtDestination.setText(bookingTable.getValueAt(row, 4).toString());
        pn.setText(bookingTable.getValueAt(row, 5).toString());
        pe.setText(bookingTable.getValueAt(row, 6).toString());
        ppn.setText(bookingTable.getValueAt(row, 7).toString());
    }//GEN-LAST:event_bookingTableMouseClicked

    private void cmbflightidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbflightidActionPerformed
      
    }//GEN-LAST:event_cmbflightidActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        cmbflightid.setSelectedIndex(0);
        txtBookingId.setText("");
        txtAirline.setText("");
        txtOrigin.setText("");
        txtDestination.setText("");
        pn.setText("");
        pe.setText("");
        ppn.setText("");
        
    }//GEN-LAST:event_jButton4ActionPerformed

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
       DefaultTableModel model = (DefaultTableModel) bookingTable.getModel();
TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
bookingTable.setRowSorter(sorter);


sorter.setRowFilter(RowFilter.regexFilter(txtSearch.getText()));
    }//GEN-LAST:event_txtSearchKeyReleased

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
      try {
        Booking b = new Booking(
            txtBookingId.getText(),
            cmbflightid.getSelectedItem().toString(),
            txtAirline.getText(),
            txtOrigin.getText(),
            txtDestination.getText(),
            pn.getText(),
            pe.getText(),
            ppn.getText()
        );

       
        bdao.updateBooking(b);

        
        bdao.loadBookings((DefaultTableModel) bookingTable.getModel());

        
        clearFields();

       
        JOptionPane.showMessageDialog(this, "Booking successfully updated!", "Success", JOptionPane.INFORMATION_MESSAGE);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Booking update failed!\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
   int option = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this booking?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
    if(option == JOptionPane.YES_OPTION) {
        try {
            bdao.deleteBooking(txtBookingId.getText());

            // Reload table
            bdao.loadBookings((DefaultTableModel) bookingTable.getModel());

            clearFields();

            JOptionPane.showMessageDialog(this, "Booking successfully deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, "Booking delete failed!\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
 

    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
 Dashboard link = new Dashboard();
        link.setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
 logout link = new logout();
        link.setVisible(true);
               // TODO add your handling code here:
    }//GEN-LAST:event_jButton10ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(BookingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BookingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BookingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BookingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new BookingForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable bookingTable;
    private javax.swing.JComboBox<String> cmbflightid;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField pe;
    private javax.swing.JTextField pn;
    private javax.swing.JTextField ppn;
    private javax.swing.JTextField txtAirline;
    private javax.swing.JTextField txtBookingId;
    private javax.swing.JTextField txtDestination;
    private javax.swing.JTextField txtOrigin;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables

    private void cmbflightid() {
           try {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT flight_id FROM flights";
        PreparedStatement pst = con.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        cmbflightid.removeAllItems(); 
        cmbflightid.addItem("-- Select Flight ID --");

        while (rs.next()) {
            cmbflightid.addItem(rs.getString("flight_id"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    }

    private void clearFields() {
        cmbflightid.setSelectedIndex(0);
        txtBookingId.setText("");
        txtAirline.setText("");
        txtOrigin.setText("");
        txtDestination.setText("");
        pn.setText("");
        pe.setText("");
        ppn.setText("");
    }

   private void bookingTable() {

    DefaultTableModel model = (DefaultTableModel) bookingTable.getModel();
    model.setRowCount(0); // clear table

    List<Booking> bookings = bdao.getAllBookings(); 

    for (Booking b : bookings) {
        model.addRow(new Object[] {
            b.getBookingId(),
            b.getFlightId(),
            b.getAirline(),
            b.getOrigin(),
            b.getDestination(),
            b.getPassengerName(),
            b.getPassengerEmail(),
            b.getPassengerPhone()
        });
    }
}

}
