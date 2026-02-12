import java.util.Scanner;
public class selection {

    public static void main(String[] args){
        Scanner sc =  new Scanner(System.in);

        int  uas, uts, kuis, tugas;
        double nilai_akhir;
        

        System.out.println("Program Menghitung Nilai Akhir");
        System.out.println("------------------------------");
        System.out.print("Masukan nilai tugas = ");
        tugas = sc.nextInt();
        System.out.print("Masukan nilai kuis = ");
        kuis = sc.nextInt();
        System.out.print("Masukan nilai uts = ");
        uts = sc.nextInt();
        System.out.print("Masukan nilai uas = ");
        uas = sc.nextInt();

        String status_nilai = null, nilai_huruf = null;

        nilai_akhir = (tugas * 0.2) + (kuis * 0.2) + (uts * 0.3) + (uas * 0.3);
        if (nilai_akhir >= 80 && nilai_akhir <=100){
            nilai_huruf = "A";
            status_nilai = "Sangat baik";
         } else if (nilai_akhir >= 73 && nilai_akhir <= 80){
            nilai_huruf = "B+";
            status_nilai = "Lebih dari baik" ;
         } else if (nilai_akhir >= 65 && nilai_akhir <= 73){
            nilai_huruf = "B";
            status_nilai = "Baik";
         } else if (nilai_akhir >= 60 && nilai_akhir <= 65){
            nilai_huruf = "C+";
            status_nilai = "Lebih dari cukup";
         } else if (nilai_akhir >= 50 && nilai_akhir <= 60){
            nilai_huruf = "C";
            status_nilai = "Cukup";
         } else if (nilai_akhir >= 39 && nilai_akhir <= 50){
            nilai_huruf = "D";
            status_nilai = "Kurang";
         } else if (nilai_akhir <= 39){
            nilai_huruf = "D";
            status_nilai = "Buruk";
         } 
            

            System.out.println("----------------------");
            System.out.println("----------------------");
            System.out.println("Nilai akhir = " + nilai_akhir);
            System.out.println("Nilai huruf = " + nilai_huruf);
            System.out.println("----------------------");
            System.out.println("Status = " + status_nilai);


    }  
}