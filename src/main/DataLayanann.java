
package main;
import connection.Connection;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import utils.GenerateLayananId;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import utils.GeneratePengeluaranLayananId;
public class DataLayanann extends javax.swing.JPanel {
    
    int Condition;
    String ID, ID2;
    private List<String> idBrg = new ArrayList<>();
    public DataLayanann() {
        initComponents();
        loadTable();
        this.setBounds(null);
        MainPanel.setVisible(false);
        loadNamaBarang();
    
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        SecondTable = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        MainTable = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        barangText = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        qtyText = new javax.swing.JTextField();
        jButton4 = new javax.swing.JButton();
        MainPanel = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        namaText = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        hargaText = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        unitText = new javax.swing.JComboBox<>();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();

        SecondTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        SecondTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SecondTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(SecondTable);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Data Layanan");

        MainTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        MainTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                MainTableMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(MainTable);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Data Pengeluaran Layanan");

        jButton1.setText("Hapus");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Ubah");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("Tambah");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jLabel3.setText("Nama Barang");

        barangText.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "asd" }));

        jLabel4.setText("Quantity");

        jButton4.setText("Add");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        MainPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel5.setText("Nama Layanan");

        jLabel6.setText("Harga");

        hargaText.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                hargaTextKeyTyped(evt);
            }
        });

        jLabel7.setText("Unit");

        unitText.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Kilogram", "Meter", "Unit" }));

        jButton5.setText("Simpan");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setText("Batal");

        javax.swing.GroupLayout MainPanelLayout = new javax.swing.GroupLayout(MainPanel);
        MainPanel.setLayout(MainPanelLayout);
        MainPanelLayout.setHorizontalGroup(
            MainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MainPanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(MainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addGroup(MainPanelLayout.createSequentialGroup()
                        .addGroup(MainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(namaText, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(hargaText, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(45, 45, 45)
                        .addGroup(MainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(MainPanelLayout.createSequentialGroup()
                                .addComponent(jButton5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton6))
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(unitText, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        MainPanelLayout.setVerticalGroup(
            MainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MainPanelLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(MainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(MainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(namaText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(unitText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(MainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(MainPanelLayout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(hargaText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(MainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jButton5)
                        .addComponent(jButton6)))
                .addContainerGap(31, Short.MAX_VALUE))
        );

        jButton7.setText("Remove");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(261, 261, 261)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 660, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(barangText, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel3)
                                            .addComponent(jLabel4))
                                        .addGap(0, 0, Short.MAX_VALUE))
                                    .addComponent(qtyText)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton3)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButton2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton1))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton7))))
                    .addComponent(MainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(19, 19, 19))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jButton1)
                    .addComponent(jButton2)
                    .addComponent(jButton3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(barangText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(qtyText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton4)
                            .addComponent(jButton7)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(MainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void SecondTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SecondTableMouseClicked
        if(SecondTable.getSelectedRow() != -1) {
            DefaultTableModel tbl = (DefaultTableModel)SecondTable.getModel();
            ID2 = tbl.getValueAt(SecondTable.getSelectedRow(), 0).toString();
        }
    }//GEN-LAST:event_SecondTableMouseClicked

    void loadNamaBarang()
    {
        DefaultComboBoxModel mdl = new DefaultComboBoxModel();
        try{
            String query = "select * from barang";
            ResultSet rs = Connection.getData(query);
            while(rs.next()){
                idBrg.add(rs.getString("id"));
                mdl.addElement(rs.getString("nama"));
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, e.toString());
        }
        barangText.setModel(mdl);
    }
    void loadSecondTable(String ID) {
        DefaultTableModel tbl = new DefaultTableModel();
        tbl.addColumn("ID");
        tbl.addColumn("Nama Barang");
        tbl.addColumn("Quantity");
        try{
            String query = "select * from pengeluaran_layanan join barang on pengeluaran_layanan.id_barang = barang.id where pengeluaran_layanan.id_layanan = '"+ ID +"'";
            ResultSet rs = Connection.getData(query);
            while(rs.next()){
                String id = rs.getString("pengeluaran_layanan.id");
                String nama = rs.getString("barang.nama");
                String qty = rs.getString("pengeluaran_layanan.qty");
                tbl.addRow(new Object[]{id, nama, qty});
            }
            SecondTable.setModel(tbl);
        }catch(Exception e){
            JOptionPane.showMessageDialog(this,e.toString());
        }
    }
    void Clear(){
        namaText.setText("");
        hargaText.setText("");
    }
    private void MainTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MainTableMouseClicked
        if(MainTable.getSelectedRow() != -1) {
            DefaultTableModel tbl = (DefaultTableModel)MainTable.getModel();
            ID = tbl.getValueAt(MainTable.getSelectedRow(), 0).toString();
            namaText.setText(tbl.getValueAt(MainTable.getSelectedRow(), 1).toString());
            hargaText.setText(tbl.getValueAt(MainTable.getSelectedRow(), 2).toString());
            unitText.setSelectedItem(tbl.getValueAt(MainTable.getSelectedRow(), 3).toString());

            loadSecondTable(ID);
        }
    }//GEN-LAST:event_MainTableMouseClicked
  boolean Validate2()
    {
        if(qtyText.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Quantity Wajib Diisi");
            return false;
        }
        return true;
    }
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        if(MainTable.getSelectedRow() != -1) {
            int result = JOptionPane.showConfirmDialog(null, "Yakin Ingin Mengapus Data Tersebut?", "Confirmation", JOptionPane.YES_NO_OPTION);
            if(result == JOptionPane.YES_OPTION){
                String query = "DELETE FROM layanan WHERE id = ?";

                try (PreparedStatement ps = Connection.getConn().prepareStatement(query)) {
                    ps.setString(1, ID);
                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(null, "Data Berhasil DiHapus");
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error DELETE: " + e.getMessage());
                }
            }
        }else{
            JOptionPane.showMessageDialog(this, "Silahkan Pilih Baris Untuk Dihapus");
        }
        loadTable();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        if(MainTable.getSelectedRow() != -1) {
            MainPanel.setVisible(true);
            Condition = 2;
        }else{
            JOptionPane.showMessageDialog(this, "Silahkan Pilih Baris Untuk Diubah");
        }
    }//GEN-LAST:event_jButton2ActionPerformed
    boolean Validate() 
    {
        if(namaText.getText().equals("") || hargaText.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "Nama Dan Harga Layananan Wajib Diisi");
            return false;
        }
        return true;
    }
    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        Clear();
        Condition = 1;
        MainPanel.setVisible(true);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        if(Validate2()) {
            if(MainTable.getSelectedRow() != -1) {
                String query = "INSERT INTO pengeluaran_layanan (id, id_layanan, id_barang, qty) VALUES (?, ?, ?, ?)";
                try (PreparedStatement ps = Connection.getConn().prepareStatement(query)) {
                    ps.setString(1, GeneratePengeluaranLayananId.GetId());
                    ps.setString(2, ID);
                    ps.setString(3, idBrg.get(barangText.getSelectedIndex()));
                    ps.setInt(4, Integer.valueOf(qtyText.getText()));
                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(null, "Data Pengeluaran Layanan Berhasil Ditambahkan");
                    loadSecondTable(ID);
                    Clear();
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error INSERT: " + e.getMessage());
                }
            }else{
                JOptionPane.showMessageDialog(this, "Silahkan Pilih Baris Layanan Untuk Ditambahkan Data Pengeluaran Barangnya");
            }
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void hargaTextKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_hargaTextKeyTyped
        char input = evt.getKeyChar();

        if(!Character.isDigit(input)){
            evt.consume();
        }
    }//GEN-LAST:event_hargaTextKeyTyped

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        if(Validate())
        {
            if (Condition == 1) {
                String id = GenerateLayananId.GetId();
                String nama = namaText.getText();
                int harga = Integer.parseInt(hargaText.getText());
                String unit = unitText.getSelectedItem().toString();

                String query = "INSERT INTO layanan (id, nama, harga, unit) VALUES (?, ?, ?, ?)";
                try (PreparedStatement ps = Connection.getConn().prepareStatement(query)) {
                    ps.setString(1, id);
                    ps.setString(2, nama);
                    ps.setInt(3, harga);
                    ps.setString(4, unit);
                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(null, "Data Layanan Berhasil Ditambahkan");
                    loadTable();
                    ID = null;
                    MainPanel.setVisible(false);
                    Clear();
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error INSERT: " + e.getMessage());
                }
            }

            if (Condition == 2) {
                String nama = namaText.getText();
                int harga = Integer.parseInt(hargaText.getText());
                String unit = unitText.getSelectedItem().toString();

                String query = "UPDATE layanan SET nama = ?, harga = ?, unit = ? WHERE id = ?";
                try (PreparedStatement ps = Connection.getConn().prepareStatement(query)) {
                    ps.setString(1, nama);
                    ps.setInt(2, harga);
                    ps.setString(3, unit);
                    ps.setString(4, ID);
                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(null, "Data Layanan Berhasil Diubah");
                    loadTable();
                    ID = null;
                    MainPanel.setVisible(false);
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error UPDATE: " + e.getMessage());
                }
            }

        }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        if(SecondTable.getSelectedRow() != -1) {
            int result = JOptionPane.showConfirmDialog(null, "Yakin Ingin Mengapus Data Tersebut?", "Confirmation", JOptionPane.YES_NO_OPTION);
            if(result == JOptionPane.YES_OPTION){
                String query = "DELETE FROM pengeluaran_layanan WHERE id = ?";

                try (PreparedStatement ps = Connection.getConn().prepareStatement(query)) {
                    ps.setString(1, ID2);
                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(null, "Data Berhasil DiHapus");
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error DELETE: " + e.getMessage());
                }
            }
        }else{
            JOptionPane.showMessageDialog(this, "Silahkan Pilih Baris Pengeluaran Layanan Untuk Dihapus");
        }
        loadSecondTable(ID);
    }//GEN-LAST:event_jButton7ActionPerformed
    void loadTable(){
        DefaultTableModel tbl = new DefaultTableModel();
        tbl.addColumn("ID");
        tbl.addColumn("Nama");
        tbl.addColumn("Harga");
        tbl.addColumn("Unit");
        try{
            String query = "select * from layanan";
            ResultSet rs = Connection.getData(query);
            if (!rs.isBeforeFirst()) { 
                tbl.setRowCount(0); 
            } else {
                while (rs.next()) {
                    String id = rs.getString("id");
                    String nama = rs.getString("nama");
                    String harga = rs.getString("harga");
                    String unit = rs.getString("unit");
                    tbl.addRow(new Object[]{id, nama, harga, unit});
                }
            }
            MainTable.setModel(tbl);
        }catch(Exception e){
            JOptionPane.showMessageDialog(this,e.toString());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel MainPanel;
    private javax.swing.JTable MainTable;
    private javax.swing.JTable SecondTable;
    private javax.swing.JComboBox<String> barangText;
    private javax.swing.JTextField hargaText;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField namaText;
    private javax.swing.JTextField qtyText;
    private javax.swing.JComboBox<String> unitText;
    // End of variables declaration//GEN-END:variables
}
