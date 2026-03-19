import java.io.*;

public class Buku {

    private String judulBuku;
    private int tahun;
    private String warnaBuku;
    private String sinopsis;
    private Kategori kategori;
    private Penulis penulis;

    // Constructor
    public Buku(String judulBuku, int tahun, String warnaBuku, String sinopsis, Kategori kategori, Penulis penulis) {
        this.judulBuku = judulBuku;
        this.tahun = tahun;
        this.warnaBuku = warnaBuku;
        this.sinopsis = sinopsis;
        this.kategori = kategori;
        this.penulis = penulis;
    }

    // Hitung jumlah kata
    public int hitungJumlahKata() {
        return sinopsis.split(" ").length;
    }

    // Cek kesamaan
    public int cekKesamaan(Buku b) {
        int sama = 0;
        int total = 6;

        if (this.judulBuku.equals(b.judulBuku)) sama++;
        if (this.tahun == b.tahun) sama++;
        if (this.warnaBuku.equals(b.warnaBuku)) sama++;
        if (this.sinopsis.equals(b.sinopsis)) sama++;
        if (this.kategori.getNamaKategori().equals(b.kategori.getNamaKategori())) sama++;
        if (this.penulis.getNamaPenulis().equals(b.penulis.getNamaPenulis())) sama++;

        return (sama * 100) / total;
    }

    // Copy object
    public Buku copy() {
        return new Buku(judulBuku, tahun, warnaBuku, sinopsis, kategori, penulis);
    }

    // Tampilkan data
    public void tampilkan() {
        System.out.println("Judul : " + judulBuku +
                ", Tahun : " + tahun +
                ", Warna : " + warnaBuku +
                ", Penulis : " + penulis.getNamaPenulis() +
                ", Sinopsis : " + sinopsis);
    }

    // ================= FILE HANDLING =================

    public void bacaFile(String pathFile) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(pathFile));
            String data = br.readLine();
            br.close();

            String[] bagian = data.split(";");

            this.judulBuku = bagian[0].trim();
            this.penulis = new Penulis(bagian[1].trim());

        } catch (Exception e) {
            System.out.println("Error baca file: " + e.getMessage());
        }
    }

    public void simpanFile(String namaFile) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(namaFile));

            bw.write(judulBuku + ";" + penulis.getNamaPenulis());

            bw.close();
            System.out.println("Berhasil simpan ke file!");

        } catch (Exception e) {
            System.out.println("Error simpan file: " + e.getMessage());
        }
    }

    // ================= ROYALTI =================

    public double hitungRoyalti(double hargaBuku) {
        return hargaBuku * 0.10;
    }

    public double hitungRoyalti(double hargaBuku, double persen) {
        return hargaBuku * (persen / 100);
    }
}