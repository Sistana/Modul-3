import java.io.*;
import java.util.*;

public class Buku {
    String judul;
    List<Penulis> penulis;
    Kategori kategori;
    String sinopsis;  

    // constructor 
    public Buku(String judul, List<Penulis> penulis, Kategori kategori, String sinopsis) {
        this.judul = judul;
        this.penulis = penulis;
        this.kategori = kategori;
        this.sinopsis = sinopsis;
    }

    public void tampilkanBuku() {
        System.out.print("- " + judul + " | Penulis: ");
        for (int i = 0; i < penulis.size(); i++) {
            System.out.print(penulis.get(i).nama);
            if (i < penulis.size() - 1) System.out.print(", ");
        }
        System.out.println("\n  Sinopsis: " + sinopsis);
    }

    // Hitung jumlah kata pada sinopsis
    public int hitungJumlahKata() {
        String[] kata = sinopsis.trim().split("\\s+");
        return kata.length;
    }

    // Cek tingkat kesamaan (0 - 100%)
    public double cekKesamaan(Buku bukuLain) {
        int totalAtribut = 4;
        int sama = 0;

        // bandingkan judul
        if (this.judul.equalsIgnoreCase(bukuLain.judul)) sama++;

        // bandingkan kategori
        if (this.kategori.nama.equalsIgnoreCase(bukuLain.kategori.nama)) sama++;

        // bandingkan sinopsis
        if (this.sinopsis.equalsIgnoreCase(bukuLain.sinopsis)) sama++;

        // bandingkan penulis (hanya cek jumlah & nama sama persis)
        if (this.penulis.size() == bukuLain.penulis.size()) {
            boolean semuaSama = true;
            for (int i = 0; i < penulis.size(); i++) {
                if (!this.penulis.get(i).nama.equalsIgnoreCase(bukuLain.penulis.get(i).nama)) {
                    semuaSama = false;
                    break;
                }
            }
            if (semuaSama) sama++;
        }

        // hasil dalam persen
        return (sama * 100.0) / totalAtribut;
    }

    // (5) Method copy
    public Buku copy() {
        return new Buku(
                this.judul,
                this.penulis,
                this.kategori,
                this.sinopsis
        );
    }
    // baca file
    public void bacaFile(String pathFile) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(pathFile));
            String line = br.readLine();

            if (line != null) {
                String[] data = line.split(";");

                this.judul = data[0];

                this.penulis = new ArrayList<>();
                this.penulis.add(new Penulis(data[1]));
            }

            br.close();

        } catch (IOException e) {
            System.out.println(" Gagal membaca file.");
        }
    }
    // simpan ke file
    public void simpanFile(String namaFile) {
        try {
            FileWriter fw = new FileWriter(namaFile);

            fw.write(judul + ";");

            for (int i = 0; i < penulis.size(); i++) {
                fw.write(penulis.get(i).nama);

                if (i < penulis.size() - 1) {
                    fw.write(",");
                }
            }

            fw.close();

        } catch (IOException e) {
            System.out.println("Gagal menyimpan file.");
        }
    }

    //royalti
    public double hitungRoyalti(double hargaBuku) {
        return hargaBuku * 0.10;
    }

    // Royalti dengan persen tertentu
    public double hitungRoyalti(double hargaBuku, double persen) {
        return hargaBuku * (persen / 100);
    }
}