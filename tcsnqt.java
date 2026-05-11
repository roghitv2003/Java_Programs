import java.util.*;

class MinSwapsGreedy {

    public static int minSwaps(int[] arr, int[] target) {
        int n = arr.length;

        // Map value -> current index in arr
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < n; i++) {
            pos.put(arr[i], i);
        }

        int swaps = 0;

        for (int i = 0; i < n; i++) {

            // If already correct, skip
            if (arr[i] == target[i]) continue;

            // Element that should be here
            int correctValue = target[i];

            // Index where correct value currently is
            int correctIndex = pos.get(correctValue);

            // Swap arr[i] and arr[correctIndex]
            int temp = arr[i];
            arr[i] = arr[correctIndex];
            arr[correctIndex] = temp;

            // Update map after swap
            pos.put(temp, correctIndex);
            pos.put(correctValue, i);

            swaps++;
        }

        return swaps;
    }
}

public class tcsnqt {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);

        // // Input
        // int amount = sc.nextInt();

        // double discount = 0.0;

        // // Apply discount rules
        // if (amount <= 1000) {
        //     discount = 0.05; // 5%
        // } else if (amount < 5000) {
        //     discount = 0.10; // 10%
        // } else {
        //     discount = 0.15; // 15%
        // }

        // // Calculate final amount
        // double finalAmount = amount - (amount * discount);

        // // Output (rounded to 2 decimal places)
        // System.out.printf("%.2f", finalAmount);

        // sc.close();




        // Scanner sc = new Scanner(System.in);

        // String[] input = sc.nextLine().trim().split(" ");

        // int N = Integer.parseInt(input[0]);
        // int R = Integer.parseInt(input[1]);
        // int end = Integer.parseInt(input[2]);

        // long[][] dp = new long[N + 1][R + 1];

        // dp[1][1] = 1;

        // for (int i = 2; i <= N; i++) {
        //     long total = 0;

        //     for (int j = 1; j <= R; j++) {
        //         total += dp[i - 1][j];
        //     }

        //     for (int j = 1; j <= R; j++) {
        //         dp[i][j] = total - dp[i - 1][j];
        //     }
        // }

        // System.out.println(dp[N][end]);

        // sc.close();

        //input
        // 4 3 2
        //output
        // 3



        

    
        int[] arr = {10, 20, 50, 40};
        int[] target = {50, 20, 40, 10};

        System.out.println(MinSwapsGreedy.minSwaps(arr, target)); // Output: 2
    }
}
