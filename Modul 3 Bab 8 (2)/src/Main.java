
public class Main {
    public static void main(String[] args) {
        // Menginstansiasi objek baru dari class Alien
        Alien xeno = new Alien("Xeno-77", 500);

        System.out.println("=== Profil Objek Alien ===");
        xeno.tampilkanNama();
        xeno.tampilkanUmur();

        System.out.println("\n=== Aktivitas Umum ===");
        xeno.makan();
        xeno.berjalan();
        xeno.bersuara();

        System.out.println("\n=== Aktivitas Khusus (Method Berbeda) ===");
        // Memanggil method khusus yang hanya dimiliki class Alien
        xeno.teleportasi();
    }
}