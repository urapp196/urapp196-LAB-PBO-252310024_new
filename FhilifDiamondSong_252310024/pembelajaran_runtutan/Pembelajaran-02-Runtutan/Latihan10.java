import java.util.Scanner;

public class Latihan10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String pinBenar = "12345678"; 
        double saldo = 500000; 
        boolean jalanTerus = true;

        while (true) {
            System.out.print("Masukkan PIN: ");
            String inputPin = input.nextLine();

            if (inputPin.equals(pinBenar)) {
                System.out.println("PIN Valid!\n");
                break;
            } else {
                System.out.println("PIN Salah, silakan coba lagi.\n");
            }
        }

        while (jalanTerus) {
            System.out.println("=== MENU ATM ===");
            System.out.println("1. Lihat Saldo");
            System.out.println("2. Setor Tunai");
            System.out.println("3. Tarik Tunai");
            System.out.println("4. Keluar");
            System.out.print("Masukkan menu (1-4): ");
            int menu = input.nextInt();

            switch (menu) {
                case 1:
                    System.out.println("\n--- LIHAT SALDO ---");
                    System.out.println("Saldo Anda saat ini: Rp " + saldo);
                    break;

                case 2:
                    System.out.println("\n--- SETOR TUNAI ---");
                    System.out.print("Masukkan Nominal Setor Tunai: Rp ");
                    double setor = input.nextDouble();
                    
                    saldo += setor;
                    System.out.println("Setor tunai berhasil.");
                    System.out.println("Saldo Anda saat ini: Rp " + saldo);
                    break;

                case 3:
                    System.out.println("\n--- TARIK TUNAI ---");
                    System.out.print("Masukkan Nominal Tarik Tunai: Rp ");
                    double tarik = input.nextDouble();

                    if (tarik <= saldo) {
                        saldo -= tarik;
                        System.out.println("Penarikan berhasil.");
                        System.out.println("Saldo Anda saat ini: Rp " + saldo);
                    } else {
                        System.out.println("Saldo tidak cukup!");
                    }
                    break;

                case 4:
                    break;

                default:
                    System.out.println("Menu tidak valid.");
                    break;
            }

            System.out.print("\nApakah ingin melakukan transaksi lain? (Y/N): ");
            char konfirmasi = input.next().toUpperCase().charAt(0);

            if (konfirmasi == 'Y') {
                jalanTerus = true;
                System.out.println();
            } else {
                jalanTerus = false;
                System.out.println("Terima kasih telah menggunakan ATM.");
            }
        }

        input.close();
    }
}
