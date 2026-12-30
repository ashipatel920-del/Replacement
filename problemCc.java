import java.util.Scanner;
public class problemCc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] A = new int[n];
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (x > 0) {
                System.out.print("1 ");
            } else if (x < 0) {
                System.out.print("2 ");
            } else {
                System.out.print("0 ");
            }
        }
    }
}
