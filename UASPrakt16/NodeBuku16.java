package UASPrakt16;

// Class NodeBuku16 merepresentasikan satu node dalam Binary Search Tree
public class NodeBuku16 {

    Buku16 data;        // Data buku yang disimpan dalam node ini
    NodeBuku16 left;    // Pointer ke node anak kiri (kodeBuku lebih kecil)
    NodeBuku16 right;   // Pointer ke node anak kanan (kodeBuku lebih besar)

    // Constructor untuk membuat node baru dengan data buku
    // Anak kiri dan kanan diinisialisasi null (belum punya anak)
    public NodeBuku16(Buku16 data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}