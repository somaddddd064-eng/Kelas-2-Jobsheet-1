import java.util.Scanner;

public class arrayyy {

    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);

        String[] mk = {
            "Pancasila",
            "Konsep Teknologi Informasi",
            "Critical Thinking dan Problem Sloving",
            "Matematika Dasar",
            "Bahasa Inggris",
            "Dasar Pemrograman",
            "Praktek Dasar Pemrograman",
            "Keselamatan dan Kesehatan Kerja"
        };

        int jumlahMK = mk.length;

        double[] nilaiAngka = new double[jumlahMK];
        String[] nilaiHuruf = new String[jumlahMK];
        double[] bobotNilai = new double[jumlahMK];
        
        for (int i = 0; i < jumlahMK; i++){
            System.out.print("Masukan nilai angka untuk MK " + mk[i]+ " = ");
            nilaiAngka [i] = sc.nextDouble();
        }

        for ( int i = 0; i < jumlahMK; i++){

            if (nilaiAngka[i] >= 80 && nilaiAngka[i] <= 100){
                nilaiHuruf[i] = "A";
                bobotNilai[i] = 4.00; 
            } else if (nilaiAngka[i] >= 73 && nilaiAngka[i] <= 80){
                nilaiHuruf[i] = "B+";
                bobotNilai[i] = 3.50;
            } else if (nilaiAngka[i] >= 65 && nilaiAngka[i] <= 73){
                nilaiHuruf[i] = "B";
                bobotNilai[i] = 3.00;
            } else if (nilaiAngka[i] >= 60 && nilaiAngka[i] <= 65){
                nilaiHuruf[i] = "C+";
                bobotNilai[i] = 2.50;
            } else if (nilaiAngka[i] >= 50 && nilaiAngka[i] <= 60){
                nilaiHuruf[i] = "C";
                bobotNilai[i] = 2.00;
            } else if (nilaiAngka[i] >= 39 && nilaiAngka[i] <= 50){
                nilaiHuruf[i] ="D";
                bobotNilai[i] = 1.50;
            } else{
                nilaiHuruf[i] = "E";
                bobotNilai[i] = 1.00;       
            }
        } 

        System.out.println("========================");
        System.out.println("Hasil konverensi nilai");
        System.out.println("========================");
        System.out.printf("%-40s %-15s %-15s %-15s\n",
            mk, nilaiAngka, nilaiHuruf, bobotNilai);

            double totalBobot = 0;

            for (int i = 0; i < jumlahMK; i++){
                System.out.printf("%-40s %-15.2f %-15s %-15.2f\n",
        mk[i],
        nilaiAngka[i],
        nilaiHuruf[i],
        bobotNilai[i]);

                totalBobot += bobotNilai[i]; 
            }
            double ip = totalBobot / jumlahMK;

            System.out.println("IP =" +ip);

       
        
        
    }
    
}
