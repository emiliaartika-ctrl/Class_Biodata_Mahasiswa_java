import java.util.Scanner;

public class Biodata {
        public static void main(String[] args) {
            Scanner s = new Scanner(System.in);

            System.out.print("Masukkan Nama : ");
            String nama = s.nextLine();

            System.out.print("Masukkan Umur : ");
            int umur = s.nextInt();
            s.nextLine();

            System.out.print("Masukkan Prodi : ");
            String prodi = s.nextLine();

            System.out.print("Masukkan Angkatan : ");       
            int angkatan = s.nextInt();     
            
            System.out.println("\n== BIODATA ==");
            System.out.println("Nama            : " + nama );
            System.out.println("Umur            : " + umur );
            System.out.println("Prodi           : " + prodi );
            System.out.println("Angkatan        : " + angkatan );

            if (umur > 18) {
                System.out.println("Kategori Umur   : Dewasa ");   
            } else {
                System.out.println("Kategori Umur   : Muda ");  
            }

            if (umur > 22 && angkatan > 2025) {
                System.out.println("Status          : Mahasiswa in Danger"); 
            }
            else if (umur <= 22 && angkatan <= 2025) {
                System.out.println("Status          : Mahasiswa Aman ");
            }
            else {
                System.out.println("Status          : Belum Terkonfirmasi");
            }

            s.close();
        }
    
}
