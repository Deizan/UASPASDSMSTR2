package UASPrakt16;

// Class Buku16 merepresentasikan data sebuah buku
public class Buku16 {

    // Atribut untuk menyimpan informasi buku
    String kodeBuku;    // Kode unik buku sebagai identitas dan kunci BST
    String judul;       // Judul buku
    String penulis;     // Nama penulis buku
    int tahunTerbit;    // Tahun buku diterbitkan

    // Constructor berparameter untuk menginisialisasi semua atribut buku
    public Buku16(String kodeBuku, String judul, String penulis, int tahunTerbit) {
        this.kodeBuku = kodeBuku;
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    // Method untuk menampilkan seluruh informasi buku ke layar
    public void tampilInformasi() {
        System.out.println("Kode Buku   : " + kodeBuku);
        System.out.println("Judul       : " + judul);
        System.out.println("Penulis     : " + penulis);
        System.out.println("Tahun Terbit: " + tahunTerbit);
    }
}