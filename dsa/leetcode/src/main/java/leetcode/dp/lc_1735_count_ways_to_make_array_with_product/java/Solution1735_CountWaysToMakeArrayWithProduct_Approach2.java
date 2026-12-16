package leetcode.dp.lc_1735_count_ways_to_make_array_with_product.java;

// Problem: Count Ways to Make Array With Product
// Approach 2/2: using coin and beggar method -> (primes distributed among n elements)
// Source: https://leetcode.com/problems/count-ways-to-make-array-with-product/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1735 - Count Ways to Make Array With Product (Hard)
 *
 * You are given a 2D integer array, queries. For each queries[i], where queries[i] = [n_i, k_i], find the
 * number of different ways you can place positive integers into an array of size n_i such that the product
 * of the integers is k_i. As the number of ways may be too large, the answer to the i^th query is the
 * number of ways modulo 10^9 + 7.
 *
 * Return an integer array answer where answer.length == queries.length, and answer[i] is the answer to the
 * i^th query.
 *
 * Example 1:
 *
 * Input: queries = [[2,6],[5,1],[73,660]]
 * Output: [4,1,50734910]
 * Explanation: Each query is independent.
 * [2,6]: There are 4 ways to fill an array of size 2 that multiply to 6: [1,6], [2,3], [3,2], [6,1].
 * [5,1]: There is 1 way to fill an array of size 5 that multiply to 1: [1,1,1,1,1].
 * [73,660]: There are 1050734917 ways to fill an array of size 73 that multiply to 660. 1050734917 modulo
 * 10^9 + 7 = 50734910.
 *
 * Example 2:
 *
 * Input: queries = [[1,1],[2,2],[3,3],[4,4],[5,5]]
 * Output: [1,2,3,10,5]
 *
 * Constraints:
 *
 * - 1 <= queries.length <= 10^4
 *
 * - 1 <= n_i, k_i <= 10^4
 */
public class Solution1735_CountWaysToMakeArrayWithProduct_Approach2 {
    static int MAX_K;
    static int MAX_N;
    static long MOD = (long) (1e9) + 7;
    static int FACTARR_SIZE;
    static long[] factArr;

    public void fillArr(HashMap<Integer, Integer>[] arr) {
        boolean[] isComposite = new boolean[MAX_K + 1];
        for (int i = 2; i <= MAX_K; i++) {
            if (isComposite[i])
                continue;
            for (int j = 1; j * i <= MAX_K; j++) {
                int val = j * i;
                HashMap<Integer, Integer> map = arr[val];
                while (val % i == 0) {
                    map.put(i, map.getOrDefault(i, 0) + 1);
                    val = val / i;
                }
                isComposite[i * j] = true;
            }
        }

        // for(int i = 2; i <= MAX_K; i++){
        //     if(!isComposite[i]) arr[i].put(i, 1);
        // }
    }

    public static long powm(long base, long exp) {
        if (exp == 0)
            return 1;
        long p1 = powm(base, exp / 2);
        if (exp % 2 == 0)
            return (p1 * p1) % MOD;
        return (((p1 * p1) % MOD) * base) % MOD;
    }

    public static long findMMI(long x) {
        return powm(x, MOD - 2);
    }

    public long findNCR(int x, int y){
        return (factArr[x] * findMMI((factArr[y] * factArr[x - y]) % MOD)) % MOD;
    }

    public int[] waysToFillArray(int[][] queries) {
        int q = queries.length;
        for (int i = 0; i < q; i++) {
            MAX_K = Math.max(MAX_K, queries[i][1]);
            MAX_N = Math.max(MAX_N, queries[i][0]);
        }
        HashMap<Integer, Integer>[] arr = (HashMap<Integer, Integer>[]) new HashMap[MAX_K + 1];
        for (int i = 0; i <= MAX_K; i++)
            arr[i] = new HashMap<>();
        fillArr(arr);

        for (int i = 0; i <= MAX_K; i++) {
            HashMap<Integer, Integer> map = arr[i];
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                FACTARR_SIZE = Math.max(FACTARR_SIZE, entry.getValue());
            }
        }
        FACTARR_SIZE += MAX_N;
        factArr = new long[FACTARR_SIZE + 1];
        factArr[0] = 1;
        for (int i = 1; i <= FACTARR_SIZE; i++)
            factArr[i] = (factArr[i - 1] * i) % MOD;
        long[] ansArr = new long[q];
        for(int i = 0; i < q; i++){
            HashMap<Integer, Integer> map = arr[queries[i][1]];

            // if(i == 0) System.out.println("map: " + map);

            long myAns = 1;
            for(Map.Entry<Integer, Integer> entry: map.entrySet()){
                myAns = (myAns * findNCR(entry.getValue() + queries[i][0] - 1, queries[i][0] - 1)) % MOD;
            }

            ansArr[i] = myAns;
        }
        int[] ansArr1 = new int[q];
        for(int i = 0; i < q; i++) ansArr1[i] = (int)(ansArr[i]);
        return ansArr1;
    }
}
