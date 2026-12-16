package leetcode.graphs.lc_3377_digit_operations_to_make_two_integers_equal.java;

// Problem: Digit Operations to Make Two Integers Equal
// Approach 2/3: Graph BFS/Dijkstra with Digit Operations
// Source: https://leetcode.com/problems/digit-operations-to-make-two-integers-equal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3377 - Digit Operations to Make Two Integers Equal (Medium)
 *
 * You are given two integers n and m that consist of the same number of digits.
 *
 * You can perform the following operations any number of times:
 *
 * - Choose any digit from n that is not 9 and increase it by 1.
 *
 * - Choose any digit from n that is not 0 and decrease it by 1.
 *
 * The integer n must not be a prime number at any point, including its original value and after each operation.
 *
 * The cost of a transformation is the sum of all values that n takes throughout the operations performed.
 *
 * Return the minimum cost to transform n into m. If it is impossible, return -1.
 *
 * Example 1:
 *
 * Input: n = 10, m = 12
 *
 * Output: 85
 *
 * Explanation:
 *
 * We perform the following operations:
 *
 * - Increase the first digit, now n = 20.
 *
 * - Increase the second digit, now n = 21.
 *
 * - Increase the second digit, now n = 22.
 *
 * - Decrease the first digit, now n = 12.
 *
 * Example 2:
 *
 * Input: n = 4, m = 8
 *
 * Output: -1
 *
 * Explanation:
 *
 * It is impossible to make n equal to m.
 *
 * Example 3:
 *
 * Input: n = 6, m = 2
 *
 * Output: -1
 *
 * Explanation:
 *
 * Since 2 is already a prime, we can't make n equal to m.
 *
 * Constraints:
 *
 * - 1 <= n, m < 10^4
 *
 * - n and m consist of the same number of digits.
 */
public class Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2 {
    public int minOperations(int n, int m) {
        // Precompute primes using Sieve of Eratosthenes
        boolean[] isPrime = sieve();
        
        // Dijkstra's: dist[i] = min total cost to reach i
        int[] dist = new int[10001];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[n] = n;  // Starting cost is n itself
        
        // Min-heap: [current_number, current_total_cost]
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.add(new int[]{n, n});
        
        HashSet<Integer> visited = new HashSet<>();
        
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int num = cur[0];
            int cost = cur[1];
            
            // Skip if already visited with lower cost or if it's prime
            if (visited.contains(num) || isPrime[num]) continue;
            
            // Found target m
            if (num == m) return cost;
            
            visited.add(num);
            
            // Generate neighbors by changing each digit ±1
            StringBuilder sb = new StringBuilder(Integer.toString(num));
            for (int i = 0; i < sb.length(); i++) {
                char c = sb.charAt(i);
                
                // Increase digit if not '9'
                if (c != '9') {
                    sb.setCharAt(i, (char)(c + 1));
                    int nextNum = Integer.parseInt(sb.toString());
                    int newCost = cost + nextNum;
                    if (!isPrime[nextNum] && dist[nextNum] > newCost) {
                        dist[nextNum] = newCost;
                        pq.add(new int[]{nextNum, newCost});
                    }
                    sb.setCharAt(i, c);
                }
                
                // Decrease digit if not '0'
                if (c != '0') {
                    sb.setCharAt(i, (char)(c - 1));
                    int nextNum = Integer.parseInt(sb.toString());
                    int newCost = cost + nextNum;
                    if (!isPrime[nextNum] && dist[nextNum] > newCost) {
                        dist[nextNum] = newCost;
                        pq.add(new int[]{nextNum, newCost});
                    }
                    sb.setCharAt(i, c);
                }
            }
        }
        
        return -1;  // No path found
    }
    
    // Sieve of Eratosthenes up to 10000 (safe limit for 4-digit numbers)
    private boolean[] sieve() {
        int MAX = 10001;
        boolean[] isPrime = new boolean[MAX];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        for (int i = 2; i < MAX; i++) {
            if (isPrime[i]) {
                for (int j = i + i; j < MAX; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        return isPrime;
    }
}
