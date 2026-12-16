<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1735 — Count Ways to Make Array With Product

### *Dynamic Programming · Array, Math, Dynamic Programming, Combinatorics, Number Theory, Prime Factorization, Fermat's Little Theorem*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1735** | 🔴 Hard | Array, Math, Dynamic Programming, Combinatorics, Number Theory, Prime Factorization, Fermat's Little Theorem | [`Solution1735_CountWaysToMakeArrayWithProduct_Approach1.java`](./Solution1735_CountWaysToMakeArrayWithProduct_Approach1.java) · [`Solution1735_CountWaysToMakeArrayWithProduct_Approach2.java`](./Solution1735_CountWaysToMakeArrayWithProduct_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-ways-to-make-array-with-product/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array, `queries`. For each `queries[i]`, where `queries[i] = [n_i, k_i]`, find the number of different ways you can place positive integers into an array of size `n_i` such that the product of the integers is `k_i`. As the number of ways may be too large, the answer to the `i^th` query is the number of ways **modulo** `10^9 + 7`.

Return _an integer array_`answer` _where_`answer.length == queries.length` _, and_`answer[i]`_is the answer to the_`i^th` _query._

**Example 1:**
    
    
    **Input:** queries = [[2,6],[5,1],[73,660]]
    **Output:** [4,1,50734910]
    **Explanation:** Each query is independent.
    [2,6]: There are 4 ways to fill an array of size 2 that multiply to 6: [1,6], [2,3], [3,2], [6,1].
    [5,1]: There is 1 way to fill an array of size 5 that multiply to 1: [1,1,1,1,1].
    [73,660]: There are 1050734917 ways to fill an array of size 73 that multiply to 660. 1050734917 modulo 10^9 + 7 = 50734910.
    

**Example 2:**
    
    
    **Input:** queries = [[1,1],[2,2],[3,3],[4,4],[5,5]]
    **Output:** [1,2,3,10,5]
    

**Constraints:**

  * `1 <= queries.length <= 10^4 `
  * `1 <= n_i, k_i <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Combinatorics solution (precomputed factorials and prime factors) — [`Solution1735_CountWaysToMakeArrayWithProduct_Approach1.java`](./Solution1735_CountWaysToMakeArrayWithProduct_Approach1.java)

#### 📝 Explanation

**Intuition**

First understand, that any number $$k$$ can be written as:
$$k = p_1^{e_1}​​⋅p_2^{e_2}​​⋯p_m^{e_m}$$ where $$p_i$$ denotes its prime factor.

Therefore, if we want our array elements product to be equal to $$k$$, we need to distribute these primes to $$n$$ positions. There are $$e_1$$ copies of $$p_1$$, $$e_2$$ copies of $$p_2$$ and so on.

Since, all $$e_i$$ copies are identical, this becomes a stars and bars problem ie number of ways to distribute $$e_i$$ identical primes to $$n$$ slots which is $$^{n+e_i-1}C_{n-1}$$. So the total number of ways to form such an array is simply $$∏^{n+e_i-1}C_{n-1}$$.

For efficient querying, we precompute factorials, inverse factorials and smallest prime factors of all numbers required.

**Complexity**

- Time complexity:
$$O(M log log M + Q log K)$$

- Space complexity:
$$O(M)$$

_Explanation source: [original post](https://leetcode.com/problems/count-ways-to-make-array-with-product/solutions/7636831/)_

```java
import java.util.*;

public class Solution1735_CountWaysToMakeArrayWithProduct_Approach1 {
    private static final int MOD = 1_000_000_007;
    private static final int MAX = 10020;

    private int[] spf;
    private long[] fact;
    private long[] invFact;

    public int[] waysToFillArray(int[][] queries) {
        int q = queries.length;
        int[] answer = new int[q];

        buildSieve();
        buildFactorials();

        for (int i = 0; i < q; i++)
            answer[i] = countWays(queries[i][0], queries[i][1]);

        return answer;
    }

    private int countWays(int n, int x) {
        long ways = 1L;

        while (x > 1) {
            int p = spf[x];
            int e = 0;

            while (x % p == 0) {
                x /= p;
                e++;
            }

            // product of all C(n + e - 1, e)
            ways = (ways) * C(n + e - 1, e) % MOD;
        }

        return (int) ways;
    }

    // precompute smallest prime factor of each number
    private void buildSieve() {
        spf = new int[MAX];

        for (int i = 2; i < MAX; i++)
            spf[i] = i;

        for (int i = 1; i * i < MAX; i++)
            if (spf[i] == i)
                for (int j = i * i; j < MAX; j += i)
                    if (spf[j] == j)
                        spf[j] = i;
    }

    // precompute factorials
    private void buildFactorials() {
        fact = new long[MAX];
        fact[0] = 1;

        for (int i = 1; i < MAX; i++)
            fact[i] = (i * fact[i - 1]) % MOD;

        invFact = new long[MAX];
        invFact[MAX - 1] = modPow(fact[MAX - 1], MOD - 2);

        for (int i = MAX - 2; i >= 0; i--)
            invFact[i] = (invFact[i + 1] * (i + 1)) % MOD;
    }

    // nCr
    private long C(int n, int r) {
        return fact[n] * invFact[n - r] % MOD * invFact[r] % MOD;
    }

    // binary exponentiation; used only once
    private long modPow(long a, int b) {
        long res = 1;

        while (b > 0) {
            if ((b & 1) == 1)
                res = (res * a) % MOD;

            a = (a * a) % MOD;
            b >>= 1;
        }

        return res;
    }
}
```

### 💡 Approach 2: using coin and beggar method -> (primes distributed among n elements) — [`Solution1735_CountWaysToMakeArrayWithProduct_Approach2.java`](./Solution1735_CountWaysToMakeArrayWithProduct_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-ways-to-make-array-with-product/solutions/6509372/)_

```java
import java.util.*;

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
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1735_CountWaysToMakeArrayWithProduct_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1735_count_ways_to_make_array_with_product/java/Solution1735_CountWaysToMakeArrayWithProduct_Approach1Test.java)
- [`Solution1735_CountWaysToMakeArrayWithProduct_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1735_count_ways_to_make_array_with_product/java/Solution1735_CountWaysToMakeArrayWithProduct_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
