public class App {
    public static void main(String[] args) {
        // Membuat invoice untuk employee 1
        Invoice[] invoices1 = {
                new Invoice("Beras", 2, 50000),
                new Invoice("Minyak Goreng", 1, 30000),
                new Invoice("Gula", 3, 15000)
        };

        // Membuat invoice untuk employee 2
        Invoice[] invoices2 = {
                new Invoice("Telur", 2, 25000),
                new Invoice("Tepung", 1, 12000)
        };

        // Membuat employee
        Employee emp1 = new Employee(101, "Ahmad Riyanto", 3000000, invoices1);
        Employee emp2 = new Employee(102, "Siti Nurhaliza", 2500000, invoices2);

        // Array Payable untuk menunjukkan polimorfisme
        Payable[] payables = { emp1, emp2 };

        System.out.println("========== SISTEM PENGGAJIAN KOPERASI ==========\n");

        // Menampilkan informasi karyawan secara polimorfis
        for (Payable payable : payables) {
            if (payable instanceof Employee) {
                Employee emp = (Employee) payable;

                System.out.println("Data Karyawan:");
                System.out.println("  Nomor Registrasi: " + emp.getRegistrationNumber());
                System.out.println("  Nama            : " + emp.getName());
                System.out.println("  Gaji Per Bulan  : Rp" + emp.getSalaryPerMonth());
                System.out.println();

                System.out.println("Detail Belanjaan di Koperasi:");
                for (Invoice invoice : emp.getInvoices()) {
                    System.out.println("  - " + invoice.toString());
                }
                System.out.println("  Total Belanjaan : Rp" + emp.getTotalInvoiceAmount());
                System.out.println();

                // Menampilkan gaji bersih menggunakan polimorfisme
                double netSalary = emp.getPayableAmount();
                System.out.println("Gaji Bersih (Gaji - Hutang Belanjaan): Rp" + netSalary);
                System.out.println("--------------------------------------------\n");
            }
        }

        // Summary
        System.out.println("RINGKASAN TOTAL PEMBAYARAN GAJI BERSIH:");
        double totalPayment = 0;
        for (Payable payable : payables) {
            totalPayment += payable.getPayableAmount();
        }
        System.out.println("Total: Rp" + totalPayment);
    }
}
