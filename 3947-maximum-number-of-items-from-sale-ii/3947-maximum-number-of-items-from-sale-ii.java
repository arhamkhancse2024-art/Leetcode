import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int maxFactor = 0;
        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        // Count frequency of each factor
        int[] freq = new int[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        // multCount[f] = total items whose factor is divisible by f
        int[] multCount = new int[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            if (freq[f] == 0) continue;
            for (int m = f; m <= maxFactor; m += f) {
                multCount[f] += freq[m];
            }
        }

        // Sort items by price ascending
        Arrays.sort(items, Comparator.comparingInt(a -> a[1]));

        long remainingBudget = budget;
        long totalItems = 0;

        for (int[] item : items) {
            int factor = item[0];
            long price = item[1];

            // Buying a 2-for-1 item only beats buying two minPrice items if price < 2 * minPrice
            if (price >= 2 * minPrice) {
                break;
            }

            // Number of distinct items j != i where factor divides factor_j
            long gain = multCount[factor] - 1;
            if (gain <= 0) continue;

            long canBuy = Math.min(gain, remainingBudget / price);
            totalItems += canBuy * 2;
            remainingBudget -= canBuy * price;

            if (remainingBudget < price) {
                break;
            }
        }

        // Spend all remaining budget on single copies of the cheapest item
        totalItems += remainingBudget / minPrice;

        return (int) totalItems;
    }
}
