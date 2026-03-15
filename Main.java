import java.util.List;

public class Main {
    public static void main(String[] args) {

        // membuat kategori
        Kategori teknologi = new Kategori("Teknologi");

        // membuat buku
        Buku buku1 = new Buku(
                "DILAN 1990",
                List.of(new Penulis("Pidi Baiq")),
                teknologi,
                "Kisah romantis remaja tahun 90-an di Bandung, di mana Dilan berusaha menaklukkan hati Milea melalui gombalan yang khas. "
        );

        // menambahkan buku ke kategori
        teknologi.tambahBuku(buku1);

        System.out.println(" ");
        System.out.println("=== DATA BUKU ===");
        buku1.tampilkanBuku();

        // menghitung jumlah kata sinopsis
        System.out.println("\nJumlah kata sinopsis: " + buku1.hitungJumlahKata());

        // menghitung royalti
        double r1 = buku1.hitungRoyalti(100000);
        double r2 = buku1.hitungRoyalti(100000, 15);

        System.out.println("\n=== PERHITUNGAN ROYALTI ===");
        System.out.println("Royalti 10%: " + r1);
        System.out.println("Royalti 15%: " + r2);

        // menyimpan buku ke file
        buku1.simpanFile("buku.txt");
        System.out.println("\nData buku berhasil disimpan ke file buku.txt");

        // membaca buku dari file
        buku1.bacaFile("buku.txt");
        System.out.println("\nData buku setelah dibaca dari file:");
        buku1.tampilkanBuku();
    }
}