package UASPrakt16;

// Class BinarySearchTreeBuku16 mengelola seluruh operasi pada BST
public class BinarySearchTreeBuku16 {

    // Root adalah node paling atas / akar dari tree
    private NodeBuku16 root;

    // Constructor: saat pertama dibuat, tree masih kosong (root = null)
    public BinarySearchTreeBuku16() {
        root = null;
    }

    // Mengecek apakah tree masih kosong
    // Return true jika belum ada node sama sekali
    public boolean isEmpty() {
        return root == null;
    }

    // Menambahkan buku baru ke dalam tree sesuai aturan BST
    // Urutan didasarkan pada kodeBuku secara ascending (A-Z)
    public void add(Buku16 data) {
        // Buat node baru dari data buku yang diterima
        NodeBuku16 newNode = new NodeBuku16(data);

        // Jika tree masih kosong, node baru langsung menjadi root
        if (isEmpty()) {
            root = newNode;
        } else {
            // Mulai penelusuran dari root untuk mencari posisi yang tepat
            NodeBuku16 current = root;

            while (true) {
                // Bandingkan kodeBuku baru dengan kodeBuku node saat ini
                int cmp = data.kodeBuku.compareTo(current.data.kodeBuku);

                if (cmp < 0) {
                    // kodeBuku baru lebih kecil → masuk ke subtree kiri
                    if (current.left == null) {
                        // Posisi kiri kosong, langsung sisipkan di sini
                        current.left = newNode;
                        break;
                    } else {
                        // Lanjut telusuri ke node kiri
                        current = current.left;
                    }
                } else if (cmp > 0) {
                    // kodeBuku baru lebih besar → masuk ke subtree kanan
                    if (current.right == null) {
                        // Posisi kanan kosong, langsung sisipkan di sini
                        current.right = newNode;
                        break;
                    } else {
                        // Lanjut telusuri ke node kanan
                        current = current.right;
                    }
                } else {
                    // kodeBuku sama persis → duplikat, tidak ditambahkan
                    System.out.println("Kode buku " + data.kodeBuku + " sudah ada di tree.");
                    break;
                }
            }
        }
    }

    // Mencari buku berdasarkan kodeBuku secara iteratif
    // Memanfaatkan sifat BST agar pencarian lebih efisien (O log n)
    // Return true jika ditemukan, false jika tidak ada
    public boolean find(String kodeBuku) {
        // Mulai dari root
        NodeBuku16 current = root;

        while (current != null) {
            // Bandingkan kode yang dicari dengan kode node saat ini
            int cmp = kodeBuku.compareTo(current.data.kodeBuku);

            if (cmp == 0) {
                // Kode cocok, buku ditemukan
                return true;
            } else if (cmp < 0) {
                // Kode lebih kecil → cari ke subtree kiri
                current = current.left;
            } else {
                // Kode lebih besar → cari ke subtree kanan
                current = current.right;
            }
        }

        // Sudah habis ditelusuri tapi tidak ditemukan
        return false;
    }

    // Traversal In-Order: Left → Root → Right
    // Menghasilkan urutan data ascending berdasarkan kodeBuku
    public void traverseInOrder(NodeBuku16 node) {
        if (node != null) {
            traverseInOrder(node.left);     // Kunjungi subtree kiri dulu
            node.data.tampilInformasi();    // Tampilkan data node saat ini
            System.out.println("----------------------------");
            traverseInOrder(node.right);    // Kunjungi subtree kanan
        }
    }

    // Traversal Pre-Order: Root → Left → Right
    // Node saat ini ditampilkan sebelum anak-anaknya
    public void traversePreOrder(NodeBuku16 node) {
        if (node != null) {
            node.data.tampilInformasi();    // Tampilkan data node saat ini dulu
            System.out.println("----------------------------");
            traversePreOrder(node.left);    // Kunjungi subtree kiri
            traversePreOrder(node.right);   // Kunjungi subtree kanan
        }
    }

    // Menghitung total jumlah node (buku) dalam tree secara rekursif
    // Setiap node dihitung 1, ditambah jumlah node di kiri dan kanan
    public int hitungJumlahBuku(NodeBuku16 node) {
        if (node == null) return 0; // Basis rekursi: node kosong bernilai 0
        return 1 + hitungJumlahBuku(node.left) + hitungJumlahBuku(node.right);
    }

    // Mencari buku dengan tahun terbit paling lama (terkecil) secara rekursif
    // Seluruh node ditelusuri karena tahun terbit tidak mengikuti urutan BST
    public Buku16 cariBukuTertua(NodeBuku16 node) {
        // Basis rekursi: jika node null, kembalikan null
        if (node == null) return null;

        // Asumsikan node saat ini adalah yang tertua dulu
        Buku16 tertua = node.data;

        // Cek apakah ada yang lebih tua di subtree kiri
        Buku16 kiri = cariBukuTertua(node.left);
        if (kiri != null && kiri.tahunTerbit < tertua.tahunTerbit) {
            tertua = kiri; // Update jika kiri lebih tua
        }

        // Cek apakah ada yang lebih tua di subtree kanan
        Buku16 kanan = cariBukuTertua(node.right);
        if (kanan != null && kanan.tahunTerbit < tertua.tahunTerbit) {
            tertua = kanan; // Update jika kanan lebih tua
        }

        // Kembalikan buku dengan tahun terbit terkecil yang ditemukan
        return tertua;
    }

    // Getter untuk mengakses root dari luar class (digunakan di Main)
    public NodeBuku16 getRoot() {
        return root;
    }
}