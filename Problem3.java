import java.util.Scanner;

public class Problem3 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number:");
        int a = sc.nextInt();
        int limit;
        if (a % 2 == 0) {
            limit = a - 1;
        } else {
            limit = a * 2 - 1;
        }
        for (int i = 1; i <= limit; i = i + 2) {
            System.out.println(i);
        }
    }

}
