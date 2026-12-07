import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numberOfCoins = sc.nextInt();
        int[] coins = new int[numberOfCoins];
        int largestCoin = 0;
        int smallestCoin = Integer.MAX_VALUE;

        for (int i = 0; i < numberOfCoins; i++) {
            coins[i] = sc.nextInt();

            largestCoin = Math.max(largestCoin, coins[i]);
            smallestCoin = Math.min(smallestCoin, coins[i]);
        }
        if (smallestCoin == 1) {
            System.out.println("Fake Offer!");
            return;
        }

        boolean[] possibleAmounts = new boolean[largestCoin + smallestCoin + 1];
        possibleAmounts[0] = true;

        for (int amount = 1; amount < possibleAmounts.length; amount++) {
            for (int coin : coins) {
                if (amount >= coin && possibleAmounts[amount - coin]) {
                    possibleAmounts[amount] = true;
                    break;
                }
            }
        }

        for (int amount = largestCoin + 1; amount < possibleAmounts.length; amount++) {
            if (!possibleAmounts[amount]) {
                System.out.println(amount);
                return;
            }
        }
        System.out.println("Fake Offer!");
    }
}
