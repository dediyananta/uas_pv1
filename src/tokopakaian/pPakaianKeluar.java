/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package tokopakaian;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LENOVO
 */
public class pPakaianKeluar extends javax.swing.JPanel {
    Connection conn = TokoPakaian.getKoneksi();
    DefaultTableModel model;
    int idKeluar = 0;

    /**
     * Creates new form pPakaianMasuk
     */
    public pPakaianKeluar() {
        initComponents();
        tampilData();
        isiKategori();
        bersih();
    }
    private void tampilData() {
        model = new DefaultTableModel();
        model.addColumn("ID Keluar");
        model.addColumn("Kode pakaian");
        model.addColumn("Nama pakaian");
        model.addColumn("Kategori pakaian");
        model.addColumn("jumlah");
        model.addColumn("Warehouse");
        model.addColumn("Tanggal Keluar");

        tblPakaianKeluar.setModel(model);
        
        try {
            String sql = "SELECT * FROM pakaian_keluar ORDER BY id_keluar DESC";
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
            JOptionPane.showMessageDialog(this, "Gagal menampilkan data: " + e.getMessage());
        }
     }
      private void isiKategori() {
        cmbKategoriPakaian.removeAllItems();
        cmbKategoriPakaian.addItem("-- Pilih Kategori --");

            try {
                String sql = "SELECT DISTINCT kategori_pakaian FROM pakaian";
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql);

                while (rs.next()) {
                    cmbKategoriPakaian.addItem(rs.getString("kategori_pakaian"));
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Gagal memuat kategori: " + e.getMessage());
                }
    }
      private void bersih() {
        idKeluar = 0;
        txtKodePakaian.setText("");
        txtNamaPakaian.setText("");
        cmbKategoriPakaian.setSelectedIndex(0);
        txtJumlah.setText("");
        txtWarehouse.setText("");
        txtKodePakaian.requestFocus();
    }
       private boolean validasiInput() {
        if (txtKodePakaian.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Kode pakaian harus diisi!");
            return false;
        }

        if (txtNamaPakaian.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama pakaian harus diisi!");
            return false;
        }

        if (cmbKategoriPakaian.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Kategori pakaian harus dipilih!");
            return false;
        }

        if (txtJumlah.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "jumlah harus diisi!");
            return false;
        }

        if (txtWarehouse.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Warehouse harus diisi!");
            return false;
        }
         try {
            Integer.parseInt(txtJumlah.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "jumlah harus berupa angka!");
            return false;
        }

        return true;
    }
       private int cekStok(String kodepakaian) {
        int stok = 0;

        try {
            String sql = "SELECT stok FROM pakaian WHERE kode_pakaian = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, kodepakaian);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                stok = rs.getInt("stok");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal cek stok: " + e.getMessage());
        }

        return stok;
    }
       private void tampilpakaianBerdasarkanKategori() {
        try {
            if (cmbKategoriPakaian.getSelectedItem() == null) {
                return;
            }

            String kategori = cmbKategoriPakaian.getSelectedItem().toString();

            if (kategori.equals("-- Pilih Kategori --")) {
                txtKodePakaian.setText("");
                txtNamaPakaian.setText("");
                return;
            }

            String sql = "SELECT kode_pakaian, nama_pakaian FROM pakaian WHERE kategori_pakaian = ? LIMIT 1";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, kategori);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                txtKodePakaian.setText(rs.getString("kode_pakaian"));
                txtNamaPakaian.setText(rs.getString("nama_pakaian"));
            } else {
                txtKodePakaian.setText("");
                txtNamaPakaian.setText("");
            }
            
             } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mengambil data pakaian: " + e.getMessage());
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
        tblPakaianKeluar = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        txtKodePakaian = new javax.swing.JTextField();
        txtNamaPakaian = new javax.swing.JTextField();
        txtWarehouse = new javax.swing.JTextField();
        txtJumlah = new javax.swing.JTextField();
        cmbKategoriPakaian = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btnEdit = new javax.swing.JButton();
        btnSimpan = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(0, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Pakaian Keluar", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        tblPakaianKeluar.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblPakaianKeluar);

        jLabel1.setText("Kode Pakaian");

        txtKodePakaian.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtKodePakaian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtKodePakaianActionPerformed(evt);
            }
        });

        txtNamaPakaian.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNamaPakaian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNamaPakaianActionPerformed(evt);
            }
        });

        txtWarehouse.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtWarehouse.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtWarehouseActionPerformed(evt);
            }
        });

        txtJumlah.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtJumlah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtJumlahActionPerformed(evt);
            }
        });

        cmbKategoriPakaian.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cmbKategoriPakaian.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "=== Pilih Kategori ===", "Item 2", "Item 3", "Item 4" }));

        jLabel2.setText("Jumlah");

        jLabel3.setText("Warehouse");

        jLabel4.setText("Nama Pakaian");

        jLabel5.setText("Kategori");

        btnEdit.setBackground(new java.awt.Color(51, 153, 0));
        btnEdit.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnEdit.setText("EDIT");

        btnSimpan.setBackground(new java.awt.Color(51, 153, 0));
        btnSimpan.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSimpan.setText("SIMPAN");

        btnHapus.setBackground(new java.awt.Color(204, 0, 51));
        btnHapus.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnHapus.setText("HAPUS");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtKodePakaian, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                            .addComponent(txtJumlah, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGap(31, 31, 31)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(txtWarehouse, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtNamaPakaian, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))))
                    .addComponent(jLabel5)
                    .addComponent(cmbKategoriPakaian, javax.swing.GroupLayout.PREFERRED_SIZE, 331, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(119, 119, 119)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnHapus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSimpan, javax.swing.GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE)
                    .addComponent(btnEdit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(82, 82, 82))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtKodePakaian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNamaPakaian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(42, 42, 42)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtWarehouse, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addComponent(btnSimpan)
                        .addGap(28, 28, 28)
                        .addComponent(btnEdit)))
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnHapus)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(cmbKategoriPakaian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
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

    private void txtKodePakaianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKodePakaianActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtKodePakaianActionPerformed

    private void txtNamaPakaianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaPakaianActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaPakaianActionPerformed

    private void txtWarehouseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtWarehouseActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtWarehouseActionPerformed

    private void txtJumlahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtJumlahActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtJumlahActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JComboBox<String> cmbKategoriPakaian;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblPakaianKeluar;
    private javax.swing.JTextField txtJumlah;
    private javax.swing.JTextField txtKodePakaian;
    private javax.swing.JTextField txtNamaPakaian;
    private javax.swing.JTextField txtWarehouse;
    // End of variables declaration//GEN-END:variables
}
