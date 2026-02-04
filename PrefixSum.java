import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = input.nextInt();
        
        int[] a = new int[n];
        int[] p = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = input.nextInt();
        }

        p[0] = a[0];
        for (int i = 1; i < n; i++) {
            p[i] = p[i - 1] + a[i];
        }

        System.out.print("Original: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }

        System.out.print("\nPrefix Sum: ");
        for (int i = 0; i < n; i++) {
            System.out.print(p[i] + " ");
        }
        
        input.close();
    }
}
