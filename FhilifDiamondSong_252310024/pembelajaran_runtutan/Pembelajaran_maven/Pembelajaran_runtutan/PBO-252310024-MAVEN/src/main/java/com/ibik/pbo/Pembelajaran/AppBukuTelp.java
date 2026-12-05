package com.ibik.pbo.Pembelajaran;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class AppBukuTelp {

    public static void main(String[] args) {
        ArrayList<String> header = new ArrayList<>();
        header.add("Nama Lengkap");
        header.add("Alamat");
        header.add("No Telp");

        ArrayList<ArrayList<String>> bukuTelepon = new ArrayList<>();

        tambahKontak(bukuTelepon, "Septian Cahyadi", "Dramaga cantik residance II, Bogor", "+62 899-9506-210");
        tambahKontak(bukuTelepon, "Isnan Mulia", "Jl.Manunggal, Bogor", "+62 819-3208-0875");
        tambahKontak(bukuTelepon, "Edi Nurachmand", "Taman Cimanggu Permai, Bogor", "+62 856-9380-0384");

        int lanjut = JOptionPane.showConfirmDialog(
                null,
                "Data awal tabel sudah dimuat.\nApakah Anda ingin menambahkan data buku telepon baru?",
                "Form Buku Telepon",
                JOptionPane.YES_NO_OPTION
        );

        while (lanjut == JOptionPane.YES_OPTION) {
            String nama = JOptionPane.showInputDialog(null, "Masukkan Nama Lengkap:", "Input Buku Telepon", JOptionPane.QUESTION_MESSAGE);
            if (nama == null) break;

            String alamat = JOptionPane.showInputDialog(null, "Masukkan Alamat:", "Input Buku Telepon", JOptionPane.QUESTION_MESSAGE);
            if (alamat == null) break;

            String noTelp = JOptionPane.showInputDialog(null, "Masukkan No Telp:", "Input Buku Telepon", JOptionPane.QUESTION_MESSAGE);
            if (noTelp == null) break;

            if (!nama.trim().isEmpty() && !alamat.trim().isEmpty() && !noTelp.trim().isEmpty()) {
                tambahKontak(bukuTelepon, nama.trim(), alamat.trim(), noTelp.trim());
                JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Semua field wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            }

            lanjut = JOptionPane.showConfirmDialog(
                    null,
                    "Apakah ingin menambah data kontak lagi?",
                    "Konfirmasi",
                    JOptionPane.YES_NO_OPTION
            );
        }

        tampilkanData(header, bukuTelepon);
    }

    private static void tambahKontak(ArrayList<ArrayList<String>> tabel, String nama, String alamat, String noTelp) {
        ArrayList<String> baris = new ArrayList<>();
        baris.add(nama);
        baris.add(alamat);
        baris.add(noTelp);
        tabel.add(baris);
    }

    private static void tampilkanData(ArrayList<String> header, ArrayList<ArrayList<String>> tabel) {
        StringBuilder sb = new StringBuilder();
        sb.append("DAFTAR BUKU TELEPON\n");
        sb.append("====================================================================\n");
        sb.append(String.format("%-4s | %-20s | %-34s | %-18s\n",
                "No", header.get(0), header.get(1), header.get(2)));
        sb.append("--------------------------------------------------------------------\n");

        for (int i = 0; i < tabel.size(); i++) {
            ArrayList<String> baris = tabel.get(i);
            sb.append(String.format("%-4d | %-20s | %-34s | %-18s\n",
                    (i + 1), baris.get(0), baris.get(1), baris.get(2)));
        }
        sb.append("====================================================================");

        JOptionPane.showMessageDialog(null, sb.toString(), "Data Buku Telepon", JOptionPane.INFORMATION_MESSAGE);
    }
}