
import java.util.Scanner;

public class Time {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter seconds: ");
        int sec = sc.nextInt();
        int hours = (int)sec/3600;
        int minutes = (int) sec % 3600 / 60;
        int second = (int) sec- hours*3600-minutes*60;
        System.out.println(hours+" hours "+minutes+" minutes "+second+" seconds."); 


        sc.close();
    }
}
