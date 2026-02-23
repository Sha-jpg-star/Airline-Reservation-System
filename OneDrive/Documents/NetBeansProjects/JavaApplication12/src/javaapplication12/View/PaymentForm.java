
package javaapplication12.View;

import javax.swing.JOptionPane;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import javaapplication12.DAO.PaymentDAO;
import javaapplication12.Model.Payment;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Statement;
import javax.swing.table.TableRowSorter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import java.text.SimpleDateFormat;



public class PaymentForm extends javax.swing.JFrame {
    PaymentDAO dao = new PaymentDAO();
    DefaultTableModel model;

    public PaymentForm() {
        initComponents();
        cmbflightid();
        cmbPassengerId();
        cmbookingId();
        loadPaymentTable();
        
    }

    

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        pn = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        method = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        paymentTable = new javax.swing.JTable();
        txtSearch = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jButton10 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        txtPaymentId = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        amount = new javax.swing.JTextField();
        jButton6 = new javax.swing.JButton();
        cmbflightid = new javax.swing.JComboBox<>();
        pid = new javax.swing.JComboBox<>();
        bid = new javax.swing.JComboBox<>();
        date = new com.toedter.calendar.JDateChooser();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 255, 153));
        jPanel1.setMinimumSize(new java.awt.Dimension(1000, 800));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Flight ID :");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 80, 20));

        jLabel2.setText("Passenger ID :");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, 80, 20));

        jLabel3.setText("Booking ID : ");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 210, 100, 20));

        jLabel5.setText("Payment ID :");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 90, 140, 30));

        jLabel6.setText("Payment Date :");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 140, 140, 20));

        jLabel7.setText("Passenger name :");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 180, 120, 20));
        jPanel1.add(pn, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 170, 170, 30));

        jLabel8.setText("Payment Method :");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 220, 130, 20));
        jPanel1.add(method, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 210, 170, 30));

        jButton1.setBackground(new java.awt.Color(0, 204, 51));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Add");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, -1, -1));

        jButton2.setBackground(new java.awt.Color(0, 204, 51));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Update");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 260, -1, -1));

        jButton3.setBackground(new java.awt.Color(0, 204, 51));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Delete");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, -1, -1));

        jButton4.setBackground(new java.awt.Color(0, 204, 51));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Clear");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 310, 80, -1));

        paymentTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Payment ID ", "Flight ID", "Booking ID", "Passenger ID ", "Payment Date", "Passenger Name", "Payment Method", "Amount"
            }
        ));
        paymentTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                paymentTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(paymentTable);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 400, 850, 240));

        txtSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSearchActionPerformed(evt);
            }
        });
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchKeyReleased(evt);
            }
        });
        jPanel1.add(txtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 360, 240, 30));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel10.setText("Payment");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 30, 80, 30));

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
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, -1, -1));
        jPanel1.add(txtPaymentId, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 90, 170, 30));

        jLabel12.setText("Amount :");
        jPanel1.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 260, 110, 30));
        jPanel1.add(amount, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 260, 170, 30));

        jButton6.setBackground(new java.awt.Color(0, 153, 51));
        jButton6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Gen Bill");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 333, 150, 50));

        cmbflightid.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel1.add(cmbflightid, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 100, 150, 30));

        pid.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel1.add(pid, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 152, 150, 30));

        bid.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel1.add(bid, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 202, 150, 30));
        jPanel1.add(date, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 130, 170, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 891, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 668, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
java.util.Date selectedDate = date.getDate();
java.sql.Date date = null;

if (selectedDate != null) {
    date = new java.sql.Date(selectedDate.getTime());
}

Payment p = new Payment(
        txtPaymentId.getText(),
        cmbflightid.getSelectedItem().toString(),
        bid.getSelectedItem().toString(),
        pid.getSelectedItem().toString(),
        date,                
        pn.getText(),
        method.getText(),
        Double.parseDouble(amount.getText())
);

if (dao.addPayment(p)) {
    JOptionPane.showMessageDialog(this, "Payment Added");
    loadPaymentTable();
    clearForm();
}


    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
java.util.Date selectedDate = date.getDate();
java.sql.Date date = null;
if (selectedDate != null) {
    date = new java.sql.Date(selectedDate.getTime());
}

Payment p = new Payment(
    txtPaymentId.getText(),
    cmbflightid.getSelectedItem().toString(),
    bid.getSelectedItem().toString(),
    pid.getSelectedItem().toString(),
    date,           // <-- corrected
    pn.getText(),
    method.getText(),
    Double.parseDouble(amount.getText())
);

if (dao.updatePayment(p)) {
    JOptionPane.showMessageDialog(this, "Payment Updated");
    loadPaymentTable();
    clearForm();
}
 
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
if(dao.deletePayment(txtPaymentId.getText())) {
            JOptionPane.showMessageDialog(this, "Payment Deleted");
            loadPaymentTable();
            clearForm();
        }     
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
txtPaymentId.setText("");
        date.setDate(null);
        pn.setText("");
        method.setText("");
        amount.setText("");
        cmbflightid.setSelectedIndex(0);
        pid.setSelectedIndex(0);
        bid.setSelectedIndex(0);     
    }//GEN-LAST:event_jButton4ActionPerformed

    private void paymentTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_paymentTableMouseClicked
    

    int row = paymentTable.getSelectedRow();

    if (row >= 0) {

        txtPaymentId.setText(paymentTable.getValueAt(row, 0).toString());
        cmbflightid.setSelectedItem(paymentTable.getValueAt(row, 1).toString());
        bid.setSelectedItem(paymentTable.getValueAt(row, 2).toString());
        pid.setSelectedItem(paymentTable.getValueAt(row, 3).toString());

       
        try {
            java.util.Date d = new java.text.SimpleDateFormat("yyyy-MM-dd")
                    .parse(paymentTable.getValueAt(row, 4).toString());
            date.setDate(d);
        } catch (Exception e) {
            date.setDate(null);
        }

        pn.setText(paymentTable.getValueAt(row, 5).toString());
        method.setText(paymentTable.getValueAt(row, 6).toString());
        amount.setText(paymentTable.getValueAt(row, 7).toString());
    }


    }//GEN-LAST:event_paymentTableMouseClicked

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchActionPerformed

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
  DefaultTableModel model = (DefaultTableModel) paymentTable.getModel();
TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
paymentTable.setRowSorter(sorter);


sorter.setRowFilter(RowFilter.regexFilter(txtSearch.getText()));       

    }//GEN-LAST:event_txtSearchKeyReleased

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        logout link = new logout();
        link.setVisible(true);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        Dashboard link = new Dashboard();
        link.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed

    if(txtPaymentId.getText().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please select a payment first!");
        return;
    }

    try {
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String dateStr = (date.getDate() != null) ? sdf.format(date.getDate()) : "";

        StringBuilder bill = new StringBuilder();
        bill.append("-------- PAYMENT BILL --------\n");
        bill.append("Payment ID: ").append(txtPaymentId.getText()).append("\n");
        bill.append("Flight ID: ").append(cmbflightid.getSelectedItem().toString()).append("\n");
        bill.append("Booking ID: ").append(bid.getSelectedItem().toString()).append("\n");
        bill.append("Passenger ID: ").append(pid.getSelectedItem().toString()).append("\n");
        bill.append("Passenger Name: ").append(pn.getText()).append("\n");
        bill.append("Payment Date: ").append(dateStr).append("\n");
        bill.append("Payment Method: ").append(method.getText()).append("\n");
        bill.append("Amount: Rs.").append(amount.getText()).append("\n");
        bill.append("-------------------------------\n");
        bill.append("Thank you for booking with us!\n");

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Bill");
        fileChooser.setSelectedFile(new File("PaymentBill_" + txtPaymentId.getText() + ".txt"));

        int userSelection = fileChooser.showSaveDialog(this);
        if(userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            FileWriter writer = new FileWriter(fileToSave);
            writer.write(bill.toString());
            writer.close();

            JOptionPane.showMessageDialog(this, "Bill saved successfully at: " + fileToSave.getAbsolutePath());
        }

    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this, "Error saving bill: " + ex.getMessage());
    }


    }//GEN-LAST:event_jButton6ActionPerformed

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
            java.util.logging.Logger.getLogger(Payment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Payment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Payment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Payment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PaymentForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField amount;
    private javax.swing.JComboBox<String> bid;
    private javax.swing.JComboBox<String> cmbflightid;
    private com.toedter.calendar.JDateChooser date;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField method;
    private javax.swing.JTable paymentTable;
    private javax.swing.JComboBox<String> pid;
    private javax.swing.JTextField pn;
    private javax.swing.JTextField txtPaymentId;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables

    private void loadPaymentTable() {
        List<Payment> list = dao.getAllPayments();
        model = (DefaultTableModel) paymentTable.getModel();
        model.setRowCount(0); 
        for(Payment p : list) {
            model.addRow(new Object[]{p.getPaymentId(), p.getFlightId(), p.getBookingId(), p.getPassengerId(), 
                                      p.getPaymentDate(), p.getPassengerName(), p.getPaymentMethod(), p.getAmount()});
    }

}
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
  
  
  private void cmbPassengerId() {
           try {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT pid FROM passengers";
        PreparedStatement pst = con.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        pid.removeAllItems(); 
        pid.addItem("-- Select Passenger ID --");

        while (rs.next()) {
            pid.addItem(rs.getString("pid"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    }  
  private void cmbookingId() {
           try {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT bookingId FROM booking";
        PreparedStatement pst = con.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        bid.removeAllItems(); 
        bid.addItem("-- Select Booking ID --");

        while (rs.next()) {
            bid.addItem(rs.getString("bookingId"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    } 
   private void clearForm() {
    txtPaymentId.setText("");                  
    cmbflightid.setSelectedIndex(0);           
    bid.setSelectedIndex(0);                   
    pid.setSelectedIndex(0);                  
    date.setDate(null);                       
    pn.setText("");                             
    method.setText("");                            
    amount.setText("");                        
}

}
