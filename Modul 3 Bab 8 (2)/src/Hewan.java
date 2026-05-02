
// Hanya mengimplementasikan satu interface
public class Hewan implements MakhlukHidup {

    @Override
    public void makan() {
        System.out.println("Makan pakai tangan dan mulut");
    }

    @Override
    public void berjalan() {
        System.out.println("Jalan pakai 4 kaki");
    }

    @Override
    public void bersuara() {
        System.out.println("Suaranya nggak jelas");
    }

    // Method di bawah ini sekarang HANYA method biasa milik class Hewan.
    // Jika ditambahkan anotasi @Override di atasnya, maka akan terjadi error.
    public void tampilkanNama() {
        System.out.println("Nama hewan tidak spesifik");
    }

    public void tampilkanUmur() {
        System.out.println("Umur hewan tidak spesifik");
    }
}