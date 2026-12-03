package Frame;

import CRUD.CRUD;
import java.math.BigDecimal;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.text.JTextComponent;

public class FrameDataKeluhan extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(FrameDataKeluhan.class.getName());
    private CRUD Perintah;

    public FrameDataKeluhan() {
        initComponents();
        this.setLocationRelativeTo(null);
        Perintah = new CRUD();
        tampilDataKeluhan();
    }

    private void tampilDataKeluhan() {
    try {
        javax.swing.table.DefaultTableModel modelKeluhan =
            new javax.swing.table.DefaultTableModel();

        modelKeluhan.addColumn("Customer");
        modelKeluhan.addColumn("Operator");
        modelKeluhan.addColumn("Pokok Pembahasan");
        modelKeluhan.addColumn("Keluhan");
        modelKeluhan.addColumn("Nomor Pesanan");

        String sql = "SELECT customer, operator, pokok_pembahasan, "
                   + "keluhan, nomor_pesanan "
                   + "FROM data_keluhan";

        java.sql.Statement stat =
            Perintah.koneksidb.createStatement();

        java.sql.ResultSet data = stat.executeQuery(sql);

        while (data.next()) {
            modelKeluhan.addRow(new Object[]{
                data.getObject("customer"),
                data.getString("operator"),
                data.getString("pokok_pembahasan"),
                data.getString("keluhan"),
                data.getBigDecimal("nomor_pesanan")
            });
        }

        tableKeluhan.setModel(modelKeluhan);

        data.close();
        stat.close();

    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(
            this, "Gagal menampilkan data keluhan: " + e.getMessage()
        );
    }
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtId = new javax.swing.JTextField();
        txtNama3 = new javax.swing.JTextField();
        txtNama8 = new javax.swing.JTextField();
        txtStok3 = new javax.swing.JTextField();
        tblBarang2 = new javax.swing.JScrollPane();
        tableKeluhan = new javax.swing.JTable();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        txtStok4 = new javax.swing.JTextField();
        txtDeskripsi4 = new javax.swing.JScrollPane();
        txtCutumer = new javax.swing.JTextArea();
        txtDeskripsi6 = new javax.swing.JScrollPane();
        txtOperator = new javax.swing.JTextArea();
        txtDeskripsi7 = new javax.swing.JScrollPane();
        jTextArea8 = new javax.swing.JTextArea();
        txtDeskripsi8 = new javax.swing.JScrollPane();
        txtKeluhan = new javax.swing.JTextArea();
        txtDeskripsi9 = new javax.swing.JScrollPane();
        txtNoPesanan = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        txtId.setText("Operator");
        txtId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdActionPerformed(evt);
            }
        });

        txtNama3.setText("Customer");

        txtNama8.setText("Pokok Pembahasan");
        txtNama8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNama8ActionPerformed(evt);
            }
        });

        txtStok3.setText("Nomor Pesanan");
        txtStok3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtStok3ActionPerformed(evt);
            }
        });

        tableKeluhan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Custumer", "Operator", "Pokok Pembahasan", "Keluhan", "Nomor Pemesanan"
            }
        ));
        tableKeluhan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableKeluhanMouseClicked(evt);
            }
        });
        tblBarang2.setViewportView(tableKeluhan);

        btnSimpan.setText("SIMPAN");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnUbah.setText("UBAH");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setText("HAPUS");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        txtStok4.setText("Keluhan");
        txtStok4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtStok4ActionPerformed(evt);
            }
        });

        txtCutumer.setColumns(20);
        txtCutumer.setRows(5);
        txtDeskripsi4.setViewportView(txtCutumer);

        txtOperator.setColumns(20);
        txtOperator.setRows(5);
        txtDeskripsi6.setViewportView(txtOperator);

        jTextArea8.setColumns(20);
        jTextArea8.setRows(5);
        txtDeskripsi7.setViewportView(jTextArea8);

        txtKeluhan.setColumns(20);
        txtKeluhan.setRows(5);
        txtDeskripsi8.setViewportView(txtKeluhan);

        txtDeskripsi9.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtDeskripsi9KeyPressed(evt);
            }
        });

        txtNoPesanan.setColumns(20);
        txtNoPesanan.setRows(5);
        txtNoPesanan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtNoPesananKeyPressed(evt);
            }
        });
        txtDeskripsi9.setViewportView(txtNoPesanan);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(tblBarang2, javax.swing.GroupLayout.PREFERRED_SIZE, 635, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnSimpan)
                                .addGap(38, 38, 38)
                                .addComponent(btnUbah)
                                .addGap(72, 72, 72)
                                .addComponent(btnHapus))))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNama3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtStok3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNama8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(5, 5, 5)
                                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtStok4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(105, 105, 105)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtDeskripsi8, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtDeskripsi6, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtDeskripsi4, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtDeskripsi7, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtDeskripsi9, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(156, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtStok3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(133, 133, 133))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtNama8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(35, 35, 35)
                                .addComponent(txtStok4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(40, 40, 40))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtNama3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtDeskripsi4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(23, 23, 23)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtDeskripsi6, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addComponent(txtDeskripsi7, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txtDeskripsi8, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(32, 32, 32)))
                        .addComponent(txtDeskripsi9, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(113, 113, 113)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addComponent(tblBarang2, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdActionPerformed

    private void txtNama8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNama8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNama8ActionPerformed

    private void txtStok3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStok3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStok3ActionPerformed

    private void tableKeluhanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableKeluhanMouseClicked
         try {
        int baris = tableKeluhan.getSelectedRow();

        if (baris != -1) {

            String tampungCustomer = tableKeluhan.getValueAt(baris, 0).toString();
            String tampungOperator = tableKeluhan.getValueAt(baris, 1).toString();
            String tampungPokok = tableKeluhan.getValueAt(baris, 2).toString();
            String tampungKeluhan = tableKeluhan.getValueAt(baris, 3).toString();
            String tampungNomorPesanan = tableKeluhan.getValueAt(baris, 4).toString();

            txtCutumer.setText(tampungCustomer);
            txtOperator.setText(tampungOperator);
            jTextArea8.setText(tampungPokok);
            txtKeluhan.setText(tampungKeluhan);
            txtNoPesanan.setText(tampungNomorPesanan);
        }

    } catch (Exception e) {
        System.err.println(e.getMessage());
    }
    }//GEN-LAST:event_tableKeluhanMouseClicked

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
    try {
        String customerText = txtCutumer.getText().trim();
        String operator = txtOperator.getText().trim();
        String pokokPembahasan = jTextArea8.getText().trim();
        String keluhan = txtKeluhan.getText().trim();
        String nomorPesanan = txtNoPesanan.getText().trim();

        if (customerText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Customer belum diisi!");
            txtCutumer.requestFocus();
            return;
        }

        if (operator.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Operator belum diisi!");
            txtOperator.requestFocus();
            return;
        }

        if (pokokPembahasan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pokok Pembahasan belum diisi!");
            jTextArea8.requestFocus();
            return;
        }

        if (keluhan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Keluhan belum diisi!");
            txtKeluhan.requestFocus();
            return;
        }

        if (nomorPesanan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nomor Pesanan belum diisi!");
            txtNoPesanan.requestFocus();
            return;
        }

        int customer = Integer.parseInt(customerText);

        Perintah.simpanKeluhan(
            customer,
            operator,
            pokokPembahasan,
            keluhan,
            nomorPesanan
        );

        tampilDataKeluhan();
        bersihkanForm();

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
            "Customer harus berupa angka!");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Gagal menyimpan data: " + e.getMessage());
    }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
    try {
        if (txtCutumer.getText().trim().isEmpty()
                || txtOperator.getText().trim().isEmpty()
                || jTextArea8.getText().trim().isEmpty()
                || txtKeluhan.getText().trim().isEmpty()
                || txtNoPesanan.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "Silakan pilih dan lengkapi data terlebih dahulu!");
            return;
        }

        int customer = Integer.parseInt(txtCutumer.getText().trim());

        String operator = txtOperator.getText().trim();
        String pokokPembahasan = jTextArea8.getText().trim();
        String keluhan = txtKeluhan.getText().trim();
        String nomorPesanan = txtNoPesanan.getText().trim();

        int jawab = JOptionPane.showConfirmDialog(
            this,
            "Apakah Anda yakin ingin mengubah data keluhan?",
            "Konfirmasi Ubah",
            JOptionPane.YES_NO_OPTION
        );

        if (jawab == JOptionPane.YES_OPTION) {
            Perintah.ubahKeluhan(
                customer,
                operator,
                pokokPembahasan,
                keluhan,
                nomorPesanan
            );

            tampilDataKeluhan();
            bersihkanForm();
        }

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
            "Customer harus berupa angka!");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Gagal mengubah data: " + e.getMessage());
    }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
    try {
        String customerText = txtCutumer.getText().trim();
        String nomorPesanan = txtNoPesanan.getText().trim();

        if (customerText.isEmpty() || nomorPesanan.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Silakan pilih data keluhan terlebih dahulu!");
            return;
        }

        int customer = Integer.parseInt(customerText);

        int jawab = JOptionPane.showConfirmDialog(
            this,
            "Apakah Anda yakin ingin menghapus data keluhan ini?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (jawab == JOptionPane.YES_OPTION) {
            Perintah.hapusKeluhan(customer, nomorPesanan);

            tampilDataKeluhan();
            bersihkanForm();
        }

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
            "Customer harus berupa angka!");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Gagal menghapus data: " + e.getMessage());
    }
    }//GEN-LAST:event_btnHapusActionPerformed

 private void bersihkanForm() {
    txtCutumer.setText("");
    txtOperator.setText("");
    jTextArea8.setText("");
    txtKeluhan.setText("");
    txtNoPesanan.setText("");

    txtCutumer.requestFocus();
}   
    
    private void txtStok4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStok4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStok4ActionPerformed

    private void txtDeskripsi9KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDeskripsi9KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDeskripsi9KeyPressed

    private void txtNoPesananKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNoPesananKeyPressed
    if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
        try {
            String cari = txtNoPesanan.getText().trim();

            if (cari.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(
                    this, "Nomor pesanan tidak boleh kosong!"
                );
                return;
            }

            java.math.BigDecimal noPesanan = new java.math.BigDecimal(cari);

            String sql = "SELECT customer, operator, pokok_pembahasan, keluhan "
                       + "FROM data_keluhan "
                       + "WHERE nomor_pesanan = ?";

            java.sql.PreparedStatement cek =
                Perintah.koneksidb.prepareStatement(sql);

            cek.setBigDecimal(1, noPesanan);

            java.sql.ResultSet data = cek.executeQuery();

            if (data.next()) {
                txtCutumer.setText(data.getString("customer"));
                txtOperator.setText(data.getString("operator"));
                jTextArea8.setText(data.getString("pokok_pembahasan"));
                txtKeluhan.setText(data.getString("keluhan"));
            } else {
                javax.swing.JOptionPane.showMessageDialog(
                    this, "Data keluhan tidak ditemukan!"
                );

                txtCutumer.setText("");
                txtOperator.setText("");
                jTextArea8.setText("");
                txtKeluhan.setText("");
            }

            data.close();
            cek.close();

        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(
                this, "Nomor pesanan harus berupa angka!"
            );
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(
                this, "Gagal mengambil data keluhan: " + e.getMessage()
            );
        }
    }        // TODO add your handling code here:
    }//GEN-LAST:event_txtNoPesananKeyPressed

    /**
     * @param args the command line arguments
     */
public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrameDataKeluhan().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JTextArea jTextArea8;
    private javax.swing.JTable tableKeluhan;
    private javax.swing.JScrollPane tblBarang2;
    private javax.swing.JTextArea txtCutumer;
    private javax.swing.JScrollPane txtDeskripsi4;
    private javax.swing.JScrollPane txtDeskripsi6;
    private javax.swing.JScrollPane txtDeskripsi7;
    private javax.swing.JScrollPane txtDeskripsi8;
    private javax.swing.JScrollPane txtDeskripsi9;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextArea txtKeluhan;
    private javax.swing.JTextField txtNama3;
    private javax.swing.JTextField txtNama8;
    private javax.swing.JTextArea txtNoPesanan;
    private javax.swing.JTextArea txtOperator;
    private javax.swing.JTextField txtStok3;
    private javax.swing.JTextField txtStok4;
    // End of variables declaration//GEN-END:variables
}
