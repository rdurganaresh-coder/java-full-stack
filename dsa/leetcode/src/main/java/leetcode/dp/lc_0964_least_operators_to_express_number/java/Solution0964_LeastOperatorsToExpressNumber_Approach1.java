package leetcode.dp.lc_0964_least_operators_to_express_number.java;

// Problem: Least Operators to Express Number
// Approach 1/2: Java Solution
// Source: https://leetcode.com/problems/least-operators-to-express-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #964 - Least Operators to Express Number (Hard)
 *
 * Given a single positive integer x, we will write an expression of the form x (op1) x (op2) x (op3) x ...
 * where each operator op1, op2, etc. is either addition, subtraction, multiplication, or division (+, -, *,
 * or /). For example, with x = 3, we might write 3 * 3 / 3 + 3 - 3 which is a value of 3.
 *
 * When writing such an expression, we adhere to the following conventions:
 *
 * - The division operator (/) returns rational numbers.
 *
 * - There are no parentheses placed anywhere.
 *
 * - We use the usual order of operations: multiplication and division happen before addition and subtraction.
 *
 * - It is not allowed to use the unary negation operator (-). For example, "x - x" is a valid expression as
 * it only uses subtraction, but "-x + x" is not because it uses negation.
 *
 * We would like to write an expression with the least number of operators such that the expression equals
 * the given target. Return the least number of operators used.
 *
 * Example 1:
 *
 * Input: x = 3, target = 19
 * Output: 5
 * Explanation: 3 * 3 + 3 * 3 + 3 / 3.
 * The expression contains 5 operations.
 *
 * Example 2:
 *
 * Input: x = 5, target = 501
 * Output: 8
 * Explanation: 5 * 5 * 5 * 5 - 5 * 5 * 5 + 5 / 5.
 * The expression contains 8 operations.
 *
 * Example 3:
 *
 * Input: x = 100, target = 100000000
 * Output: 3
 * Explanation: 100 * 100 * 100 * 100.
 * The expression contains 3 operations.
 *
 * Constraints:
 *
 * - 2 <= x <= 100
 *
 * - 1 <= target <= 2 * 10^8
 */
public class Solution0964_LeastOperatorsToExpressNumber_Approach1 {
    public int leastOpsExpressTarget(int x, int target) {
        PriorityQueue<long[]> minHeap = new PriorityQueue<>(new Comparator<long[]>(){
            public int compare(long[] a, long[] b){
                if(a[0] != b[0]){
                    return Long.compare(a[0], b[0]);
                }
                return a[0] < b[0] ? -1 : 1;
            }
        });
        Set<Long> set = new HashSet<>();
        minHeap.offer(new long[]{0, target});
        while(!minHeap.isEmpty()){
            long[] current = minHeap.poll();
            long c = current[0];
            long t = current[1];
            if(t == 0){
                return (int)(c - 1);
            }
            if(set.contains(t)){
                continue;
            }
            set.add(t);
            int n = (int)(Math.log(t) / Math.log(x));
            long l = t - (long)(Math.pow(x, n));
            if(!set.contains(l)){
                minHeap.offer(new long[]{c + (n == 0 ? 2 : n), l});
            }
            long r = (long)(Math.pow(x, n + 1) - t);
            if(!set.contains(r)){
                minHeap.offer(new long[]{c + n + 1, r});
            }
        }
        return -1;
    }
}
