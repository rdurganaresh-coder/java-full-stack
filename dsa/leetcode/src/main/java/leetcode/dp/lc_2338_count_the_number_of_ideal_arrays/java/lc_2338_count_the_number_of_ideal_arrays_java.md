<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2338 — Count the Number of Ideal Arrays

### *Dynamic Programming · Math, Dynamic Programming, Combinatorics, Number Theory, Prime Factorization, Fermat's Little Theorem*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2338** | 🔴 Hard | Math, Dynamic Programming, Combinatorics, Number Theory, Prime Factorization, Fermat's Little Theorem | [`Solution2338_CountTheNumberOfIdealArrays_Approach1.java`](./Solution2338_CountTheNumberOfIdealArrays_Approach1.java) · [`Solution2338_CountTheNumberOfIdealArrays_Approach2.java`](./Solution2338_CountTheNumberOfIdealArrays_Approach2.java) · [`Solution2338_CountTheNumberOfIdealArrays_Approach3.java`](./Solution2338_CountTheNumberOfIdealArrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-ideal-arrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers `n` and `maxValue`, which are used to describe an **ideal** array.

A **0-indexed** integer array `arr` of length `n` is considered **ideal** if the following conditions hold:

  * Every `arr[i]` is a value from `1` to `maxValue`, for `0 <= i < n`.
  * Every `arr[i]` is divisible by `arr[i - 1]`, for `0 < i < n`.



Return _the number of**distinct** ideal arrays of length _`n`. Since the answer may be very large, return it modulo `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 2, maxValue = 5
    **Output:** 10
    **Explanation:** The following are the possible ideal arrays:
    - Arrays starting with the value 1 (5 arrays): [1,1], [1,2], [1,3], [1,4], [1,5]
    - Arrays starting with the value 2 (2 arrays): [2,2], [2,4]
    - Arrays starting with the value 3 (1 array): [3,3]
    - Arrays starting with the value 4 (1 array): [4,4]
    - Arrays starting with the value 5 (1 array): [5,5]
    There are a total of 5 + 2 + 1 + 1 + 1 = 10 distinct ideal arrays.
    

**Example 2:**
    
    
    **Input:** n = 5, maxValue = 3
    **Output:** 11
    **Explanation:** The following are the possible ideal arrays:
    - Arrays starting with the value 1 (9 arrays): 
       - With no other distinct values (1 array): [1,1,1,1,1] 
       - With 2^nd distinct value 2 (4 arrays): [1,1,1,1,2], [1,1,1,2,2], [1,1,2,2,2], [1,2,2,2,2]
       - With 2^nd distinct value 3 (4 arrays): [1,1,1,1,3], [1,1,1,3,3], [1,1,3,3,3], [1,3,3,3,3]
    - Arrays starting with the value 2 (1 array): [2,2,2,2,2]
    - Arrays starting with the value 3 (1 array): [3,3,3,3,3]
    There are a total of 9 + 1 + 1 = 11 distinct ideal arrays.
    

**Constraints:**

  * `2 <= n <= 10^4`
  * `1 <= maxValue <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2338_CountTheNumberOfIdealArrays_Approach1.java`](./Solution2338_CountTheNumberOfIdealArrays_Approach1.java)

```java
import java.util.*;

public class Solution2338_CountTheNumberOfIdealArrays_Approach1 {

    static int MOD = 1000000007;
    static int MAX_N = 10010;
    static int MAX_P = 15; // There are up to 15 prime factors
    static int[][] c = new int[MAX_N + MAX_P][MAX_P + 1];
    static int[] sieve = new int[MAX_N]; // Minimum prime factor
    static List<Integer>[] ps = new List[MAX_N]; // List of prime factor counts

    public Solution2338_CountTheNumberOfIdealArrays_Approach1() {
        if (c[0][0] == 1) {
            return;
        }

        for (int i = 0; i < MAX_N; i++) {
            ps[i] = new ArrayList<>();
        }

        for (int i = 2; i < MAX_N; i++) {
            if (sieve[i] == 0) {
                for (int j = i; j < MAX_N; j += i) {
                    if (sieve[j] == 0) {
                        sieve[j] = i;
                    }
                }
            }
        }

        for (int i = 2; i < MAX_N; i++) {
            int x = i;
            while (x > 1) {
                int p = sieve[x], cnt = 0;
                while (x % p == 0) {
                    x /= p;
                    cnt++;
                }
                ps[i].add(cnt);
            }
        }

        c[0][0] = 1;
        for (int i = 1; i < MAX_N + MAX_P; i++) {
            c[i][0] = 1;
            for (int j = 1; j <= Math.min(i, MAX_P); j++) {
                c[i][j] = (c[i - 1][j] + c[i - 1][j - 1]) % MOD;
            }
        }
    }

    public int idealArrays(int n, int maxValue) {
        long ans = 0;
        for (int x = 1; x <= maxValue; x++) {
            long mul = 1;
            for (int p : ps[x]) {
                mul = (mul * c[n + p - 1][p]) % MOD;
            }
            ans = (ans + mul) % MOD;
        }
        return (int) ans;
    }
}
```

### 💡 Approach 2: DP + Combinatorics |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution2338_CountTheNumberOfIdealArrays_Approach2.java`](./Solution2338_CountTheNumberOfIdealArrays_Approach2.java)

#### 📝 Explanation

**🤔 Understanding the Question**

- We're given two integers `n` (the length of array) and `maxi` the maximum value.
- We need to count how many arrays `arr` of length `n` satisfy:
    - `1` ≤ `arr[i]` ≤ `maxi` for all `i`
    - `arr[i]` is divisible by `arr[i-1]` for every `i` > `0`
- Return the result modulo $$10^9 + 7$$.
---
**💡 Approach Overview**

**DP Part**

- Let `dp[v][k]` = **number of strict divisor-chains** of length `k` ending at value `v`.
- **Base Case:** For all `v`, `dp[v][1]` = `1` (chain of length `1`).
- **Transition:** For each `i` in `[1...maxi]`, for each multiple `j` such that `i*j` ≤ `maxi`,

- Where `m = min(n, 14)` since no chain longer than `14` is useful due to the limits.
**Combinatorics Part**

- Any chain of length `k` can be “spread” into an array of length `n` by choosing which `k - 1` of the `n - 1` transitions actually occur → that's $$ \binom {n-1}{k-1}. $$
- Total answer is the sum:
$$
\text{result} \; = \; \sum_{v \,=\, 1}^{\text{maxi}} \; \sum_{k \,=\, 1}^{m} \; \text{dp}[v][k] \cdot \binom{n - 1}{k - 1}
$$
---
**✅ Step-wise Explanation**

**1️⃣ Step 1 → Mod Power Function**

- This is used to calculate $$a^b \bmod m$$.
- It's used in mod inverse in this problem to compute the binomial coefficients.
---
**2️⃣ Step 2 → Factorial by Memoization**

- This function is used to calculate the factorials of numbers.
- We also use memoization here to avoid recomputing factorials again and again.
---
**3️⃣ Step 3 → Mod Inv Function**

- This function is used to compute the **modular inverse** of the factorials that we're computing on.
---
**4️⃣ Step 4 → DP Table**

- We initialize `dp[i][1] = 1` for all `i` from `[1, maxi]` because the base case is that each number can start a sequence of length `1`.
- For each `i` we try all possible multiples using `i*j`.
- We update `dp[i*j][k+1]` using `dp[i][k]` → and keep extending our divisor chains or sequences.
**🧐 Why up to 14?**

- From the constraints, `n` ≤ $$10^4$$, so the maximum number we work with `maxi` is $$10^4$$.
- As we are building **strictly increasing divisor chains**.
- The **maximum length** of such a chain is **limited** because →
- Each number in the chain must be a **strict multiple** of the previous.
- So, even in the **best case** (starting from 1, then 2, then 4, then 8, ...), each step at least **doubles the** **number**.
- That gives a maximum of $$log₂ \ (10^4)$$ ≈ $$13.3$$, so the **longest possible chain** is at most `14`.
---
**5️⃣ Step 5 → Computing Final Result**

- For every valid sequence of length `j` ending at value `i`, we:
- Multiply `dp[i][j]` with **how many ways** to position `j` elements in an array of size `n`: i.e. $$ \binom {n-1}{j-1}. $$
---
**General Flow Visualization**

---
**🚶‍♂️Example Walkthrough**

- For `n = 4` and `maxi = 6`:
  - We want to find how many arrays of length `4` where:
    - Each element `≤ 6`
    - For `i > 0`: `arr[i] % arr[i-1] == 0`
- **Step 1: Initialize `dp[i][1] = 1` for all `i in [1, 6]`**
  - This means arrays of length `1` ending at any number `1 to 6` are valid.
- **Step 2: Build up to length 2 to 4 using multiples**
  - For example:
    - For `i = 1`:
      - `j = 2`, `i*j = 2`, update `dp[2][2] += dp[1][1]`
      - `j = 3`, `i*j = 3`, update `dp[3][2] += dp[1][1]`
      - ... up to `i*j ≤ 6`
    - For `i = 2`:
      - `j = 2`, `i*j = 4`, update `dp[4][2] += dp[2][1]`
      - `j = 3`, `i*j = 6`, update `dp[6][2] += dp[2][1]`
    - And so on...
- **Final DP structure :**
  - `dp[1][1] = 1`, `dp[2][1] = 1`, ... `dp[6][1] = 1`
  - `dp[2][2] = 2` (from `1` and `2`), `dp[3][2] = 2`, `dp[4][2] = 2`, ...
  - Higher levels like `dp[6][3]` or `dp[4][3]` are built similarly.
- **Step 3: Compute total using combinations**
  - For each `i in [1, 6]` and `len in [1, 4]`:
    - `res` += `dp[i][len]` * $$ \binom {n-1}{len-1} $$
    - We use **modular inverse** + **factorials for computing** $$ \binom {a}{b}$$
      → i.e., `mod_inv(n - 1, n - len)`
- Example final additions:
  - If `dp[2][3] = 3` and `n = 4`, then:
    - **Contribution** = `3 *` $$ \binom {3}{1} $$ `= 3 * 3 = 9`
  - All such values are added to `res`
- **Final answer** is the total modulo `1e9 + 7` from all `dp[i][len]` * $$ \binom {n-1}{len-1} $$
---
**💻 Implementation**

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-ideal-arrays/solutions/6675673/)_

```java
import java.util.*;

public class Solution2338_CountTheNumberOfIdealArrays_Approach2 {
    static final int mod = 1000000007;
    int[] factMemo = new int[100000];
    int[][] dp = new int[100000][15];

    long power(long a, long b, long m) {
        long res = 1;
        while (b > 0) {
            if ((b & 1) == 1) res = (res * a) % m;
            a = (a * a) % m;
            b >>= 1;
        }
        return res;
    }

    long fact(int x) {
        if (x == 0) return 1;
        if (factMemo[x] != 0) return factMemo[x];
        factMemo[x] = (int)((1L * x * fact(x - 1)) % mod);
        return factMemo[x];
    }

    long mod_inv(int a, int b) {
        return fact(a) * power(fact(b), mod - 2, mod) % mod * power(fact(a - b), mod - 2, mod) % mod;
    }

    public int idealArrays(int n, int maxi) {
        int m = Math.min(n, 14);
        for (int i = 1; i <= maxi; i++)
            for (int j = 1; j <= m; j++)
                dp[i][j] = 0;
        for (int i = 1; i <= maxi; i++) {
            dp[i][1] = 1;
            for (int j = 2; i * j <= maxi; j++)
                for (int k = 1; k < m; k++)
                    dp[i * j][k + 1] += dp[i][k];
        }
        long res = 0;
        for (int i = 1; i <= maxi; i++)
            for (int j = 1; j <= m; j++)
                res = (res + mod_inv(n - 1, n - j) * dp[i][j]) % mod;
        return (int)res;
    }
}
```

### 💡 Approach 3: Beats 100% || 💡 Ideal Arrays Using DP + Combinatorics 💡 — [`Solution2338_CountTheNumberOfIdealArrays_Approach3.java`](./Solution2338_CountTheNumberOfIdealArrays_Approach3.java)

#### 📝 Explanation

**🧠 Intuition**

The problem requires us to count the number of *ideal arrays* of length `n` such that each element is ≤ `maxValue` and the array is non-decreasing with a divisibility property.

To solve this, we need to consider how each number can grow by multiplying it by one of its divisors. This hints toward a **multiplicative structure** and leads us to use **dynamic programming** with **combinatorics**.
We also precompute values using the **Sieve of Eratosthenes** to get the number of valid sequences ending at each number.

---

**🛠️ Approach**

We use **precomputation** and **dynamic programming** with the following steps:

1. **Precompute Binomial Coefficients (nCr)**:
   Use Pascal’s Triangle to fill a `comb` table up to 10000, since we can have arrays of length up to 10⁴.
   `comb[n][r]` gives us the number of ways to choose `r` bars to divide `n` stars — this is the **stars and bars** combinatorial technique.

2. **Use Modified Sieve to Count Sequences**:
   - `cnt[i][j]` represents how many sequences of length `j + 1` can end at value `i`.
   - We iterate over every number `div` from 1 to 10000 and use its multiples to build sequences of increasing length.

3. **Final Computation**:
   For each `i` from 1 to `maxValue`, we go over all valid bar counts (sequence lengths), and multiply the number of ways to build a sequence ending in `i` with the number of ways to place those values in a sequence of length `n`. Sum everything up under modulo.

---

**⏱️ Complexity**

- **Time complexity:**
  $$O(n \cdot \log n + n \cdot k)$$
  Where `k` is the max number of bars (14 in this case).
  Precomputing combinations and using sieve both cost about $$O(n \cdot k)$$.

- **Space complexity:**
  $$O(n \cdot k)$$
  We store precomputed binomial coefficients and count tables.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-ideal-arrays/solutions/6676012/)_

```java
import java.util.*;

public class Solution2338_CountTheNumberOfIdealArrays_Approach3 {
    int MOD = 1000000007;
    int[][] cnt = new int[10001][14];
    int[][] comb = new int[10001][14];

    public Solution2338_CountTheNumberOfIdealArrays_Approach3() {
        for (int s = 0; s < 10001; s++) {
            for (int r = 0; r <= Math.min(s, 13); r++) {
                comb[s][r] = (r == 0 || r == s) ? 1 : (comb[s - 1][r - 1] + comb[s - 1][r]) % MOD;
            }
        }

        for (int div = 1; div < 10001; div++) {
            cnt[div][0]++;
            for (int i = div * 2; i < 10001; i += div) {
                for (int bars = 0; bars < 13; bars++) {
                    if (cnt[div][bars] > 0)
                        cnt[i][bars + 1] += cnt[div][bars];
                }
            }
        }
    }

    public int idealArrays(int n, int maxValue) {
        int res = 0;
        for (int i = 1; i <= maxValue; i++) {
            for (int bars = 0; bars < Math.min(14, n); bars++) {
                res = (int)((res + 1L * cnt[i][bars] * comb[n - 1][bars]) % MOD);
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2338_CountTheNumberOfIdealArrays_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2338_count_the_number_of_ideal_arrays/java/Solution2338_CountTheNumberOfIdealArrays_Approach1Test.java)
- [`Solution2338_CountTheNumberOfIdealArrays_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2338_count_the_number_of_ideal_arrays/java/Solution2338_CountTheNumberOfIdealArrays_Approach2Test.java)
- [`Solution2338_CountTheNumberOfIdealArrays_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2338_count_the_number_of_ideal_arrays/java/Solution2338_CountTheNumberOfIdealArrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
