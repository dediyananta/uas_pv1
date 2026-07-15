/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package tokopakaian;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LENOVO
 */
public class pLaporan extends javax.swing.JPanel {
    Connection conn = TokoPakaian.getKoneksi();
    DefaultTableModel model;

    /**
     * Creates new form pLaporan
     */
    public pLaporan() {
        initComponents();
        tampilLaporanDataPakaian();
    }
    private void tampilLaporanDataPakaian() {
        model = new DefaultTableModel();
        model.addColumn("Kode pakaian");
        model.addColumn("Nama pakaian");
        model.addColumn("Kategori");
        model.addColumn("Harga Satuan");
        model.addColumn("Stok");

        tblLaporan.setModel(model);

        try {
            String sql = "SELECT * FROM pakaian ORDER BY kode_pakaian ASC";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("kode_pakaian"),
                    rs.getString("nama_pakaian"),
                    rs.getString("kategori_pakaian"),
                    rs.getInt("harga_satuan"),
                    rs.getInt("stok")
                });
            }
            
                    } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal menampilkan laporan data pakaian: " + e.getMessage());
        }
    }
    private void tampilLaporanPakaianMasuk() {
        model = new DefaultTableModel();
        model.addColumn("ID Masuk");
        model.addColumn("Kode pakaian");
        model.addColumn("Nama pakaian");
        model.addColumn("Kategori");
        model.addColumn("jumlah");
        model.addColumn("Supplier/Vendor");
        model.addColumn("Tanggal Masuk");

        tblLaporan.setModel(model);

        try {
            String sql = "SELECT * FROM pakaian_masuk ORDER BY tanggal_masuk DESC";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id_masuk"),
                    rs.getString("kode_pakaian"),
                    rs.getString("nama_pakaian"),
                    rs.getString("kategori_pakaian"),
                    rs.getInt("jumlah"),
                    rs.getString("supplier_vendor"),
                    rs.getDate("tanggal_masuk")
                });
            }
            
            } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal menampilkan laporan pakaian masuk: " + e.getMessage());
        }
    }
    private void tampilLaporanPakaianKeluar() {
        model = new DefaultTableModel();
        model.addColumn("ID Keluar");
        model.addColumn("Kode pakaian");
        model.addColumn("Nama pakaian");
        model.addColumn("Kategori");
        model.addColumn("jumlah");
        model.addColumn("Warehouse");
        model.addColumn("Tanggal Keluar");

        tblLaporan.setModel(model);

        try {
            String sql = "SELECT * FROM pakaian_keluar ORDER BY tanggal_keluar DESC";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id_keluar"),
                    rs.getString("kode_pakaian"),
                    rs.getString("nama_pakaian"),
                    rs.getString("kategori_pakaian"),
                    rs.getInt("jumlah"),
                    rs.getString("warehouse"),
                    rs.getDate("tanggal_keluar")
                });
            }
            
            } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal menampilkan laporan pakaian keluar: " + e.getMessage());
        }
    }
    private void tampilLaporanPenjualan() {
        model = new DefaultTableModel();
        model.addColumn("No Transaksi");
        model.addColumn("Tanggal");
        model.addColumn("Nama Pelanggan");
        model.addColumn("Kode pakaian");
        model.addColumn("Nama pakaian");
        model.addColumn("Harga");
        model.addColumn("Jumlah");
        model.addColumn("Total Bayar");

        tblLaporan.setModel(model);

        try {
            String sql = "SELECT p.no_transaksi, p.tanggal_transaksi, p.nama_pelanggan, "
                    + "d.kode_pakaian, d.nama_pakaian, d.harga_satuan, d.jumlah, d.total_bayar "
                    + "FROM penjualan p "
                    + "JOIN detail_penjualan d ON p.no_transaksi = d.no_transaksi "
                    + "ORDER BY p.tanggal_transaksi DESC";

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("no_transaksi"),
                    rs.getDate("tanggal_transaksi"),
                    rs.getString("nama_pelanggan"),
                    rs.getString("kode_pakaian"),
                    rs.getString("nama_pakaian"),
                    rs.getInt("harga_satuan"),
                    rs.getInt("jumlah"),
                    rs.getInt("total_bayar")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal menampilkan laporan penjualan: " + e.getMessage());
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblLaporan = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(255, 204, 204));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Laporan", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        tblLaporan.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblLaporan);

        jButton2.setBackground(new java.awt.Color(51, 153, 0));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setText("Laporan Data Pakaian");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton6.setBackground(new java.awt.Color(51, 153, 0));
        jButton6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton6.setText("Laporan Pakaian Masuk");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jButton7.setBackground(new java.awt.Color(51, 153, 0));
        jButton7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton7.setText("Laporan Penjualan");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setBackground(new java.awt.Color(51, 153, 0));
        jButton8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton8.setText("Laporan Pakaian Keluar");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton6)
                    .addComponent(jButton8)
                    .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 430, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton2)
                .addGap(18, 18, 18)
                .addComponent(jButton6)
                .addGap(18, 18, 18)
                .addComponent(jButton8)
                .addGap(18, 18, 18)
                .addComponent(jButton7)
                .addGap(230, 230, 230))
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 444, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton8ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblLaporan;
    // End of variables declaration//GEN-END:variables
}
