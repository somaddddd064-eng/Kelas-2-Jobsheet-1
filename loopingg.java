import java.util.Scanner;

public class loopingg {

    public static void main (String[] args){

        Scanner sc = new Scanner(System.in);

        String nim;
        int n;

        System.out.print("Masukan nim = ");
        nim = sc.nextLine();

        System.out.print("Masukan 2 nomor terakhir dari nim = ");
        n = sc.nextInt();

        if (n <= 10){
            n += 10;
        }

        for (int i = 1; i <= n; i++ ){
            if (i == 10 || i == 15){
                continue;
            } else if (i % 3 == 0){
                System.out.print("#");
            } else if (i % 2 == 0){
                System.out.print(i);
            }else {
                System.out.print("*");
            }

        }

    }
}