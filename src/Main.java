import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        for (int i = 0; i < t; i++) {
            int n = scanner.nextInt();
            int[] arr = new int[n];

            for (int j = 0; j < n; j++) {
                arr[j] = scanner.nextInt();
            }

            if (n == 1) {
                System.out.println("YES");
                continue;
            }

            Arrays.sort(arr);

            boolean possible = true;
            for (int j = 1; j < n; j++) {
                if (arr[j] - arr[j - 1] > 1) {
                    possible = false;
                    break;
                }
            }

            System.out.println(possible ? "YES" : "NO");
        }

        scanner.close();
    }
}