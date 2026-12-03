package CRUD;

import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class CRUD {

    private String username = "root";
    private String password = "";
    private String urlDatabase = "jdbc:mysql://localhost:3306/periklanan_2410010500";
    public Connection koneksidb;

    // ===== variabel penampung data duplikasi =====
    // data_barang
    public String VAR_ID_BARANG, VAR_NAMA_BARANG, VAR_DESKRIPSI_BARANG, VAR_STOK = null;
    // data_pengguna
    public String VAR_ID_1, VAR_PASSWORD, VAR_EMAIL, VAR_NOMOR_TELEPON, VAR_ALAMAT_LENGKAP = null;
    // data_pesanan
    public String VAR_TANGGAL_PESANAN, VAR_NOMOR_PESANAN, VAR_TOTAL_PEMBAYARAN, VAR_PAJAK = null;
    // data_pembayaran
    public String VAR_TANGGAL_BAYAR, VAR_TOTAL, VAR_METODE_PEMBAYARAN = null;
    // data_keluhan
    public String VAR_CUSTOMER, VAR_OPERATOR, VAR_POKOK_PEMBAHASAN, VAR_KELUHAN = null;

    public boolean DUPLIKASI = false;

    // ===================== KONEKSI DATABASE =====================
    public CRUD() {
        try {
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, this.username, this.password);
            System.out.println("Database berhasil terkoneksi");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Koneksi database gagal: " + e.getMessage());
        }
    }

    public CRUD(String username, String password) {
        try {
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, username, password);
            System.out.println("Database berhasil terkoneksi");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Koneksi database gagal: " + e.getMessage());
        }
    }

    // ===================== data_barang =====================
    // Kolom id_1 (FK ke data_pengguna) dibiarkan NULL, sama seperti CRUD awal.
    public void simpanBarang(String id, String nama, String deskripsi, int stok) {
        try {
            String sqlSimpan = "insert into data_barang (id_barang, nama_barang, deskripsi_barang, stok) "
                    + "values(?,?,?,?)";

            String duplikasi = "SELECT * FROM data_barang WHERE id_barang = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, id);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_BARANG = data.getString("id_barang");
                this.VAR_NAMA_BARANG = data.getString("nama_barang");
                this.VAR_DESKRIPSI_BARANG = data.getString("deskripsi_barang");
                this.VAR_STOK = data.getString("stok");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, id);
                perintah.setString(2, nama);
                perintah.setString(3, deskripsi);
                perintah.setInt(4, stok);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data barang berhasil disimpan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal menyimpan data: " + e.getMessage());
        }
    }

    // Versi query langsung (tanpa PreparedStatement) - rawan SQL injection, gunakan simpanBarang
    public void saveBarang(String id, String nama, String deskripsi, int stok) {
        try {
            String sql = "INSERT INTO data_barang (id_barang,nama_barang,deskripsi_barang,stok) value"
                    + "('" + id + "', '" + nama + "', '" + deskripsi + "', '" + stok + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "Data barang berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal menyimpan data: " + e.getMessage());
        }
    }

    public void ubahBarang(String id, String nama, String deskripsi, int stok) {
        try {
            DUPLIKASI = false;
            String sqlUbah = "update data_barang set nama_barang=?, deskripsi_barang=?, stok=? "
                    + "where id_barang=?";

            String duplikasi = "SELECT * FROM data_barang WHERE nama_barang = ? AND deskripsi_barang = ? "
                    + "AND stok = ? AND id_barang <> ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, nama);
            cekduplikasi.setString(2, deskripsi);
            cekduplikasi.setInt(3, stok);
            cekduplikasi.setString(4, id);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_BARANG = data.getString("id_barang");
                this.VAR_NAMA_BARANG = data.getString("nama_barang");
                this.VAR_DESKRIPSI_BARANG = data.getString("deskripsi_barang");
                this.VAR_STOK = data.getString("stok");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, nama);
                perintah.setString(2, deskripsi);
                perintah.setInt(3, stok);
                perintah.setString(4, id);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "Data barang berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "ID barang tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah data: " + e.getMessage());
        }
    }

    public void hapusBarang(String id) {
        try {
            String sqlHapus = "delete from data_barang where id_barang = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, id);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "Data barang berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "ID barang tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data: " + e.getMessage());
        }
    }

    // ===================== data_pengguna =====================
    public void simpanPengguna(int id1, String password, String email, String nomorTelepon, String alamatLengkap) {
        try {
            String sqlSimpan = "insert into data_pengguna (id_1, password, email, nomor_telepon, alamat_lengkap) "
                    + "values(?,?,?,?,?)";

            String duplikasi = "SELECT * FROM data_pengguna WHERE id_1 = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, id1);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_1 = data.getString("id_1");
                this.VAR_PASSWORD = data.getString("password");
                this.VAR_EMAIL = data.getString("email");
                this.VAR_NOMOR_TELEPON = data.getString("nomor_telepon");
                this.VAR_ALAMAT_LENGKAP = data.getString("alamat_lengkap");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, id1);
                perintah.setString(2, password);
                perintah.setString(3, email);
                perintah.setString(4, nomorTelepon);
                perintah.setString(5, alamatLengkap);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void savePengguna(int id1, String password, String email, String nomorTelepon, String alamatLengkap) {
        try {
            String sql = "INSERT INTO data_pengguna (id_1,password,email,nomor_telepon,alamat_lengkap) value"
                    + "('" + id1 + "', '" + password + "', '" + email + "', '" + nomorTelepon + "', '" + alamatLengkap + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahPengguna(int id1, String password, String email, String nomorTelepon, String alamatLengkap) {
        try {
            DUPLIKASI = false;
            String sqlUbah = "update data_pengguna set password=?, email=?, nomor_telepon=?, alamat_lengkap=? "
                    + "where id_1=?";

            String duplikasi = "SELECT * FROM data_pengguna WHERE password = ? AND email = ? "
                    + "AND nomor_telepon = ? AND alamat_lengkap = ? AND id_1 <> ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, password);
            cekduplikasi.setString(2, email);
            cekduplikasi.setString(3, nomorTelepon);
            cekduplikasi.setString(4, alamatLengkap);
            cekduplikasi.setInt(5, id1);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_1 = data.getString("id_1");
                this.VAR_PASSWORD = data.getString("password");
                this.VAR_EMAIL = data.getString("email");
                this.VAR_NOMOR_TELEPON = data.getString("nomor_telepon");
                this.VAR_ALAMAT_LENGKAP = data.getString("alamat_lengkap");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, password);
                perintah.setString(2, email);
                perintah.setString(3, nomorTelepon);
                perintah.setString(4, alamatLengkap);
                perintah.setInt(5, id1);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusPengguna(int id1) {
        try {
            String sqlHapus = "delete from data_pengguna where id_1 = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, id1);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== data_pesanan =====================
    // nomor_pesanan bertipe decimal(50,0) -> dikirim sebagai String, MySQL mengonversinya otomatis
    public void simpanPesanan(Date tanggalPesanan, String nomorPesanan, String totalPembayaran,
            String pajak, String idBarang) {
        try {
            String sqlSimpan = "insert into data_pesanan (tanggal_pesanan, nomor_pesanan, total_pembayaran, pajak, id_barang) "
                    + "values(?,?,?,?,?)";

            String duplikasi = "SELECT * FROM data_pesanan WHERE nomor_pesanan = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, nomorPesanan);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_TANGGAL_PESANAN = data.getString("tanggal_pesanan");
                this.VAR_NOMOR_PESANAN = data.getString("nomor_pesanan");
                this.VAR_TOTAL_PEMBAYARAN = data.getString("total_pembayaran");
                this.VAR_PAJAK = data.getString("pajak");
                this.VAR_ID_BARANG = data.getString("id_barang");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setDate(1, tanggalPesanan);
                perintah.setString(2, nomorPesanan);
                perintah.setString(3, totalPembayaran);
                perintah.setString(4, pajak);
                perintah.setString(5, idBarang);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void savePesanan(Date tanggalPesanan, String nomorPesanan, String totalPembayaran,
            String pajak, String idBarang) {
        try {
            String sql = "INSERT INTO data_pesanan (tanggal_pesanan,nomor_pesanan,total_pembayaran,pajak,id_barang) value"
                    + "('" + tanggalPesanan + "', '" + nomorPesanan + "', '" + totalPembayaran + "', '" + pajak + "', '" + idBarang + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahPesanan(Date tanggalPesanan, String nomorPesanan, String totalPembayaran,
            String pajak, String idBarang) {
        try {
            DUPLIKASI = false;
            String sqlUbah = "update data_pesanan set tanggal_pesanan=?, total_pembayaran=?, pajak=?, id_barang=? "
                    + "where nomor_pesanan=?";

            String duplikasi = "SELECT * FROM data_pesanan WHERE tanggal_pesanan = ? AND total_pembayaran = ? "
                    + "AND pajak = ? AND id_barang = ? AND nomor_pesanan <> ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setDate(1, tanggalPesanan);
            cekduplikasi.setString(2, totalPembayaran);
            cekduplikasi.setString(3, pajak);
            cekduplikasi.setString(4, idBarang);
            cekduplikasi.setString(5, nomorPesanan);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_TANGGAL_PESANAN = data.getString("tanggal_pesanan");
                this.VAR_NOMOR_PESANAN = data.getString("nomor_pesanan");
                this.VAR_TOTAL_PEMBAYARAN = data.getString("total_pembayaran");
                this.VAR_PAJAK = data.getString("pajak");
                this.VAR_ID_BARANG = data.getString("id_barang");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setDate(1, tanggalPesanan);
                perintah.setString(2, totalPembayaran);
                perintah.setString(3, pajak);
                perintah.setString(4, idBarang);
                perintah.setString(5, nomorPesanan);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusPesanan(String nomorPesanan) {
        try {
            String sqlHapus = "delete from data_pesanan where nomor_pesanan = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, nomorPesanan);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== data_pembayaran =====================
    // Tabel ini tidak punya primary key, nomor_pesanan dipakai sebagai kunci (1 pesanan = 1 pembayaran)
    public void simpanPembayaran(Date tanggalBayar, long total, String metodePembayaran, String nomorPesanan) {
        try {
            String sqlSimpan = "insert into data_pembayaran (tanggal_bayar, total, metode_pembayaran, nomor_pesanan) "
                    + "values(?,?,?,?)";

            String duplikasi = "SELECT * FROM data_pembayaran WHERE nomor_pesanan = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, nomorPesanan);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_TANGGAL_BAYAR = data.getString("tanggal_bayar");
                this.VAR_TOTAL = data.getString("total");
                this.VAR_METODE_PEMBAYARAN = data.getString("metode_pembayaran");
                this.VAR_NOMOR_PESANAN = data.getString("nomor_pesanan");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setDate(1, tanggalBayar);
                perintah.setLong(2, total);
                perintah.setString(3, metodePembayaran);
                perintah.setString(4, nomorPesanan);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void savePembayaran(Date tanggalBayar, long total, String metodePembayaran, String nomorPesanan) {
        try {
            String sql = "INSERT INTO data_pembayaran (tanggal_bayar,total,metode_pembayaran,nomor_pesanan) value"
                    + "('" + tanggalBayar + "', '" + total + "', '" + metodePembayaran + "', '" + nomorPesanan + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahPembayaran(Date tanggalBayar, long total, String metodePembayaran, String nomorPesanan) {
        try {
            DUPLIKASI = false;
            String sqlUbah = "update data_pembayaran set tanggal_bayar=?, total=?, metode_pembayaran=? "
                    + "where nomor_pesanan=?";

            String duplikasi = "SELECT * FROM data_pembayaran WHERE tanggal_bayar = ? AND total = ? "
                    + "AND metode_pembayaran = ? AND nomor_pesanan <> ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setDate(1, tanggalBayar);
            cekduplikasi.setLong(2, total);
            cekduplikasi.setString(3, metodePembayaran);
            cekduplikasi.setString(4, nomorPesanan);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_TANGGAL_BAYAR = data.getString("tanggal_bayar");
                this.VAR_TOTAL = data.getString("total");
                this.VAR_METODE_PEMBAYARAN = data.getString("metode_pembayaran");
                this.VAR_NOMOR_PESANAN = data.getString("nomor_pesanan");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setDate(1, tanggalBayar);
                perintah.setLong(2, total);
                perintah.setString(3, metodePembayaran);
                perintah.setString(4, nomorPesanan);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusPembayaran(String nomorPesanan) {
        try {
            String sqlHapus = "delete from data_pembayaran where nomor_pesanan = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, nomorPesanan);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== data_keluhan =====================
    // Tabel ini tidak punya primary key, kombinasi customer + nomor_pesanan dipakai sebagai kunci
    public void simpanKeluhan(int customer, String operator, String pokokPembahasan,
            String keluhan, String nomorPesanan) {
        try {
            String sqlSimpan = "insert into data_keluhan (customer, operator, pokok_pembahasan, keluhan, nomor_pesanan) "
                    + "values(?,?,?,?,?)";

            String duplikasi = "SELECT * FROM data_keluhan WHERE customer = ? AND nomor_pesanan = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, customer);
            cekduplikasi.setString(2, nomorPesanan);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_CUSTOMER = data.getString("customer");
                this.VAR_OPERATOR = data.getString("operator");
                this.VAR_POKOK_PEMBAHASAN = data.getString("pokok_pembahasan");
                this.VAR_KELUHAN = data.getString("keluhan");
                this.VAR_NOMOR_PESANAN = data.getString("nomor_pesanan");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, customer);
                perintah.setString(2, operator);
                perintah.setString(3, pokokPembahasan);
                perintah.setString(4, keluhan);
                perintah.setString(5, nomorPesanan);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveKeluhan(int customer, String operator, String pokokPembahasan,
            String keluhan, String nomorPesanan) {
        try {
            String sql = "INSERT INTO data_keluhan (customer,operator,pokok_pembahasan,keluhan,nomor_pesanan) value"
                    + "('" + customer + "', '" + operator + "', '" + pokokPembahasan + "', '" + keluhan + "', '" + nomorPesanan + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahKeluhan(int customer, String operator, String pokokPembahasan,
            String keluhan, String nomorPesanan) {
        try {
            DUPLIKASI = false;
            String sqlUbah = "update data_keluhan set operator=?, pokok_pembahasan=?, keluhan=? "
                    + "where customer=? and nomor_pesanan=?";

            String duplikasi = "SELECT * FROM data_keluhan WHERE customer = ? AND operator = ? "
                    + "AND pokok_pembahasan = ? AND keluhan = ? AND nomor_pesanan <> ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, customer);
            cekduplikasi.setString(2, operator);
            cekduplikasi.setString(3, pokokPembahasan);
            cekduplikasi.setString(4, keluhan);
            cekduplikasi.setString(5, nomorPesanan);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_CUSTOMER = data.getString("customer");
                this.VAR_OPERATOR = data.getString("operator");
                this.VAR_POKOK_PEMBAHASAN = data.getString("pokok_pembahasan");
                this.VAR_KELUHAN = data.getString("keluhan");
                this.VAR_NOMOR_PESANAN = data.getString("nomor_pesanan");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, operator);
                perintah.setString(2, pokokPembahasan);
                perintah.setString(3, keluhan);
                perintah.setInt(4, customer);
                perintah.setString(5, nomorPesanan);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusKeluhan(int customer, String nomorPesanan) {
        try {
            String sqlHapus = "delete from data_keluhan where customer = ? and nomor_pesanan = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, customer);
            perintah.setString(2, nomorPesanan);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== TAMPIL DATA (dari CRUD awal) =====================
    public void tampilBarang() {

        if (koneksidb == null) {
            return;
        }

        String sql = "SELECT * FROM data_barang";

        try (PreparedStatement perintah = koneksidb.prepareStatement(sql);
             ResultSet hasil = perintah.executeQuery()) {

            StringBuilder data = new StringBuilder();

            while (hasil.next()) {
                data.append("ID Barang: ").append(hasil.getString("id_barang")).append("\n");
                data.append("Nama Barang: ").append(hasil.getString("nama_barang")).append("\n");
                data.append("Deskripsi: ").append(hasil.getString("deskripsi_barang")).append("\n");
                data.append("Stok: ").append(hasil.getInt("stok")).append("\n");
                data.append("------------------------\n");
            }

            if (data.length() == 0) {
                data.append("Belum ada data barang");
            }

            JOptionPane.showMessageDialog(null, data.toString());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal menampilkan data: " + e.getMessage());
        }
    }

    // ===================== MODEL TABEL (untuk JTable) =====================
    private DefaultTableModel buatModel(String sql, String[] kolom) {
        DefaultTableModel model = new DefaultTableModel();
        for (String k : kolom) {
            model.addColumn(k);
        }

        try (PreparedStatement ps = koneksidb.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Object[] baris = new Object[kolom.length];
                for (int i = 0; i < kolom.length; i++) {
                    baris[i] = rs.getString(i + 1);
                }
                model.addRow(baris);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal mengambil data: " + e.getMessage());
        }
        return model;
    }

    public DefaultTableModel getModelBarang() {
        return buatModel("SELECT id_barang, nama_barang, deskripsi_barang, stok FROM data_barang",
                new String[]{"ID Barang", "Nama Barang", "Deskripsi", "Stok"});
    }

    public DefaultTableModel getModelPengguna() {
        return buatModel("SELECT id_1, password, email, nomor_telepon, alamat_lengkap FROM data_pengguna",
                new String[]{"ID", "Password", "Email", "Nomor Telepon", "Alamat Lengkap"});
    }

    public DefaultTableModel getModelPesanan() {
        return buatModel("SELECT tanggal_pesanan, nomor_pesanan, total_pembayaran, pajak, id_barang FROM data_pesanan",
                new String[]{"Tanggal Pesanan", "Nomor Pesanan", "Total Pembayaran", "Pajak", "ID Barang"});
    }

    public DefaultTableModel getModelPembayaran() {
        return buatModel("SELECT tanggal_bayar, total, metode_pembayaran, nomor_pesanan FROM data_pembayaran",
                new String[]{"Tanggal Bayar", "Total", "Metode Pembayaran", "Nomor Pesanan"});
    }

    public DefaultTableModel getModelKeluhan() {
        return buatModel("SELECT customer, operator, pokok_pembahasan, keluhan, nomor_pesanan FROM data_keluhan",
                new String[]{"Customer", "Operator", "Pokok Pembahasan", "Keluhan", "Nomor Pesanan"});
    }

    // ===================== TUTUP KONEKSI =====================
    public void tutupKoneksi() {
        try {
            if (koneksidb != null) {
                koneksidb.close();
                System.out.println("Koneksi database ditutup");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}