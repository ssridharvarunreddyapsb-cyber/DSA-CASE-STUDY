// FinPulse – CO6: Greedy Algorithms & Dynamic Programming
// Activity Selection, Fractional Knapsack, 0/1 Knapsack, Edit Distance, LCS
// Student: YARRAMSETTY RATNA PRIYA | Roll: 2520030156 | Branch: CSE

import java.util.Arrays;

public class GreedyDP {

    // ─────────────────────────────────────────────────────────────────────
    // 1. ACTIVITY SELECTION (Greedy)
    //    Schedule max non-overlapping financial audit operations
    // ─────────────────────────────────────────────────────────────────────
    static void activitySelection(int[] start, int[] end, String[] names) {
        int n = end.length;

        // Sort activities by end time (already sorted here)
        System.out.println("  Audits sorted by end time:");
        for (int i = 0; i < n; i++)
            System.out.printf("  %s: [%d-%d]%n", names[i], start[i], end[i]);

        System.out.println("\n  Greedy selection (earliest finish first):");
        int count     = 1;
        int lastEnd   = end[0];
        System.out.println("  Selected: " + names[0] + " (ends@" + end[0] + ")");

        for (int i = 1; i < n; i++) {
            if (start[i] >= lastEnd) {
                System.out.println("  Selected: " + names[i]
                        + " (starts@" + start[i] + ", ends@" + end[i] + ")");
                lastEnd = end[i];
                count++;
            } else {
                System.out.println("  Skipped:  " + names[i]
                        + " (overlaps with previous end@" + lastEnd + ")");
            }
        }
        System.out.println("\n  Max non-overlapping audits scheduled: " + count);
    }

    // ─────────────────────────────────────────────────────────────────────
    // 2. FRACTIONAL KNAPSACK (Greedy)
    //    Optimal investment allocation — fractions allowed
    // ─────────────────────────────────────────────────────────────────────
    static void fractionalKnapsack(double[] values, double[] weights,
                                   String[] names, double budget) {
        int n = values.length;
        // Compute ratio and sort descending
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> Double.compare(values[b]/weights[b], values[a]/weights[a]));

        double totalValue = 0;
        double remaining  = budget;

        System.out.println("  Budget: Rs." + (int)budget);
        System.out.printf("  %-12s | %-10s | %-10s | %-6s | %s%n",
                "Investment", "Value", "Weight", "Ratio", "Action");
        System.out.println("  " + "-".repeat(60));

        for (int i : idx) {
            double ratio   = values[i] / weights[i];
            if (remaining <= 0) break;
            if (weights[i] <= remaining) {
                totalValue += values[i];
                remaining  -= weights[i];
                System.out.printf("  %-12s | Rs.%-7.0f | Rs.%-7.0f | %-6.1f | Take FULL  [+Rs.%.0f]%n",
                        names[i], values[i], weights[i], ratio, values[i]);
            } else {
                double frac = remaining / weights[i];
                totalValue += frac * values[i];
                System.out.printf("  %-12s | Rs.%-7.0f | Rs.%-7.0f | %-6.1f | Take %.0f%%  [+Rs.%.0f]%n",
                        names[i], values[i], weights[i], ratio,
                        frac * 100, frac * values[i]);
                remaining = 0;
            }
        }
        System.out.printf("%n  Max Return on Rs.%.0f budget: Rs.%.0f%n", budget, totalValue);
    }

    // ─────────────────────────────────────────────────────────────────────
    // 3. 0/1 KNAPSACK (Dynamic Programming)
    //    Portfolio optimization — items cannot be split
    // ─────────────────────────────────────────────────────────────────────
    static void knapsack01(int[] values, int[] weights, String[] names, int budget) {
        int n = values.length;
        int W = budget / 1000;          // scale down to keep table small
        int[][] dp = new int[n + 1][W + 1];

        // Fill DP table
        for (int i = 1; i <= n; i++) {
            int wi = weights[i-1] / 1000;
            for (int w = 0; w <= W; w++) {
                dp[i][w] = dp[i-1][w];
                if (wi <= w)
                    dp[i][w] = Math.max(dp[i][w], dp[i-1][w-wi] + values[i-1]);
            }
        }

        System.out.println("  Budget: Rs." + budget + " | " + n + " investment options");
        System.out.println("  DP Table built (" + (n+1) + " x " + (W+1) + " cells)...");
        System.out.println("  dp[" + n + "][" + W + "] = " + dp[n][W]
                + "  <- Max portfolio value");

        // Backtrack to find selected items
        System.out.print("  Selected: ");
        int w = W;
        StringBuilder sel = new StringBuilder();
        int totalCost = 0;
        for (int i = n; i > 0; i--) {
            if (dp[i][w] != dp[i-1][w]) {
                if (sel.length() > 0) sel.append(" + ");
                sel.append(names[i-1]).append("(").append(weights[i-1]/1000).append("k)");
                totalCost += weights[i-1];
                w -= weights[i-1] / 1000;
            }
        }
        System.out.println(sel);
        System.out.printf("  Total cost: Rs.%d | Total return: Rs.%d%n",
                totalCost, dp[n][W]);
    }

    // ─────────────────────────────────────────────────────────────────────
    // 4a. EDIT DISTANCE (DP)
    //     Minimum edits to transform Doc1 into Doc2
    // ─────────────────────────────────────────────────────────────────────
    static int editDistance(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) dp[i][0] = i;
        for (int j = 0; j <= n; j++) dp[0][j] = j;

        for (int i = 1; i <= m; i++)
            for (int j = 1; j <= n; j++)
                dp[i][j] = (s1.charAt(i-1) == s2.charAt(j-1))
                        ? dp[i-1][j-1]
                        : 1 + Math.min(dp[i-1][j-1],
                                Math.min(dp[i-1][j], dp[i][j-1]));
        return dp[m][n];
    }

    // ─────────────────────────────────────────────────────────────────────
    // 4b. LCS — Longest Common Subsequence (DP)
    // ─────────────────────────────────────────────────────────────────────
    static String lcs(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++)
            for (int j = 1; j <= n; j++)
                dp[i][j] = (s1.charAt(i-1) == s2.charAt(j-1))
                        ? dp[i-1][j-1] + 1
                        : Math.max(dp[i-1][j], dp[i][j-1]);

        // Backtrack to build LCS string
        StringBuilder sb = new StringBuilder();
        int i = m, j = n;
        while (i > 0 && j > 0) {
            if (s1.charAt(i-1) == s2.charAt(j-1)) {
                sb.append(s1.charAt(i-1)); i--; j--;
            } else if (dp[i-1][j] > dp[i][j-1]) i--;
            else j--;
        }
        return sb.reverse().toString();
    }

    // ─────────────────────────────────────────────────────────────────────
    // MAIN
    // ─────────────────────────────────────────────────────────────────────
    public static void main(String[] args) {

        System.out.println("=== FinPulse – Greedy Algorithms & Dynamic Programming ===\n");

        // ── 1. Activity Selection ─────────────────────────────────────────
        System.out.println("━".repeat(65));
        System.out.println(" 1. ACTIVITY SELECTION  (Schedule Financial Audit Operations)");
        System.out.println("━".repeat(65));
        int[]    start  = {1, 2, 4, 6, 5, 8};
        int[]    end    = {3, 5, 6, 8, 9, 10};
        String[] audits = {"A1","A2","A3","A4","A5","A6"};
        activitySelection(start, end, audits);
        System.out.println("  [INFO] Greedy: always pick earliest finishing audit.");
        System.out.println("  Time: O(n log n) | Space: O(1)");

        // ── 2. Fractional Knapsack ────────────────────────────────────────
        System.out.println("\n" + "━".repeat(65));
        System.out.println(" 2. FRACTIONAL KNAPSACK  (Optimal Investment Allocation)");
        System.out.println("━".repeat(65));
        double[] fValues  = {60000, 100000, 120000};
        double[] fWeights = {10000,  20000,  30000};
        String[] fNames   = {"Stock-A", "MutualF", "Bonds"};
        fractionalKnapsack(fValues, fWeights, fNames, 50000);
        System.out.println("  [INFO] Fractional allowed – greedy ratio approach.");
        System.out.println("  Time: O(n log n) | Space: O(1)");

        // ── 3. 0/1 Knapsack ───────────────────────────────────────────────
        System.out.println("\n" + "━".repeat(65));
        System.out.println(" 3. 0/1 KNAPSACK  (Portfolio Optimization under Budget Limit)");
        System.out.println("━".repeat(65));
        int[] kValues  = {60000, 100000, 50000, 30000, 40000};
        int[] kWeights = {10000,  20000, 15000,  5000, 25000};
        String[] kNames= {"Stock-A","MutualF","ETF","Gold","RealEstate"};
        knapsack01(kValues, kWeights, kNames, 50000);
        System.out.println("  [INFO] Cannot take fractions – 0/1 DP required.");
        System.out.println("  Time: O(n * W) | Space: O(n * W)");

        // ── 4. Edit Distance & LCS ────────────────────────────────────────
        System.out.println("\n" + "━".repeat(65));
        System.out.println(" 4. EDIT DISTANCE / LCS  (Financial Document Matching)");
        System.out.println("━".repeat(65));
        String doc1 = "INVOICE2024";
        String doc2 = "INVOICE2025";
        System.out.println("  Doc1: '" + doc1 + "'   Doc2: '" + doc2 + "'");

        int ed = editDistance(doc1, doc2);
        System.out.println("  Edit Distance (min edits to transform Doc1->Doc2): " + ed);

        String lcsStr = lcs(doc1, doc2);
        System.out.println("  LCS (Longest Common Subsequence): '" + lcsStr
                + "'  length=" + lcsStr.length());

        double similarity = (2.0 * lcsStr.length()) / (doc1.length() + doc2.length()) * 100;
        System.out.printf("  Similarity score: %.2f%%  -> Documents %s%n",
                similarity, similarity > 80 ? "MATCH (near-duplicate)" : "DIFFERENT");

        System.out.println("  [INFO] DP table (m+1)x(n+1) computed bottom-up.");
        System.out.println("  Time: O(m*n) | Space: O(m*n)");

        // ── Comparison Summary ────────────────────────────────────────────
        System.out.println("\n" + "━".repeat(65));
        System.out.println(" ALGORITHM COMPARISON SUMMARY");
        System.out.println("━".repeat(65));
        System.out.printf("  %-20s | %-9s | %-14s | %-10s | %s%n",
                "Algorithm", "Approach", "Time", "Space", "FinPulse Use");
        System.out.println("  " + "-".repeat(78));
        System.out.printf("  %-20s | %-9s | %-14s | %-10s | %s%n",
                "Activity Selection","Greedy","O(n log n)","O(1)",    "Max audit scheduling");
        System.out.printf("  %-20s | %-9s | %-14s | %-10s | %s%n",
                "Fractional Knapsack","Greedy","O(n log n)","O(1)",   "Investment allocation");
        System.out.printf("  %-20s | %-9s | %-14s | %-10s | %s%n",
                "0/1 Knapsack",      "DP",    "O(n * W)", "O(n * W)","Portfolio optimization");
        System.out.printf("  %-20s | %-9s | %-14s | %-10s | %s%n",
                "Edit Distance",     "DP",    "O(m * n)", "O(m * n)","Invoice doc matching");
        System.out.printf("  %-20s | %-9s | %-14s | %-10s | %s%n",
                "LCS",               "DP",    "O(m * n)", "O(m * n)","Document similarity");

        System.out.println("\nBUILD SUCCESSFUL");
    }
}
