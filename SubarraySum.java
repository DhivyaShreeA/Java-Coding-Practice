
import java.util.*;

public class SubarraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();
        int sum = 0;
        int start = 0;
        boolean found = false;

        for (int end = 0; end < n; end++) {
            sum += arr[end];

            while (sum > target && start <= end) {
                sum -= arr[start];
                start++;
            }

            if (sum == target) {
                System.out.println("Subarray found from index "
                        + start + " to " + end);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No subarray found");
        }
    }
}
