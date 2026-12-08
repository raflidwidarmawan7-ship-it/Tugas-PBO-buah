package com.mycompany.smartfruitstore;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

public class DashboardController {

    private TokoBuah tokoBuah;
    private Runnable onLogoutCallback;
    private final List<Integer> indeksTampil = new ArrayList<>();

    @FXML
    private Label lblJudulToko;
    @FXML
    private Label lblKasirAktif;
    @FXML
    private Label lblStatusBar;
    @FXML
    private Label lblStatistik;

    @FXML
    private ToggleGroup tgJenisBuah;
    @FXML
    private RadioButton rbBuahLokal;
    @FXML
    private RadioButton rbBuahImport;
    @FXML
    private RadioButton rbBuahEksotis;

    @FXML
    private TextField tfKode;
    @FXML
    private Label lblErrorKode;
    @FXML
    private TextField tfNama;
    @FXML
    private Label lblErrorNama;
    @FXML
    private ComboBox<String> cbKategori;
    @FXML
    private Label lblErrorKategori;
    @FXML
    private TextField tfHarga;
    @FXML
    private Label lblErrorHarga;
    @FXML
    private DatePicker dpTanggalMasuk;
    @FXML
    private Label lblErrorTanggal;
    @FXML
    private Label lblKhusus;
    @FXML
    private TextField tfKhusus;
    @FXML
    private Label lblErrorKhusus;
    @FXML
    private TextArea taCatatan;
    @FXML
    private CheckBox chkTersedia;

    @FXML
    private TextField tfCariBuah;
    @FXML
    private ListView<String> lvBuah;

    @FXML
    private TextField tfIdPelanggan;
    @FXML
    private Label lblErrorIdPelanggan;
    @FXML
    private TextField tfNamaPelanggan;
    @FXML
    private Label lblErrorNamaPelanggan;
    @FXML
    private TextField tfEmailPelanggan;
    @FXML
    private Label lblErrorEmailPelanggan;
    @FXML
    private CheckBox chkSetujuMember;
    @FXML
    private Label lblErrorSetuju;
    @FXML
    private ListView<String> lvPelanggan;

    // --- TAB 3: TRANSAKSI & LOG ---
    @FXML
    private TextField tfIdPembeli;
    @FXML
    private ComboBox<String> cbPilihBuah;
    @FXML
    private TextField tfBeratKg;
    @FXML
    private DatePicker dpTanggalBeli;
    @FXML
    private TextArea taLogTransaksi;

    @FXML
    public void initialize() {
        cbKategori.getItems().addAll("Buah Segar", "Buah Musiman", "Buah Sitrus", "Buah Tropis", "Buah Premium");
        dpTanggalMasuk.setValue(LocalDate.now());
        dpTanggalBeli.setValue(LocalDate.now());
    }

    public void initData(TokoBuah toko, String namaKasir, Runnable onLogout) {
        this.tokoBuah = toko;
        this.onLogoutCallback = onLogout;

        lblJudulToko.setText(tokoBuah.getNamaToko().toUpperCase());
        lblKasirAktif.setText("Kasir: " + namaKasir);
        refreshSemuaTampilan();
    }

    @FXML
    private void handlePilihJenis(ActionEvent event) {
        if (rbBuahLokal.isSelected()) {
            lblKhusus.setText("Daerah Asal:");
            tfKhusus.setPromptText("Contoh: Lampung");
        } else if (rbBuahImport.isSelected()) {
            lblKhusus.setText("Negara Asal:");
            tfKhusus.setPromptText("Contoh: Australia");
        } else {
            lblKhusus.setText("Status Kelangkaan:");
            tfKhusus.setPromptText("Contoh: Langka Musiman");
        }
        lblErrorKhusus.setText("");
        tfKhusus.setStyle("");
    }

    @FXML
    private void handleAksiBuah(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnTambahBuah".equals(sumber.getId())) {
            prosesTambahBuah();
        } else if ("btnResetBuah".equals(sumber.getId())) {
            resetFormBuah();
            lblStatusBar.setText("Form tambah buah dibersihkan.");
        }
    }

    @FXML
    private void handleKeyFormBuah(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            prosesTambahBuah();
        }
    }

    private void prosesTambahBuah() {
        bersihkanErrorBuah();
        boolean isValid = true;

        String kode = tfKode.getText().trim();
        String nama = tfNama.getText().trim();
        String kategori = cbKategori.getValue();
        String teksHarga = tfHarga.getText().trim();
        LocalDate tanggalMasuk = dpTanggalMasuk.getValue();
        String teksKhusus = tfKhusus.getText().trim();

        if (kode.isEmpty()) {
            setErrorField(tfKode, lblErrorKode, "Kode buah wajib diisi.");
            isValid = false;
        }

        if (nama.isEmpty()) {
            setErrorField(tfNama, lblErrorNama, "Nama buah wajib diisi.");
            isValid = false;
        } else if (nama.length() < 3) {
            setErrorField(tfNama, lblErrorNama, "Nama buah minimal terdiri dari 3 karakter.");
            isValid = false;
        }

        if (kategori == null) {
            cbKategori.setStyle("-fx-border-color: #dc2626;");
            lblErrorKategori.setText("Silakan pilih salah satu kategori.");
            isValid = false;
        }

        if (tanggalMasuk == null) {
            dpTanggalMasuk.setStyle("-fx-border-color: #dc2626;");
            lblErrorTanggal.setText("Tanggal masuk wajib dipilih.");
            isValid = false;
        } else if (tanggalMasuk.isAfter(LocalDate.now())) {
            // VALIDASI 3: Range Check pada Tanggal
            dpTanggalMasuk.setStyle("-fx-border-color: #dc2626;");
            lblErrorTanggal.setText("Tanggal masuk tidak boleh melebihi hari ini.");
            isValid = false;
        }

        if (teksHarga.isEmpty()) {
            setErrorField(tfHarga, lblErrorHarga, "Harga per Kg wajib diisi.");
            isValid = false;
        }

        if (teksKhusus.isEmpty()) {
            setErrorField(tfKhusus, lblErrorKhusus, "Kolom ini wajib diisi.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Gagal",
                    "Data Buah Belum Lengkap",
                    "Periksa kembali kolom yang ditandai warna merah sebelum menyimpan.");
            return;
        }

        try {
            double harga = Double.parseDouble(teksHarga);
            Buah buahBaru;

            if (rbBuahLokal.isSelected()) {
                buahBaru = new BuahLokal(kode, nama, harga, teksKhusus);
            } else if (rbBuahImport.isSelected()) {
                buahBaru = new BuahImport(kode, nama, harga, teksKhusus);
            } else {
                buahBaru = new BuahEksotis(kode, nama, harga, teksKhusus);
            }

            buahBaru.setKategori(kategori);
            buahBaru.setTanggalMasuk(tanggalMasuk);
            buahBaru.setCatatan(taCatatan.getText().trim());
            buahBaru.setTersedia(chkTersedia.isSelected());

            tokoBuah.tambahBuah(buahBaru);
            resetFormBuah();
            refreshSemuaTampilan();

            lblStatusBar.setText("Buah \"" + nama + "\" berhasil ditambahkan.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Berhasil",
                    "Data buah berhasil ditambahkan ke " + tokoBuah.getNamaToko() + ".");

        } catch (NumberFormatException e) {
            setErrorField(tfHarga, lblErrorHarga, "Pastikan harga berupa angka valid.");
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Tipe Data",
                    "NumberFormatException Terdeteksi",
                    "Kolom Harga per Kg hanya boleh diisi angka (tanpa huruf/simbol).");
        } catch (IllegalArgumentException e) {
            setErrorField(tfHarga, lblErrorHarga, e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Aturan Bisnis Dilanggar",
                    "Nilai Harga Tidak Valid", e.getMessage());
        } catch (Exception e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Sistem",
                    "Gagal Menambahkan Buah", e.getMessage());
        }
    }

    @FXML
    private void handleLiveSearch(KeyEvent event) {
        muatListBuah(tfCariBuah.getText());
        lblStatusBar.setText("Filter aktif: \"" + tfCariBuah.getText() + "\"");
    }

    @FXML
    private void handleKlikDaftarBuah(MouseEvent event) {
        int idxList = lvBuah.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            return;
        }

        Buah terpilih = tokoBuah.getBuahInt(indeksTampil.get(idxList));

        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Detail Stok Buah",
                    terpilih.getNamaBuah(), terpilih.getDetailLengkap());
        } else if (event.getButton() == MouseButton.SECONDARY) {
            lblStatusBar.setText(String.format(
                    "Klik kanan pada '%s' di koordinat (%.0f, %.0f) — Gunakan tombol di bawah untuk Olahan Jus/Hapus.",
                    terpilih.getNamaBuah(), event.getX(), event.getY()));
        }
    }

    @FXML
    private void handleCariExact(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Cari Buah (Exact)", "Pencarian Nama Buah",
                "Masukkan nama lengkap buah:", "");

        hasil.ifPresent(namaCari -> {
            if (namaCari.trim().isEmpty()) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Input Kosong", "Nama buah pencarian tidak boleh kosong.");
                return;
            }
            try {
                Buah ditemukan = tokoBuah.cariBuahObjek(namaCari);
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Buah Ditemukan",
                        ditemukan.getNamaBuah(), ditemukan.getDetailLengkap());
            } catch (BuahTidakDitemukanException e) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Ditemukan",
                        "Custom Exception Tertangkap", e.getMessage());
            }
        });
    }

    @FXML
    private void handleBuatJus(ActionEvent event) {
        try {
            int idxList = lvBuah.getSelectionModel().getSelectedIndex();
            if (idxList < 0) {
                throw new NullPointerException("Pilih terlebih dahulu satu buah pada daftar sebelum memproses jus.");
            }
            Buah terpilih = tokoBuah.getBuahInt(indeksTampil.get(idxList));

            if (!(terpilih instanceof DapatDibuatJus)) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Didukung",
                        "Buah \"" + terpilih.getNamaBuah() + "\" tidak menerapkan kontrak DapatDibuatJus (khusus Buah Lokal/Eksotis).");
                return;
            }

            List<Integer> pilihanGula = List.of(0, 1, 2, 3, 4, 5);
            Optional<Integer> hasilGula = DialogHelper.tampilkanPilihan(
                    "Proses Olahan Jus", "Takaran Gula untuk: " + terpilih.getNamaBuah(),
                    "Pilih jumlah sendok gula (0 - 5):", 2, pilihanGula);

            hasilGula.ifPresent(sendokGula -> {
                ((DapatDibuatJus) terpilih).buatJus(sendokGula);
                lblStatusBar.setText("Jus " + terpilih.getNamaBuah() + " dibuat dengan " + sendokGula + " sendok gula.");
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Jus Siap Saji",
                        "Berhasil memproses jus \"" + terpilih.getNamaBuah() + "\" dengan takaran " + sendokGula + " sendok gula.");
            });
        } catch (NullPointerException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Ada Pilihan", e.getMessage());
        }
    }

    @FXML
    private void handleHapusBuah(ActionEvent event) {
        int idxList = lvBuah.getSelectionModel().getSelectedIndex();
        if (idxList < 0) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Dipilih",
                    "Pilih buah yang ingin dihapus dari daftar terlebih dahulu.");
            return;
        }

        int idxAsli = indeksTampil.get(idxList);
        Buah target = tokoBuah.getBuahInt(idxAsli);

        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Penghapusan",
                "Hapus Data Buah: " + target.getNamaBuah(),
                "Apakah Anda yakin ingin menghapus data buah ini secara permanen?");

        if (setuju) {
            tokoBuah.hapusBuah(idxAsli);
            refreshSemuaTampilan();
            lblStatusBar.setText("Buah \"" + target.getNamaBuah() + "\" telah dihapus.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Terhapus", "Data buah berhasil dihapus.");
        }
    }

    @FXML
    private void handleAksiPelanggan(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnResetPelanggan".equals(sumber.getId())) {
            resetFormPelanggan();
            return;
        }

        bersihkanErrorPelanggan();
        boolean isValid = true;

        String id = tfIdPelanggan.getText().trim();
        String nama = tfNamaPelanggan.getText().trim();
        String email = tfEmailPelanggan.getText().trim();

        if (id.isEmpty()) {
            setErrorField(tfIdPelanggan, lblErrorIdPelanggan, "ID Member / NPM wajib diisi.");
            isValid = false;
        } else if (!id.matches("\\d{10}")) {
            setErrorField(tfIdPelanggan, lblErrorIdPelanggan, "ID Member harus terdiri dari tepat 10 digit angka.");
            isValid = false;
        } else if (tokoBuah.isIdPelangganTerdaftar(id)) {
            setErrorField(tfIdPelanggan, lblErrorIdPelanggan, "ID " + id + " sudah terdaftar (duplikasi ditolak).");
            isValid = false;
        }

        if (nama.isEmpty()) {
            setErrorField(tfNamaPelanggan, lblErrorNamaPelanggan, "Nama lengkap wajib diisi.");
            isValid = false;
        } else if (nama.length() < 3) {
            setErrorField(tfNamaPelanggan, lblErrorNamaPelanggan, "Nama minimal 3 karakter.");
            isValid = false;
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            setErrorField(tfEmailPelanggan, lblErrorEmailPelanggan, "Format email tidak valid (cth: nama@unila.ac.id).");
            isValid = false;
        }

        if (!chkSetujuMember.isSelected()) {
            lblErrorSetuju.setText("Wajib menyetujui ketentuan keanggotaan toko.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Pelanggan Gagal",
                    "Periksa kembali kolom ID, Nama, Email, dan persetujuan ketentuan.");
            return;
        }

        tokoBuah.tambahPelanggan(new Pelanggan(id, nama, email));
        resetFormPelanggan();
        refreshSemuaTampilan();
        lblStatusBar.setText("Pelanggan baru terdaftar: " + nama + " (" + id + ")");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Pendaftaran Sukses",
                "Pelanggan " + nama + " berhasil didaftarkan ke sistem toko.");
    }

    @FXML
    private void handleProsesBeli(ActionEvent event) {
        String id = tfIdPembeli.getText().trim();
        int idxBuah = cbPilihBuah.getSelectionModel().getSelectedIndex();
        String teksBerat = tfBeratKg.getText().trim();
        LocalDate tglBeli = dpTanggalBeli.getValue();

        if (id.isEmpty() || idxBuah < 0 || teksBerat.isEmpty() || tglBeli == null) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Form Belum Lengkap",
                    "Lengkapi ID pelanggan, pilihan buah, berat beli (Kg), dan tanggal transaksi.");
            return;
        }

        Pelanggan pembeli = tokoBuah.getPelanggan(id);
        if (pembeli == null) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Pelanggan Tidak Ditemukan",
                    "ID \"" + id + "\" belum terdaftar. Daftarkan di tab Manajemen Pelanggan terlebih dahulu.");
            return;
        }

        Buah item = tokoBuah.getBuahInt(idxBuah);
        if (!item.isTersedia()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Stok Tidak Tersedia",
                    "Buah \"" + item.getNamaBuah() + "\" berstatus tidak tersedia untuk dijual.");
            return;
        }

        try {
            double beratKg = Double.parseDouble(teksBerat);
            if (beratKg <= 0) {
                throw new IllegalArgumentException("Berat pembelian harus lebih dari 0 Kg.");
            }

            String struk = TransaksiPembelian.prosesBeliGUI(pembeli, item, beratKg, tglBeli);
            tfBeratKg.clear();
            taLogTransaksi.setText(tokoBuah.bacaLogTransaksiTeks());
            lblStatusBar.setText("Transaksi penjualan dicatat untuk " + pembeli.getNama() + ".");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Struk Pembelian",
                    "Transaksi Berhasil", struk);

        } catch (NumberFormatException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Tipe Data",
                    "Berat pembelian (Kg) harus berupa angka (contoh: 1.5 atau 2).");
        } catch (IllegalArgumentException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Berat Tidak Valid", e.getMessage());
        }
    }

    @FXML
    private void handleMuatLog(ActionEvent event) {
        taLogTransaksi.setText(tokoBuah.bacaLogTransaksiTeks());
        lblStatusBar.setText("File log_transaksi.txt berhasil dimuat ulang.");
    }

    @FXML
    private void handleUbahNamaToko(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Ubah Nama Toko", "Pembaruan Identitas Toko",
                "Masukkan nama toko buah baru:", tokoBuah.getNamaToko());

        hasil.ifPresent(namaBaru -> {
            if (namaBaru.trim().length() < 3) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Nama Terlalu Pendek",
                        "Nama toko buah minimal 3 karakter.");
            } else {
                tokoBuah.setNamaToko(namaBaru.trim());
                lblJudulToko.setText(tokoBuah.getNamaToko().toUpperCase());
                lblStatusBar.setText("Nama toko diubah menjadi: " + namaBaru.trim());
            }
        });
    }

    @FXML
    public void handleSimpanData() {
        tokoBuah.simpanDataKeFile();
        lblStatusBar.setText("Data toko berhasil disimpan ke data_tokobuah.dat.");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Penyimpanan Berhasil",
                "Seluruh data buah dan pelanggan telah diserialisasi ke data_tokobuah.dat.");
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Logout", "Keluar dari Dashboard",
                "Data akan disimpan otomatis sebelum kembali ke halaman Login. Lanjutkan?");
        if (setuju && onLogoutCallback != null) {
            tokoBuah.simpanDataKeFile();
            onLogoutCallback.run();
        }
    }

    private void refreshSemuaTampilan() {
        muatListBuah(tfCariBuah.getText());

        lvPelanggan.getItems().clear();
        for (Pelanggan p : tokoBuah.getDaftarPelanggan()) {
            lvPelanggan.getItems().add(p.getId() + " — " + p.getNama() + " (" + p.getEmail() + ")");
        }

        cbPilihBuah.getItems().clear();
        for (Buah b : tokoBuah.getDaftarBuah()) {
            cbPilihBuah.getItems().add(String.format("%s — Rp %,.0f/Kg [%s]",
                    b.getNamaBuah(), b.getHargaPerKg(), b.getKategori()));
        }

        taLogTransaksi.setText(tokoBuah.bacaLogTransaksiTeks());
        lblStatistik.setText("Buah: " + tokoBuah.getJumlahBuah()
                + " | Pelanggan: " + tokoBuah.getJumlahPelanggan());
    }

    private void muatListBuah(String filter) {
        lvBuah.getItems().clear();
        indeksTampil.clear();

        String kunci = (filter == null) ? "" : filter.trim().toLowerCase();
        ArrayList<Buah> semua = tokoBuah.getDaftarBuah();

        for (int i = 0; i < semua.size(); i++) {
            Buah b = semua.get(i);
            if (kunci.isEmpty() || b.getNamaBuah().toLowerCase().contains(kunci)) {
                lvBuah.getItems().add((indeksTampil.size() + 1) + ". " + b.getInfoTeks()
                        + " [" + b.getKategori() + "]");
                indeksTampil.add(i);
            }
        }
    }

    private void setErrorField(TextField field, Label labelError, String pesan) {
        field.setStyle("-fx-border-color: #dc2626;");
        labelError.setText(pesan);
    }

    private void bersihkanErrorBuah() {
        tfKode.setStyle("");
        lblErrorKode.setText("");
        tfNama.setStyle("");
        lblErrorNama.setText("");
        cbKategori.setStyle("");
        lblErrorKategori.setText("");
        tfHarga.setStyle("");
        lblErrorHarga.setText("");
        dpTanggalMasuk.setStyle("");
        lblErrorTanggal.setText("");
        tfKhusus.setStyle("");
        lblErrorKhusus.setText("");
    }

    private void resetFormBuah() {
        tfKode.clear();
        tfNama.clear();
        cbKategori.setValue(null);
        tfHarga.clear();
        dpTanggalMasuk.setValue(LocalDate.now());
        tfKhusus.clear();
        taCatatan.clear();
        chkTersedia.setSelected(true);
        bersihkanErrorBuah();
    }

    private void bersihkanErrorPelanggan() {
        tfIdPelanggan.setStyle("");
        lblErrorIdPelanggan.setText("");
        tfNamaPelanggan.setStyle("");
        lblErrorNamaPelanggan.setText("");
        tfEmailPelanggan.setStyle("");
        lblErrorEmailPelanggan.setText("");
        lblErrorSetuju.setText("");
    }

    private void resetFormPelanggan() {
        tfIdPelanggan.clear();
        tfNamaPelanggan.clear();
        tfEmailPelanggan.clear();
        chkSetujuMember.setSelected(false);
        bersihkanErrorPelanggan();
    }
}
