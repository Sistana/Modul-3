import java.util.ArrayList;

public class Kategori {
    String nama;
    ArrayList<Buku> bukuList = new ArrayList<>();

    public Kategori(String nama) {
        this.nama = nama;
    }

    public void tambahBuku(Buku b) {
        bukuList.add(b);
    }
}
