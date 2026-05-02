
public class Manusia implements MakhlukHidup, Identitas {
    private String nama;
    private int umur;

    // Konstruktor
    public Manusia(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    @Override
    public void makan() {
        System.out.println("Manusia makan nasi");
    }

    @Override
    public void berjalan() {
        System.out.println("Manusia berjalan dengan dua kaki");
    }

    @Override
    public void bersuara() {
        System.out.println("Manusia berbicara");
    }

    @Override
    public void tampilkanNama() {
        System.out.println("Nama: " + this.nama);
    }

    @Override
    public void tampilkanUmur() {
        System.out.println("Umur: " + this.umur + " tahun");
    }
}