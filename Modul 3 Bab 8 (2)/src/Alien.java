
public class Alien implements MakhlukHidup, Identitas {
    private String nama;
    private int umur;

    // Konstruktor
    public Alien(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    // --- Implementasi Interface MakhlukHidup ---
    @Override
    public void makan() {
        System.out.println("Alien menyerap energi kosmik dari bintang");
    }

    @Override
    public void berjalan() {
        System.out.println("Alien melayang di udara menggunakan anti-gravitasi");
    }

    @Override
    public void bersuara() {
        System.out.println("Alien berkomunikasi melalui telepati pikiran");
    }

    // --- Implementasi Interface Identitas ---
    @Override
    public void tampilkanNama() {
        System.out.println("Nama Alien: " + this.nama);
    }

    @Override
    public void tampilkanUmur() {
        System.out.println("Umur Alien: " + this.umur + " tahun galaksi");
    }

    // --- METHOD BARU (Berbeda dari objek sebelumnya) ---
    public void teleportasi() {
        System.out.println("Zleppp! " + this.nama + " berpindah tempat dalam sekejap mata.");
    }
}