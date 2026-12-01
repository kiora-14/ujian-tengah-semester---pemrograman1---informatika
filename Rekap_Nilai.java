import java.util.Scanner;


public class Rekap_Nilai {
    public static void main(String[]args) {
        Scanner in = new Scanner(System.in);

        int jumlah = 0;
        int lulus = 0;
        double total = 0;
        double tertinggi = 0;
        String namaTertinggi="";
        String lagi = "y";

        System.out.println("===================================");
        System.out.println("        Rekap Nilai Praktikum");
        System.out.println("===================================");
    
        while (lagi.equals("y")){
            jumlah++;

            System.out.print("Nama mahasiswa ke-" + jumlah + ":");
            String nama = in.next();

            System.out.print("Nilai tugas:");
            int tugas = in.nextInt();
             while (tugas < 0 || tugas > 100) {
                System.out.println("Nilai harus 0 sampai 100.");
                System.out.print("Nilai tugas : ");
                tugas = in.nextInt();
            }

            System.out.print("Nilai kuis:");
            int kuis = in.nextInt();
            while (kuis < 0 || kuis > 100) {
                System.out.println("Nilai harus 0 sampai 100.");
                System.out.print("Nilai kuis  : ");
                kuis = in.nextInt();
            }
            System.out.print("Nilai UTS:");
            int uts = in.nextInt();
            while (uts < 0 || uts > 100) {
                System.out.println("Nilai harus 0 sampai 100.");
                System.out.print("Nilai UTS   : ");
                uts = in.nextInt();
            }
            System.out.print("Bonus asistensi dicentang (true/false) :");
            boolean bonus = in.nextBoolean();

           double akhir = tugas * 0.2 + kuis * 0.3 + uts * 0.5;
            if (bonus) {
                akhir = akhir + 5;
            }

            String grade = "D";
            if (akhir >= 80) {
                grade = "A";
            } else if (akhir >= 70) {
                grade = "B";
            } else if (akhir >= 60) {
                grade = "C";
            }

            String status = "Tidak lulus";
            if (akhir >= 60) {
                status = "Lulus";
                lulus++;
            }

            System.out.println("Nilai akhir" + akhir + " Grade " + grade + " " + status);
            total = total + akhir;
            if (akhir > tertinggi) {
                tertinggi = akhir;
                namaTertinggi = nama;
            }

            System.out.print("Input mahasiswa lagi?  (y/n):");
            lagi =in.next();
            
        }

        System.out.println("=============================");
        System.out.println("        REKAP KELAS");
        System.out.println("=============================");
        System.out.println("Jumlah mahasiswa:" + jumlah);
        System.out.printf("Rata-rata kelas : %.1f%n" , total / jumlah);
        System.out.println("Nilai tertinggi :" + namaTertinggi);
        System.out.println("Jumlah lulus :" +lulus +"dari" + jumlah);





    }
}
   
    
