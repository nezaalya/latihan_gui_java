# Latihan GUI Java (Swing)

Tugas eksplorasi materi Graphical User Interface pada Java. Programnya berupa form biodata mahasiswa sederhana yang dibuat menggunakan Java Swing.

Nama : Neza Alya Ramdhani
NIM  : F1D02510086

## Tampilan Program

<img width="326" height="307" alt="tampilan program" src="https://github.com/user-attachments/assets/76b15268-4d19-4507-af7d-5167134b63e7" />

## Yang Dipakai di Program

- Top-level container: `JFrame` sebagai jendela utama
- Intermediate container: `JPanel` untuk mengelompokkan komponen dan `JScrollPane` untuk area hasil
- Atomic component: `JLabel`, `JTextField`, `JComboBox`, `JCheckBox`, `JButton`, dan `JTextArea`
- Layout: `BorderLayout` untuk susunan utama, `GridLayout` untuk form, dan `FlowLayout` untuk tombol
- Event listener: `ActionListener` untuk tombol Tampilkan dan Reset, lalu `MouseAdapter` dan `WindowAdapter` sebagai adapter class

## Cara Kerja Singkat

1. User mengisi nama, NIM, program studi, dan status.
2. Saat tombol Tampilkan diklik, data ditampilkan di kotak hasil. Kalau nama atau NIM masih kosong, muncul pesan peringatan.
3. Tombol Reset mengosongkan semua isian.
4. Tombol Tampilkan berubah warna saat kursor diarahkan ke atasnya.
5. Saat jendela ditutup, muncul konfirmasi dulu sebelum program keluar.

## Cara Menjalankan

Pastikan JDK sudah terpasang, lalu jalankan di terminal:

```
javac GuiLatihan.java
java GuiLatihan
```
