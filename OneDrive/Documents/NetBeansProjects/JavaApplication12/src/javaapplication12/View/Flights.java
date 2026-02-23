
package javaapplication12.View;
import java.sql.Connection;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javaapplication12.DAO.FlightDAO;
import javaapplication12.View.DBConnection;

import javaapplication12.Model.Flight;
import javaapplication12.View.logout;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;

import javax.swing.table.TableRowSorter;
;


 

public class Flights extends javax.swing.JFrame {
private FlightDAO fdao; 
    
    public Flights() {
        initComponents();
       Connection conn = DBConnection.getConnection(); 
    fdao = new FlightDAO(conn);  

    loadFlightTable();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtFlightId = new javax.swing.JTextField();
        txtAirline = new javax.swing.JTextField();
        txtOrigin = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtDestination = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtAircraftModel = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtSeats = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        flightTable = new javax.swing.JTable();
        txtSearch = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jButton10 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        Ap = new javax.swing.JSpinner();
        Dpspain = new javax.swing.JSpinner();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 255, 153));
        jPanel1.setMinimumSize(new java.awt.Dimension(1000, 800));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Flight ID :");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 80, 20));

        jLabel2.setText("Airline :");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, 60, 20));

        jLabel3.setText("Origin Airport :");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 210, 100, 20));
        jPanel1.add(txtFlightId, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 100, 150, 30));
        jPanel1.add(txtAirline, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 150, 150, 30));
        jPanel1.add(txtOrigin, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 200, 150, 30));

        jLabel4.setText("Destination Airport :");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 260, 110, 20));
        jPanel1.add(txtDestination, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 250, 150, 30));

        jLabel5.setText("Departure Date & Time :");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 100, 140, 30));

        jLabel6.setText("Arrival Date and Time:");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 160, 140, 20));

        jLabel7.setText("Aircraft Model :");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 210, 130, 20));
        jPanel1.add(txtAircraftModel, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 210, 170, 30));

        jLabel8.setText("Seat Capacity :");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 260, 130, 20));
        jPanel1.add(txtSeats, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 260, 170, 30));

        jLabel9.setText("Status :");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 310, 110, 20));

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "active ", "inactive" }));
        jPanel1.add(cmbStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 310, 150, 30));

        jButton1.setBackground(new java.awt.Color(0, 204, 51));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Add");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 310, -1, -1));

        jButton2.setBackground(new java.awt.Color(0, 204, 51));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Update");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 310, -1, -1));

        jButton3.setBackground(new java.awt.Color(0, 204, 51));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Delete");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 310, -1, -1));

        jButton4.setBackground(new java.awt.Color(0, 204, 51));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Clear");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 310, -1, -1));

        flightTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Flight ID", "Airline", "Origin", "Destination", "Depart", "Arrive", "Aircraft", "Seats", "Status"
            }
        ));
        flightTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                flightTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(flightTable);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 400, 780, 240));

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
        jLabel10.setText("Flights");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 30, 70, 30));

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

        Ap.setModel(new javax.swing.SpinnerDateModel());
        jPanel1.add(Ap, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 152, 170, 30));

        Dpspain.setModel(new javax.swing.SpinnerDateModel());
        jPanel1.add(Dpspain, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 100, 170, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 836, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 668, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
try {
    SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
    int seats = Integer.parseInt(txtSeats.getText());

    Flight f = new Flight(
        txtFlightId.getText(),
        txtAirline.getText(),
        txtOrigin.getText(),
        txtDestination.getText(),
        sdf.format((Date) Dpspain.getValue()),
        sdf.format((Date) Ap.getValue()),
        txtAircraftModel.getText(),
        seats,
        cmbStatus.getSelectedItem().toString()
    );

    
    if(fdao.addFlight(f)){
        JOptionPane.showMessageDialog(null, "Flight Added Successfully!");
        loadFlightTable();
        clearFields();
    } else {
        JOptionPane.showMessageDialog(null, "Failed to Add Flight!");
    }

} catch(NumberFormatException ne) {
    JOptionPane.showMessageDialog(null, "Please enter a valid number for Seats!");
    txtSeats.requestFocus();
} catch(Exception ex) {
    ex.printStackTrace();
}


    }//GEN-LAST:event_jButton1ActionPerformed

    private void flightTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_flightTableMouseClicked
int row = flightTable.getSelectedRow();
        txtFlightId.setText(flightTable.getValueAt(row, 0).toString());
        txtAirline.setText(flightTable.getValueAt(row, 1).toString());
        txtOrigin.setText(flightTable.getValueAt(row, 2).toString());
        txtDestination.setText(flightTable.getValueAt(row, 3).toString());
        try {
            Dpspain.setValue(new SimpleDateFormat("HH:mm").parse(flightTable.getValueAt(row, 4).toString()));
        } catch (ParseException ex) {
            Logger.getLogger(Flights.class.getName()).log(Level.SEVERE, null, ex);
        }
        try {
            Ap.setValue(new SimpleDateFormat("HH:mm").parse(flightTable.getValueAt(row, 5).toString()));
        } catch (ParseException ex) {
            Logger.getLogger(Flights.class.getName()).log(Level.SEVERE, null, ex);
        }
        txtAircraftModel.setText(flightTable.getValueAt(row, 6).toString());
        txtSeats.setText(flightTable.getValueAt(row, 7).toString());
        cmbStatus.setSelectedItem(flightTable.getValueAt(row, 8).toString());

    
    
    
    }//GEN-LAST:event_flightTableMouseClicked

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
 txtFlightId.setText("");
    txtAirline.setText("");
    txtOrigin.setText("");
    txtDestination.setText("");
    Dpspain.setValue(new Date());
    Ap.setValue(new Date());
    txtAircraftModel.setText("");
    txtSeats.setText("");
    cmbStatus.setSelectedIndex(0);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
String flightId = txtFlightId.getText();
    if(fdao.deleteFlight(flightId)){
        JOptionPane.showMessageDialog(null, "Flight Deleted Successfully!");
        loadFlightTable();
        clearFields();
    } else {
        JOptionPane.showMessageDialog(null, "Failed to Delete Flight!");
    }
     txtFlightId.setText("");
    txtAirline.setText("");
    txtOrigin.setText("");
    txtDestination.setText("");
    Dpspain.setValue(new Date()); 
    Ap.setValue(new Date());
    txtAircraftModel.setText("");
    txtSeats.setText("");
    cmbStatus.setSelectedIndex(0);   

    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
try {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
        Flight f = new Flight(
            txtFlightId.getText(),
            txtAirline.getText(),
            txtOrigin.getText(),
            txtDestination.getText(),
            sdf.format((Date) Dpspain.getValue()),
            sdf.format((Date) Ap.getValue()),
            txtAircraftModel.getText(),
            Integer.parseInt(txtSeats.getText()),
            cmbStatus.getSelectedItem().toString()
        );

        if(fdao.updateFlight(f)){
            JOptionPane.showMessageDialog(null, "Flight Updated Successfully!");
            loadFlightTable();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(null, "Failed to Update Flight!");
        }
    } catch(Exception ex) {
        ex.printStackTrace();
    }



    }//GEN-LAST:event_jButton2ActionPerformed

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
    DefaultTableModel model = (DefaultTableModel) flightTable.getModel();
TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
flightTable.setRowSorter(sorter);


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
            java.util.logging.Logger.getLogger(Flights.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Flights.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Flights.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Flights.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Flights().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JSpinner Ap;
    private javax.swing.JSpinner Dpspain;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JTable flightTable;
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
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtAircraftModel;
    private javax.swing.JTextField txtAirline;
    private javax.swing.JTextField txtDestination;
    private javax.swing.JTextField txtFlightId;
    private javax.swing.JTextField txtOrigin;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtSeats;
    // End of variables declaration//GEN-END:variables

    private void loadFlightTable() {
    DefaultTableModel model = (DefaultTableModel) flightTable.getModel();
    model.setRowCount(0);  

    List<Flight> flights = fdao.getAllFlights();  
    for(Flight f : flights) {
        model.addRow(new Object[]{
            f.getFlightId(),
            f.getAirline(),
            f.getOrigin(),
            f.getDestination(),
            f.getDepartureTime(),
            f.getArrivalTime(),
            f.getAircraftModel(),
            f.getSeats(),
            f.getStatus()
        });
    }
}

    private void clearFields() {
        txtFlightId.setText("");
    txtAirline.setText("");
    txtOrigin.setText("");
    txtDestination.setText("");
    Dpspain.setValue(new Date()); 
    Ap.setValue(new Date());
    txtAircraftModel.setText("");
    txtSeats.setText("");
    cmbStatus.setSelectedIndex(0);
    }
    
  
    

}
