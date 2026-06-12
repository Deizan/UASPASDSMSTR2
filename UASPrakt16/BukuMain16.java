package UASPrakt16;

public class BukuMain16 {
    public static void main(String[] args) {

        BinarySearchTreeBuku16 bst = new BinarySearchTreeBuku16();

        // Input data awal
        bst.add(new Buku16("BK105", "Struktur Data",     "Andi",  2020));
        bst.add(new Buku16("BK102", "Algoritma Dasar",   "Budi",  2019));
        bst.add(new Buku16("BK108", "Basis Data",        "Citra", 2021));
        bst.add(new Buku16("BK101", "Pemrograman Java",  "Dewi",  2018));
        bst.add(new Buku16("BK104", "Sistem Operasi",    "Eka",   2022));
        bst.add(new Buku16("BK107", "Jaringan Komputer", "Fajar", 2017));

        // 1. In-Order Traversal
        System.out.println("============================================");
        System.out.println("       DATA BUKU (IN-ORDER TRAVERSAL)       ");
        System.out.println("============================================");
        bst.traverseInOrder(bst.getRoot());

        // 2. Pre-Order Traversal
        System.out.println("============================================");
        System.out.println("       DATA BUKU (PRE-ORDER TRAVERSAL)      ");
        System.out.println("============================================");
        bst.traversePreOrder(bst.getRoot());

        // 3. Pencarian BK104
        System.out.println("============================================");
        System.out.println("             PENCARIAN BUKU                 ");
        System.out.println("============================================");
        String cariBK104 = "BK104";
        System.out.println("Pencarian " + cariBK104 + ": " + (bst.find(cariBK104) ? "ditemukan" : "tidak ditemukan"));

        // 4. Pencarian BK110
        String cariBK110 = "BK110";
        System.out.println("Pencarian " + cariBK110 + ": " + (bst.find(cariBK110) ? "ditemukan" : "tidak ditemukan"));

        // 5. Jumlah buku
        System.out.println("============================================");
        System.out.println("           JUMLAH BUKU DALAM TREE          ");
        System.out.println("============================================");
        System.out.println("Jumlah buku: " + bst.hitungJumlahBuku(bst.getRoot()));

        // 6. Buku tertua
        System.out.println("============================================");
        System.out.println("      BUKU DENGAN TAHUN TERBIT TERTUA      ");
        System.out.println("============================================");
        Buku16 tertua = bst.cariBukuTertua(bst.getRoot());
        if (tertua != null) {
            System.out.println("Buku tertua:");
            tertua.tampilInformasi();
        }
        System.out.println("============================================");
    }
}