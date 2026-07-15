/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package tokopakaian;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 *
 * @author LENOVO
 */
public class pTransaksiPenjualan extends javax.swing.JPanel {
    Connection conn = TokoPakaian.getKoneksi();
    DefaultTableModel model;
    int TotalTransaksi = 0;

    /**
     * Creates new form pTransaksiPenjualan
     */
    public pTransaksiPenjualan() {
        initComponents();
        buatTabel();
        isiKodePakaian();
        nomorOtomatis();

        txtTanggalTransaksi.setText(LocalDate.now().toString());

        txtNamaPakaian.setEditable(false);
        txtKategoriPakaian.setEditable(false);
        txtHargaSatuan.setEditable(false);
        txtTotalBayar.setEditable(false);
        txtKembalian.setEditable(false);
        
        autoHitung();
    }
    private void buatTabel() {
        model = new DefaultTableModel();
        model.addColumn("Kode pakaian");
        model.addColumn("Nama pakaian");
        model.addColumn("Harga");
        model.addColumn("Jumlah");
        model.addColumn("Total");

        tblTransaksi.setModel(model);
    }
    private void nomorOtomatis() {
        try {
            String sql = "SELECT COUNT(*) AS jumlah FROM penjualan";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            if (rs.next()) {
                int jumlah = rs.getInt("jumlah") + 1;
                txtNoTransaksi.setText("TRX" + String.format("%03d", jumlah));
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal membuat nomor transaksi: " + e.getMessage());
        }
    }
    private void isiKodePakaian() {
        cmbKodePakaian.removeAllItems();
        cmbKodePakaian.addItem("-- Pilih Kode pakaian --");

        try {
            String sql = "SELECT kode_pakaian FROM pakaian";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                cmbKodePakaian.addItem(rs.getString("kode_pakaian"));
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat kode pakaian: " + e.getMessage());
        }
    }
    private void tampilPakaian() {
        try {
            if (cmbKodePakaian.getSelectedItem() == null) {
                return;
            }

            String kodePakaian = cmbKodePakaian.getSelectedItem().toString();

            if (kodePakaian.equals("-- Pilih Kode pakaian --")) {
                txtNamaPakaian.setText("");
                txtKategoriPakaian.setText("");
                txtHargaSatuan.setText("");
                return;
            }

            String sql = "SELECT nama_pakaian, kategori_pakaian, harga_satuan FROM pakaian WHERE kode_pakaian = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, kodePakaian);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                txtNamaPakaian.setText(rs.getString("nama_pakaian"));
                txtKategoriPakaian.setText(rs.getString("kategori_pakaian"));
                txtHargaSatuan.setText(rs.getString("harga_satuan"));
            }
            
            } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mengambil data pakaian: " + e.getMessage());
        }
    }
    private int cekStok(String kodePakaian) {
        int stok = 0;

        try {
            String sql = "SELECT stok FROM pakaian WHERE kode_pakaian = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, kodePakaian);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                stok = rs.getInt("stok");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal cek stok: " + e.getMessage());
        }

        return stok;
    }
    private void bersih() {
        txtNoTransaksi.setText("");
        txtTanggalTransaksi.setText("");
        txtNamaPakaian.setText("");
        txtKategoriPakaian.setText("");
        txtHargaSatuan.setText("");
        txtJumlah.setText("");
        txtTotalBayar.setText("");
        txtBayaran.setText("");
        txtKembalian.setText("");
        txtNamaPelanggan.setText("");

        if (cmbKodePakaian.getItemCount() > 0) {
            cmbKodePakaian.setSelectedIndex(0);
        }

        nomorOtomatis();
        txtTanggalTransaksi.setText(java.time.LocalDate.now().toString());
    }
     private String ambilKategoriPakaian(String kodePakaian) {
        String kategori = "";

        try {
            String sql = "SELECT kategori_pakaian FROM pakaian WHERE kode_pakaian = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, kodePakaian);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                kategori = rs.getString("kategori_pakaian");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mengambil kategori: " + e.getMessage());
        }

        return kategori;
    }
    //hitung otomatis
      private int ambilAngka(String teks) {
        if (teks == null || teks.trim().isEmpty()) {
            return 0;
        }

        try {
            return Integer.parseInt(teks.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private void hitungTotalBayar() {
        int harga = ambilAngka(txtHargaSatuan.getText());
        int jumlah = ambilAngka(txtJumlah.getText());

        int total = harga * jumlah;
        txtTotalBayar.setText(String.valueOf(total));

        hitungKembalian();
    }

     private void hitungKembalian() {
        int total = ambilAngka(txtTotalBayar.getText());
        int bayaran = ambilAngka(txtBayaran.getText());

        int kembalian = bayaran - total;
        txtKembalian.setText(String.valueOf(kembalian));
    }
    
    private void autoHitung() {
        txtJumlah.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                hitungTotalBayar();
            }

            public void removeUpdate(DocumentEvent e) {
                hitungTotalBayar();
            }

            public void changedUpdate(DocumentEvent e) {
                hitungTotalBayar();
            }
        });
        
        txtBayaran.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                hitungKembalian();
            }

            public void removeUpdate(DocumentEvent e) {
                hitungKembalian();
            }

            public void changedUpdate(DocumentEvent e) {
                hitungKembalian();
            }
        });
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
        tblTransaksi = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        txtNoTransaksi = new javax.swing.JTextField();
        txtHargaSatuan = new javax.swing.JTextField();
        txtKembalian = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtTanggalTransaksi = new javax.swing.JTextField();
        txtJumlah = new javax.swing.JTextField();
        txtNamaPelanggan = new javax.swing.JTextField();
        txtKategoriPakaian = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtTotalBayar = new javax.swing.JTextField();
        txtBayaran = new javax.swing.JTextField();
        txtNamaPakaian = new javax.swing.JTextField();
        cmbKodePakaian = new javax.swing.JComboBox<>();
        btnTambah = new javax.swing.JButton();
        btnSimpan = new javax.swing.JButton();
        btnCetak = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();

        jPanel1.setBackground(new java.awt.Color(255, 0, 204));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Transaksi Penjualan", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        tblTransaksi.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblTransaksi);

        jLabel1.setText("No.Transaksi");

        txtNoTransaksi.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNoTransaksi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNoTransaksiActionPerformed(evt);
            }
        });

        txtHargaSatuan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtHargaSatuan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHargaSatuanActionPerformed(evt);
            }
        });

        txtKembalian.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel2.setText("Harga Satuan");

        jLabel3.setText("Kembalian");

        txtTanggalTransaksi.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        txtJumlah.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        txtNamaPelanggan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNamaPelanggan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNamaPelangganActionPerformed(evt);
            }
        });

        txtKategoriPakaian.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtKategoriPakaian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtKategoriPakaianActionPerformed(evt);
            }
        });

        jLabel4.setText("Tanggal Transaksi");

        jLabel5.setText("Jumlah");

        jLabel6.setText("Nama Pelanggan");

        jLabel7.setText("Nama Pakaian");

        txtTotalBayar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtTotalBayar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTotalBayarActionPerformed(evt);
            }
        });

        txtBayaran.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtBayaran.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBayaranActionPerformed(evt);
            }
        });

        txtNamaPakaian.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNamaPakaian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNamaPakaianActionPerformed(evt);
            }
        });

        cmbKodePakaian.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "==Pilih Kode Pakaian==", "Item 2", "Item 3", "Item 4" }));
        cmbKodePakaian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbKodePakaianActionPerformed(evt);
            }
        });

        btnTambah.setBackground(new java.awt.Color(51, 153, 0));
        btnTambah.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnTambah.setText("TAMBAH PAKAIAN");

        btnSimpan.setBackground(new java.awt.Color(51, 153, 0));
        btnSimpan.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSimpan.setText("SIMPAN");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnCetak.setBackground(new java.awt.Color(51, 153, 0));
        btnCetak.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCetak.setText("CETAK STRUK");
        btnCetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCetakActionPerformed(evt);
            }
        });

        jLabel8.setText("Bayaran");

        jLabel9.setText("Total Bayar");

        jLabel10.setText("Kategori Pakaian");

        jLabel11.setText("Kode Pakaian");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNoTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtKembalian, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtHargaSatuan, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(48, 48, 48)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTanggalTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(txtJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNamaPelanggan, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel6))
                                .addGap(52, 52, 52)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel9)
                                    .addComponent(jLabel8)
                                    .addComponent(txtTotalBayar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtBayaran, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel7)
                                    .addComponent(txtNamaPakaian, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cmbKodePakaian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtKategoriPakaian, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.LEADING)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 438, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnTambah, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnCetak, javax.swing.GroupLayout.DEFAULT_SIZE, 189, Short.MAX_VALUE)
                            .addComponent(btnSimpan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel4)
                    .addComponent(jLabel7)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNoTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTanggalTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtKategoriPakaian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNamaPakaian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel5)
                    .addComponent(jLabel8)
                    .addComponent(jLabel11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(cmbKodePakaian, javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtBayaran, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(txtHargaSatuan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(33, 33, 33)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel6)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtKembalian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNamaPelanggan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTotalBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                        .addComponent(btnSimpan)
                        .addGap(32, 32, 32)
                        .addComponent(btnCetak)
                        .addGap(33, 33, 33)
                        .addComponent(btnTambah)
                        .addGap(21, 21, 21))))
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

    private void txtHargaSatuanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHargaSatuanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHargaSatuanActionPerformed

    private void txtNamaPelangganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaPelangganActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaPelangganActionPerformed

    private void txtNoTransaksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNoTransaksiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNoTransaksiActionPerformed

    private void txtKategoriPakaianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKategoriPakaianActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtKategoriPakaianActionPerformed

    private void txtTotalBayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalBayarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTotalBayarActionPerformed

    private void txtBayaranActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBayaranActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBayaranActionPerformed

    private void txtNamaPakaianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaPakaianActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaPakaianActionPerformed

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCetakActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void cmbKodePakaianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbKodePakaianActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbKodePakaianActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnTambah;
    private javax.swing.JComboBox<String> cmbKodePakaian;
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
    private javax.swing.JTable tblTransaksi;
    private javax.swing.JTextField txtBayaran;
    private javax.swing.JTextField txtHargaSatuan;
    private javax.swing.JTextField txtJumlah;
    private javax.swing.JTextField txtKategoriPakaian;
    private javax.swing.JTextField txtKembalian;
    private javax.swing.JTextField txtNamaPakaian;
    private javax.swing.JTextField txtNamaPelanggan;
    private javax.swing.JTextField txtNoTransaksi;
    private javax.swing.JTextField txtTanggalTransaksi;
    private javax.swing.JTextField txtTotalBayar;
    // End of variables declaration//GEN-END:variables
}
