package com.ibik.pbo.Pembelajaran;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Latihan01 extends JFrame {

    public Latihan01() {
        setTitle("Latihan 01");
        setSize(340, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));

        Font fontJepang = new Font("Yu Gothic UI", Font.PLAIN, 13);
        Font fontThailand = new Font("Tahoma", Font.PLAIN, 13);
        Font fontLatin = new Font("Segoe UI", Font.PLAIN, 13);

        JButton btnJapan = new JButton("ハロー");
        btnJapan.setFont(fontJepang);
        btnJapan.setPreferredSize(new Dimension(95, 28));

        JButton btnThai = new JButton("ทุกคน");
        btnThai.setFont(fontThailand);
        btnThai.setPreferredSize(new Dimension(95, 28));

        JButton btnIbik = new JButton("IBIK");
        btnIbik.setFont(fontLatin);
        btnIbik.setPreferredSize(new Dimension(95, 28));
        
        btnJapan.addActionListener(e -> {
            JLabel msg = new JLabel("ハロー is a word for 'Hello'");
            msg.setFont(fontJepang);
            JOptionPane.showMessageDialog(this, msg, "You just click ハロー", JOptionPane.INFORMATION_MESSAGE);
        });

        btnThai.addActionListener(e -> {
            JLabel msg = new JLabel("ทุกคน is a word for 'Everyone'");
            msg.setFont(fontThailand);
            JOptionPane.showMessageDialog(this, msg, "You just click ทุกคน", JOptionPane.INFORMATION_MESSAGE);
        });

        btnIbik.addActionListener(e -> {
            JLabel msg = new JLabel("IBIK is an acronym for 'Institute Bisnis dan Informatika Kesatuan'");
            msg.setFont(fontLatin);
            JOptionPane.showMessageDialog(this, msg, "You just click IBIK", JOptionPane.INFORMATION_MESSAGE);
        });

        topPanel.add(btnJapan);
        topPanel.add(btnThai);
        bottomPanel.add(btnIbik);

        mainPanel.add(topPanel);
        mainPanel.add(bottomPanel);

        add(mainPanel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Latihan01 frame = new Latihan01();
            frame.setVisible(true);
        });
    }
}