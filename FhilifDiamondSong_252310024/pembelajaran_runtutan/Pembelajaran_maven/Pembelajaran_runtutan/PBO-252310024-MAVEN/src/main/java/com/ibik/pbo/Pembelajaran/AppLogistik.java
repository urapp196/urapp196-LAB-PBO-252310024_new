package com.ibik.pbo.Pembelajaran;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import javax.swing.JOptionPane;

public class AppLogistik {

    private static final ArrayList<ArrayList<String>> daftarPesanan = new ArrayList<>();
    private static int nomorUrutResi = 1001;

    public static void main(String[] args) {
        while (true) {
            String menuText = "=== PT. XYZ LOGISTIK ANTAR PULAU ===\n"
                    + "1. Input Pesanan\n"
                    + "2. Tracking Pesanan\n"
                    + "3. Keluar\n\n"
                    + "Pilih menu (1-3):";

            String inputMenu = JOptionPane.showInputDialog(null, menuText, "Menu Utama PT. XYZ", JOptionPane.QUESTION_MESSAGE);

            if (inputMenu == null) {
                konfirmasiKeluar();
                continue;
            }

            int pilihan;
            try {
                pilihan = Integer.parseInt(inputMenu.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Masukan angka", "Error Info", JOptionPane.ERROR_MESSAGE);
                continue;
            }

            switch (pilihan) {
                case 1:
                    inputPesanan();
                    break;
                case 2:
                    trackingPesanan();
                    break;
                case 3:
                    konfirmasiKeluar();
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Pilihan menu tidak tersedia (pilih 1-3).", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    break;
            }
        }
    }

    private static void inputPesanan() {
        String namaPengirim = JOptionPane.showInputDialog(null, "Masukkan Nama Pengirim:", "Input Pesanan", JOptionPane.QUESTION_MESSAGE);
        if (namaPengirim == null) {
            konfirmasiKeluar();
            return;
        }
        if (namaPengirim.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nama pengirim tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String tujuan = JOptionPane.showInputDialog(null, "Masukkan Kota/Pulau Tujuan:", "Input Pesanan", JOptionPane.QUESTION_MESSAGE);
        if (tujuan == null) {
            konfirmasiKeluar();
            return;
        }
        if (tujuan.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Tujuan pengiriman tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double beratGram;
        while (true) {
            String inputBerat = JOptionPane.showInputDialog(null, "Masukkan Berat Barang (gram):", "Input Pesanan", JOptionPane.QUESTION_MESSAGE);
            if (inputBerat == null) {
                konfirmasiKeluar();
                return;
            }
            try {
                beratGram = Double.parseDouble(inputBerat.trim());
                if (beratGram <= 0) {
                    JOptionPane.showMessageDialog(null, "Berat barang harus lebih dari 0 gram.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Masukan angka", "Error Info", JOptionPane.ERROR_MESSAGE);
            }
        }

        double jarakKm;
        while (true) {
            String inputJarak = JOptionPane.showInputDialog(null, "Masukkan Jarak Tempuh (km):", "Input Pesanan", JOptionPane.QUESTION_MESSAGE);
            if (inputJarak == null) {
                konfirmasiKeluar();
                return;
            }
            try {
                jarakKm = Double.parseDouble(inputJarak.trim());
                if (jarakKm <= 0) {
                    JOptionPane.showMessageDialog(null, "Jarak tempuh harus lebih dari 0 km.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Masukan angka", "Error Info", JOptionPane.ERROR_MESSAGE);
            }
        }

        int kelipatanBerat = (int) Math.ceil(beratGram / 100.0);
        int biayaBerat = kelipatanBerat * 5000;

        int kelipatanJarak = (int) Math.ceil(jarakKm / 10.0);
        int biayaJarak = kelipatanJarak * 8000;

        int totalBiaya = biayaBerat + biayaJarak;

        String noResi = "XYZ-" + (nomorUrutResi++);
        String status = "Paket Diterima & Sedang Dikirim Antar Pulau";
        String totalBiayaFormatted = formatRupiah(totalBiaya);

        ArrayList<String> pesanan = new ArrayList<>();
        pesanan.add(noResi);
        pesanan.add(namaPengirim.trim());
        pesanan.add(tujuan.trim());
        pesanan.add(String.valueOf(beratGram));
        pesanan.add(String.valueOf(jarakKm));
        pesanan.add(totalBiayaFormatted);
        pesanan.add(status);
        daftarPesanan.add(pesanan);

        String ringkasan = "PESANAN BERHASIL DIBUAT\n"
                + "----------------------------------------\n"
                + "Nomor Resi    : " + noResi + "\n"
                + "Pengirim      : " + namaPengirim.trim() + "\n"
                + "Tujuan        : " + tujuan.trim() + "\n"
                + "Berat Barang  : " + beratGram + " gr (" + kelipatanBerat + " x Rp 5.000)\n"
                + "Jarak Tempuh  : " + jarakKm + " km (" + kelipatanJarak + " x Rp 8.000)\n"
                + "Total Ongkir  : " + totalBiayaFormatted + "\n"
                + "Status        : " + status + "\n"
                + "----------------------------------------\n"
                + "Simpan nomor resi untuk melacak pesanan.";

        JOptionPane.showMessageDialog(null, ringkasan, "Bukti Pengiriman PT. XYZ", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void trackingPesanan() {
        if (daftarPesanan.isEmpty()) {
            JOptionPane.showMessageDialog(
                    null,
                    "Belum ada data pesanan. Silakan lakukan Input Pesanan terlebih dahulu!",
                    "Akses Ditolak",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String cariResi = JOptionPane.showInputDialog(null, "Masukkan Nomor Resi (contoh: XYZ-1001):", "Tracking Pesanan", JOptionPane.QUESTION_MESSAGE);

        if (cariResi == null) {
            konfirmasiKeluar();
            return;
        }

        ArrayList<String> hasil = null;
        for (ArrayList<String> pesanan : daftarPesanan) {
            if (pesanan.get(0).equalsIgnoreCase(cariResi.trim())) {
                hasil = pesanan;
                break;
            }
        }

        if (hasil == null) {
            JOptionPane.showMessageDialog(null, "Data tidak ditemukan", "Error Info", JOptionPane.ERROR_MESSAGE);
        } else {
            String detailTracking = "HASIL TRACKING PENGIRIMAN\n"
                    + "----------------------------------------\n"
                    + "Nomor Resi   : " + hasil.get(0) + "\n"
                    + "Pengirim     : " + hasil.get(1) + "\n"
                    + "Tujuan       : " + hasil.get(2) + "\n"
                    + "Berat Barang : " + hasil.get(3) + " gr\n"
                    + "Jarak Tempuh : " + hasil.get(4) + " km\n"
                    + "Total Biaya  : " + hasil.get(5) + "\n"
                    + "Status       : " + hasil.get(6) + "\n"
                    + "----------------------------------------";
            JOptionPane.showMessageDialog(null, detailTracking, "Status Pengiriman PT. XYZ", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private static void konfirmasiKeluar() {
        int jawab = JOptionPane.showConfirmDialog(
                null,
                "Apakah anda ingin keluar ?",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION
        );
        if (jawab == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    private static String formatRupiah(int nominal) {
        NumberFormat kursIndonesia = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        return kursIndonesia.format(nominal);
    }
}