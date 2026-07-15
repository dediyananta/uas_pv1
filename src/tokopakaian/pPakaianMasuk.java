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
public class pPakaianMasuk extends javax.swing.JPanel {
    Connection conn = TokoPakaian.getKoneksi();
    DefaultTableModel model;
    int idMasuk = 0;

    /**
     * Creates new form ppakaianMasuk
     */
    public pPakaianMasuk() {
        initComponents();
        tampilData();
        isiKategori();
        bersih();
    }
    private void tampilData() {
    model = new DefaultTableModel();
    model.addColumn("ID Masuk");
    model.addColumn("Kode Pakaian");
    model.addColumn("Nama Pakaian");
    model.addColumn("Kategori Pakaian");
    model.addColumn("Jumlah");
    model.addColumn("Supplier/Vendor");
    model.addColumn("Tanggal Masuk");

    tblPakaianMasuk.setModel(model);

        try {
            String sql = "SELECT * FROM pakaian_masuk ORDER BY id_masuk DESC";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id_masuk"),
                    rs.getString("kode_pakaian"),
                    rs.getString("nama_Pakaian"),
                    rs.getString("kategori_Pakaian"),
                    rs.getInt("Jumlah"),
                    rs.getString("supplier_vendor"),
                    rs.getDate("tanggal_masuk")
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
            String sql = "SELECT DISTINCT kategori_Pakaian FROM Pakaian";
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
         idMasuk = 0;
        txtKodePakaian.setText("");
        txtNamaPakaian.setText("");
        cmbKategoriPakaian.setSelectedIndex(0);
        txtJumlah.setText("");
        txtSupplierVendor.setText("");

        txtKodePakaian.requestFocus();
    }
     private boolean validasiInput() {
        if (txtKodePakaian.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Kode pakaian harus diisi!");
            txtKodePakaian.requestFocus();
            return false;
        }

        if (txtNamaPakaian.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama pakaian harus diisi!");
            txtNamaPakaian.requestFocus();
            return false;
        }

        if (cmbKategoriPakaian.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Kategori pakaian harus dipilih!");
            cmbKategoriPakaian.requestFocus();
            return false;
        }

        if (txtJumlah.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Jumlah harus diisi!");
            txtJumlah.requestFocus();
            return false;
        }
        
        if (txtSupplierVendor.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Supplier/Vendor harus diisi!");
            txtSupplierVendor.requestFocus();
            return false;
        }

        try {
            Integer.parseInt(txtJumlah.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Jumlah harus berupa angka!");
            txtJumlah.requestFocus();
            return false;
        }

        return true;
    }
     private void tampilPakianBerdasarkanKategori() {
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
        tblPakaianMasuk = new javax.swing.JTable();
        txtKodePakaian = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        txtNamaPakaian = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtJumlah = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtSupplierVendor = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        cmbKategoriPakaian = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        btnSimpan = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(0, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Pakaian Masuk", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        tblPakaianMasuk.setModel(new javax.swing.table.DefaultTableModel(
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
        tblPakaianMasuk.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPakaianMasukMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblPakaianMasuk);

        txtKodePakaian.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtKodePakaian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtKodePakaianActionPerformed(evt);
            }
        });

        jLabel1.setText("Kode Pakaian");

        txtNamaPakaian.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNamaPakaian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNamaPakaianActionPerformed(evt);
            }
        });

        jLabel2.setText("Nama Pakaian");

        txtJumlah.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtJumlah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtJumlahActionPerformed(evt);
            }
        });

        jLabel3.setText("Jumlah");

        txtSupplierVendor.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtSupplierVendor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSupplierVendorActionPerformed(evt);
            }
        });

        jLabel4.setText("Supplier/Vendor");

        cmbKategoriPakaian.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cmbKategoriPakaian.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "=== Pilih Kategori ===", "Rajut", "Kaos", "jeans" }));
        cmbKategoriPakaian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbKategoriPakaianActionPerformed(evt);
            }
        });

        jLabel5.setText("Kategori");

        btnSimpan.setBackground(new java.awt.Color(51, 153, 0));
        btnSimpan.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSimpan.setText("SIMPAN");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnEdit.setBackground(new java.awt.Color(51, 153, 0));
        btnEdit.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnEdit.setText("EDIT");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });

        btnHapus.setBackground(new java.awt.Color(204, 0, 51));
        btnHapus.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnHapus.setText("HAPUS");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(cmbKategoriPakaian, javax.swing.GroupLayout.PREFERRED_SIZE, 339, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtKodePakaian, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                                .addComponent(txtJumlah, javax.swing.GroupLayout.Alignment.LEADING))
                            .addComponent(jLabel5))
                        .addGap(39, 39, 39)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtNamaPakaian, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel2))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 90, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(btnSimpan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnEdit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnHapus, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtSupplierVendor, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(99, 99, 99))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtKodePakaian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNamaPakaian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSimpan))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addComponent(btnEdit)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(45, 45, 45)
                                .addComponent(jLabel4))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel3)))
                        .addGap(2, 2, 2)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtSupplierVendor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnHapus, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addGap(1, 1, 1)))))
                .addComponent(cmbKategoriPakaian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE))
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

    private void txtJumlahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtJumlahActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtJumlahActionPerformed

    private void txtSupplierVendorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSupplierVendorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSupplierVendorActionPerformed

    private void cmbKategoriPakaianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbKategoriPakaianActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_cmbKategoriPakaianActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
        if (!validasiInput()) {
            return;
        }

        try {
            conn.setAutoCommit(false);

            String sql = "INSERT INTO pakaian_masuk "
                    + "(kode_pakaian, nama_pakaian, kategori_pakaian, jumlah, supplier_vendor) "
                    + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtKodePakaian.getText());
            pst.setString(2, txtNamaPakaian.getText());
            pst.setString(3, cmbKategoriPakaian.getSelectedItem().toString());
            pst.setInt(4, Integer.parseInt(txtJumlah.getText()));
            pst.setString(5, txtSupplierVendor.getText());
            pst.executeUpdate();

            String updateStok = "UPDATE pakaian SET stok = stok + ? WHERE kode_pakaian = ?";
            PreparedStatement pstStok = conn.prepareStatement(updateStok);
            pstStok.setInt(1, Integer.parseInt(txtJumlah.getText()));
            pstStok.setString(2, txtKodePakaian.getText());
            pstStok.executeUpdate();

            conn.commit();

            JOptionPane.showMessageDialog(this, "Data pakaian masuk berhasil disimpan!");
            tampilData();
            bersih();

        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Rollback gagal: " + ex.getMessage());
            }

            JOptionPane.showMessageDialog(this, "Gagal menyimpan data: " + e.getMessage());

        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Gagal mengatur koneksi: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        // TODO add your handling code here:
        if (idMasuk == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin diedit dari tabel!");
            return;
        }

        if (!validasiInput()) {
            return;
        }

        try {
            String sql = "UPDATE pakaian_masuk SET "
                    + "kode_pakaian = ?, "
                    + "nama_pakaian = ?, "
                    + "kategori_pakaian = ?, "
                    + "Jumlah = ?, "
                    + "supplier_vendor = ? "
                    + "WHERE id_masuk = ?";

            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtKodePakaian.getText());
            pst.setString(2, txtNamaPakaian.getText());
            pst.setString(3, cmbKategoriPakaian.getSelectedItem().toString());
            pst.setInt(4, Integer.parseInt(txtJumlah.getText()));
            pst.setString(5, txtSupplierVendor.getText());
            pst.setInt(6, idMasuk);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data pakaian masuk berhasil diedit!");
            tampilData();
            bersih();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mengedit data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // TODO add your handling code here:
        if (idMasuk == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus dari tabel!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Apakah Anda yakin ingin menghapus data ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            try {
                String sql = "DELETE FROM pakaian_masuk WHERE id_masuk = ?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setInt(1, idMasuk);
                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Data pakaian masuk berhasil dihapus!");
                tampilData();
                bersih();
                
                } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void tblPakaianMasukMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPakaianMasukMouseClicked
        // TODO add your handling code here:
        int baris = tblPakaianMasuk.getSelectedRow();

        if (baris != -1) {
            idMasuk = Integer.parseInt(tblPakaianMasuk.getValueAt(baris, 0).toString());
            txtKodePakaian.setText(tblPakaianMasuk.getValueAt(baris, 1).toString());
            txtNamaPakaian.setText(tblPakaianMasuk.getValueAt(baris, 2).toString());
            cmbKategoriPakaian.setSelectedItem(tblPakaianMasuk.getValueAt(baris, 3).toString());
            txtJumlah.setText(tblPakaianMasuk.getValueAt(baris, 4).toString());
            txtSupplierVendor.setText(tblPakaianMasuk.getValueAt(baris, 5).toString());
        }
    }//GEN-LAST:event_tblPakaianMasukMouseClicked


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
    private javax.swing.JTable tblPakaianMasuk;
    private javax.swing.JTextField txtJumlah;
    private javax.swing.JTextField txtKodePakaian;
    private javax.swing.JTextField txtNamaPakaian;
    private javax.swing.JTextField txtSupplierVendor;
    // End of variables declaration//GEN-END:variables
}
