// Problem-3.java
import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        int count = (a % 2 == 0) ? a - 1 : a;

        for (int i = 1; i <= count * 2 - 1; i += 2) {
            System.out.print(i);
            if (i < count * 2 - 1) System.out.print(", ");
        }
    }
}
