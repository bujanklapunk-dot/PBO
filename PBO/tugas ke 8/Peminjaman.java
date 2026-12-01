/**
 * INTERFACE
 * Kontrak untuk koleksi yang BISA dipinjam anggota.
 * Hanya kelas yang meng-implements interface ini yang punya kemampuan pinjam & kembalikan.
 */
public interface Peminjaman {

    void pinjam(String namaAnggota);

    void kembalikan();
}
