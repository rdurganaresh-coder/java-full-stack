<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3352 — Count K-Reducible Numbers Less Than N

### *Dynamic Programming · Math, String, Dynamic Programming, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3352** | 🔴 Hard | Math, String, Dynamic Programming, Combinatorics | [`Solution3352_CountKReducibleNumbersLessThanN_Approach1.java`](./Solution3352_CountKReducibleNumbersLessThanN_Approach1.java) · [`Solution3352_CountKReducibleNumbersLessThanN_Approach2.java`](./Solution3352_CountKReducibleNumbersLessThanN_Approach2.java) · [`Solution3352_CountKReducibleNumbersLessThanN_Approach3.java`](./Solution3352_CountKReducibleNumbersLessThanN_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-k-reducible-numbers-less-than-n/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **binary** string `s` representing a number `n` in its binary form.

You are also given an integer `k`.

An integer `x` is called **k-reducible** if performing the following operation **at most** `k` times reduces it to 1:

  * Replace `x` with the **count** of set bits in its binary representation.



For example, the binary representation of 6 is `"110"`. Applying the operation once reduces it to 2 (since `"110"` has two set bits). Applying the operation again to 2 (binary `"10"`) reduces it to 1 (since `"10"` has one set bit).

Return an integer denoting the number of positive integers **less** than `n` that are **k-reducible**.

Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** s = "111", k = 1

**Output:** 3

**Explanation:**

`n = 7`. The 1-reducible integers less than 7 are 1, 2, and 4.

**Example 2:**

**Input:** s = "1000", k = 2

**Output:** 6

**Explanation:**

`n = 8`. The 2-reducible integers less than 8 are 1, 2, 3, 4, 5, and 6.

**Example 3:**

**Input:** s = "1", k = 3

**Output:** 0

**Explanation:**

There are no positive integers less than `n = 1`, so the answer is 0.

**Constraints:**

  * `1 <= s.length <= 800`
  * `s` has no leading zeros.
  * `s` consists only of the characters `'0'` and `'1'`.
  * `1 <= k <= 5`

---

## ☕ Java Solutions

### 💡 Approach 1: Done — [`Solution3352_CountKReducibleNumbersLessThanN_Approach1.java`](./Solution3352_CountKReducibleNumbersLessThanN_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/count-k-reducible-numbers-less-than-n/solutions/7639684/)_

```java
import java.util.*;

public class Solution3352_CountKReducibleNumbersLessThanN_Approach1 {
    static final int MOD = 1000000007;

    public int countKReducibleNumbers(String s, int k) {
        int n = s.length();
        long[][] C = new long[n + 1][n + 1];

        for (int i = 0; i <= n; i++) {
            C[i][0] = 1;
            for (int j = 1; j <= i; j++) {
                C[i][j] = (C[i - 1][j - 1] + C[i - 1][j]) % MOD;
            }
        }

        int[] steps = new int[n + 1];
        steps[1] = 0; 
        for (int i = 2; i <= n; i++) {
            steps[i] = steps[Integer.bitCount(i)] + 1;
        }

        long ans = 0;
        
        for (int targetBits = 1; targetBits < n; targetBits++) {
            if (steps[targetBits] <= k - 1) {
                ans = (ans + countWays(s, targetBits, C)) % MOD;
            }
        }

        return (int) ans;
    }

    private long countWays(String s, int targetBits, long[][] C) {
        long count = 0;
        int n = s.length();
        int currentBits = 0;
        
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') {
                int remainingSlots = n - 1 - i;
                int neededBits = targetBits - currentBits;
                if (neededBits >= 0 && neededBits <= remainingSlots) {
                    count = (count + C[remainingSlots][neededBits]) % MOD;
                }
                currentBits++;
            }
        }
     
        return count;
    }
}
```

### 💡 Approach 2: EASY JAVA SOLUTION — [`Solution3352_CountKReducibleNumbersLessThanN_Approach2.java`](./Solution3352_CountKReducibleNumbersLessThanN_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/count-k-reducible-numbers-less-than-n/solutions/7624978/)_

```java
import java.util.*;

public class Solution3352_CountKReducibleNumbersLessThanN_Approach2 {
    long facts[];
    long invfacts[];
    int MOD=1000_000_007;
    long power(long a,long b){
        if(b==0) return 1;
        long half=power(a,b/2)%MOD;
        long halfsquare=(half*half)%MOD;
        if(b%2==0) return halfsquare;
        else return (a*halfsquare)%MOD;
    }
    void initFactorial(int n){
        facts=new long[n+1];
        invfacts=new long[n+1];
        facts[0]=1;
        for(int i=1;i<=n;i++)
            facts[i]=(facts[i-1]*i)%MOD;
        
        for (int i = n; i >= 0; i--)
            invfacts[i] = power(facts[i], MOD - 2);
    }
    long nCr(int n,int r){
        if(r<0 || r>n) return 0;
        return (facts[n]%MOD* invfacts[r]%MOD * invfacts[n-r]%MOD)%MOD;
    }
    public int countKReducibleNumbers(String s, int k) {
         int n = s.length();
        initFactorial(n);

        int[] dp = new int[n + 1];
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            int bits = Integer.bitCount(i);
            dp[i] = 1 + dp[bits];
        }

        List<Integer> valid = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (dp[i] <= k)
                valid.add(i);
        }

        long count = 0;
        int ones = 0;

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') {
                int rem=n-i-1;
                for(int tar:valid){
                    int need=tar-ones;
                    count=(count+nCr(rem,need))%MOD;
                }
                ones++;
            }
        }

        return (int) count;
    }
}
```

### 💡 Approach 3: Java Detailed and Clear Solution PS: It took me 2 days to understand — [`Solution3352_CountKReducibleNumbersLessThanN_Approach3.java`](./Solution3352_CountKReducibleNumbersLessThanN_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem involves counting numbers that can be **reduced to 1** in at most `k` steps. Instead of brute-forcing all possible numbers, we utilize **precomputed reduction steps** and **binomial coefficients** to efficiently determine valid numbers without explicitly generating them.

**Key Observations**

1. **Reduction Steps**
   - The number of steps to reduce a number to `1` is determined by repeatedly applying the `bit count` operation.
   - We precompute these steps for all possible numbers up to the input length.

2. **Binary Representation and Choices**
   - The given binary string restricts which numbers can be formed.
   - At each position:
     - If the bit is `0`, we must continue.
     - If the bit is `1`, we can either keep it or replace it with `0`, counting all possible numbers formed by remaining bits.

3. **Using Combinations for Counting**
   - Instead of generating all valid numbers, we use **binomial coefficients** to count ways of placing a given number of `1`s in the remaining positions.
   - We only consider numbers where `reductionSteps[onesSoFar + j] < k`, ensuring they are reducible within `k` steps.

By combining **precomputed reduction steps** and **binomial coefficients**, we efficiently determine the count of valid numbers without iterating over all possibilities.

---

**Approach**

We break the problem down into three key steps:

**1. Precomputing Reduction Steps (`reductionSteps`)**

To determine how many steps it takes to reduce a number to `1`, we define:
- `reductionSteps[i] = 1 + reductionSteps[Integer.bitCount(i)]`, where `Integer.bitCount(i)` gives the number of `1`s in the binary representation of `i`.
- `reductionSteps[1] = 0` since `1` is already at its final state.

This helps us quickly check if a number is **k-reducible**.

Example values for `reductionSteps`:

This step runs in **O(N)** time.

---

**2. Computing Binomial Coefficients (`binomial`)**

At each step, we need to count how many numbers can be formed with a given number of `1`s. Instead of explicitly generating all possible binary numbers, we use **binomial coefficients**, which count how many ways we can choose `j` `1`s from `i` available positions.

The formula for binomial coefficients follows **Pascal’s Triangle**:
\[
C(i, j) = C(i-1, j) + C(i-1, j-1)
\]
Where:
- \( C(i, 0) = 1 \) (only one way to select `0` items)
- \( C(i, i) = 1 \) (only one way to select all `i` items)

---

**Understanding Binomial Computation with Examples**

Let's see how we precompute binomial coefficients for different lengths.

**Case: Length = 1**

For a binary string of length `1`:
- If `0` set bits → Only one way: `"0"`
- If `1` set bit → Only one way: `"1"`

| `i \ j` | 0 | 1 |
|---------|---|---|
| 0       | 1 |   |
| 1       | 1 | 1 |

---

**Case: Length = 2**

For a binary string of length `2`, we can have `0`, `1`, or `2` set bits.

- **0 set bits (`00`) → 1 way**
- **1 set bit (`01`, `10`) → 2 ways**
- **2 set bits (`11`) → 1 way**

| `i \ j` | 0 | 1 | 2 |
|---------|---|---|---|
| 0       | 1 |   |   |
| 1       | 1 | 1 |   |
| 2       | 1 | 2 | 1 |

Here, the `2` in `C(2,1)` tells us that there are `2` ways to place `1` set bit among `2` positions:
- `"10"`
- `"01"`

---

**Case: Length = 3**

For a binary string of length `3`, we can have `0`, `1`, `2`, or `3` set bits.

- **0 set bits (`000`) → 1 way**
- **1 set bit (`001`, `010`, `100`) → 3 ways**
- **2 set bits (`011`, `101`, `110`) → 3 ways**
- **3 set bits (`111`) → 1 way**

| `i \ j` | 0 | 1 | 2 | 3 |
|---------|---|---|---|---|
| 0       | 1 |   |   |   |
| 1       | 1 | 1 |   |   |
| 2       | 1 | 2 | 1 |   |
| 3       | 1 | 3 | 3 | 1 |

For `j = 1` (one set bit), the `3` in `C(3,1)` tells us that there are `3` ways to place `1` set bit among `3` positions:
- `"100"`
- `"010"`
- `"001"`

Similarly, for `j = 2` (two set bits), the `3` in `C(3,2)` tells us that there are `3` ways:
- `"110"`
- `"101"`
- `"011"`

---
**3. Counting K-Reducible Numbers**

Now that we have precomputed the **binomial coefficients**, we iterate over the binary string to count all valid numbers that are **K-reducible**.

---

**Key Observations**

1. **Encountering a `0`**
   - If the current bit is `0`, we must **continue**, as we cannot change it. The number remains constrained.

2. **Encountering a `1`**
   - We have **two choices**:
     1. **Keep the `1`** → Increment `onesSoFar`, as this bit will contribute to the total count of set bits.
     2. **Take `0` instead** → This removes the constraint, allowing us to count all possible numbers formed with the remaining bits.

3. **Counting Possibilities**
   - We use our **precomputed binomial coefficients** to efficiently count numbers formed by different combinations of `1`s in the remaining bits.
   - We only consider numbers where:

     `{reductionSteps}[onesSoFar + j] < k`

    - Although we are given **k steps**, we must remember that **one step is always required** to convert a number into its set bit count. This means that a number with `x` set bits will **already take one step** before we can apply further reductions.

        Thus, when checking the condition:

        `{reductionSteps}[onesSoFar + j] < k`

        we ensure that the number can be fully reduced within the remaining `k - 1` steps, accounting for the initial transformation into its bit count.

        This is why we check for **strictly less than `k`**, rather than `≤ k`. 🚀

---

**Dry Run with Binary String `"1010"` and `k = 2`**

Now, let’s go through the algorithm **step by step**, tracking variables in a table.

**Initial Precomputed Arrays**

**Binomial Coefficients (`binomial` table up to length 3)**

| `i \ j` | 0 | 1 | 2 | 3 |
|---------|---|---|---|---|
| 0       | 1 |   |   |   |
| 1       | 1 | 1 |   |   |
| 2       | 1 | 2 | 1 |   |
| 3       | 1 | 3 | 3 | 1 |

**Reduction Steps (`reductionSteps`)**

Reduction steps tell us how many times we need to apply the **bit count operation** before reaching `1`.

| **Value** | 1 | 2 | 3 | 4 |
|-----------|---|---|---|---|
| **Steps** | 0 | 1 | 1 | 2 |

---

**Step-by-Step Execution**

| **Index (`i`)** | **Current Bit (`s[i]`)** | **Remaining Bits** | **onesSoFar** | **Possible `j` Values** | **Valid `j` Values** (where `reductionSteps < k`) | **Increment `count`** |
|---------------|----------------|----------------|-------------|--------------------|-----------------------------------|-----------------|
| **0**         | **1**           | `3`            | `0`         | `0, 1, 2, 3`       | `0, 1`                           | `C(3,0) + C(3,1) = 1 + 3 = 4` |
| **1**         | **0**           | `2`            | `1`         | —                  | —                                 | —               |
| **2**         | **1**           | `1`            | `1`         | `0, 1`             | `0`                               | `C(1,0) = 1`    |
| **3**         | **0**           | `0`            | `2`         | —                  | —                                 | —               |

---

**Final Count Calculation**

We sum all the values from the `count` column:
\[
4 + 1 = 5
\]
Thus, for `"1010"` and `k = 2`, the output is **5**.

**Key Takeaways from Dry Run**

1. **Effect of `0`s**
   - At index `1` and `3`, the `0`s force us to continue without making choices.

2. **Effect of `1`s**
   - At index `0`, we consider `3` remaining bits and sum `C(3,0)` and `C(3,1)`.
   - At index `2`, we consider `1` remaining bit and sum `C(1,0)`.

3. **Using `binomial` & `reductionSteps`**
   - We efficiently count valid numbers without generating them explicitly.
   - The **constraint check** `reductionSteps[onesSoFar + j] < k` ensures we only count numbers that are reducible.

---
**Complexity**

**Time Complexity**

1. **Precomputing Reduction Steps**:
   - Runs in **O(N)** time, where `N` is the length of the input string.

2. **Precomputing Binomial Coefficients**:
   - Follows Pascal’s triangle, computed in **O(N²)** time.

3. **Iterating Through the Binary String**:
   - For each `1` encountered, we iterate over `remainingBits` (at most `N` iterations), making this **O(N²)** in the worst case.

**Overall Complexity**

- **O(N²)** due to binomial coefficient computation and iteration through the string.

---

**Space Complexity**

1. **Reduction Steps Array**: **O(N)**
2. **Binomial Coefficient Table**: **O(N²)**
3. **Other Variables**: **O(1)**

**Overall Space Complexity**

- **O(N²)** due to binomial coefficient storage.

_Explanation source: [original post](https://leetcode.com/problems/count-k-reducible-numbers-less-than-n/solutions/6411365/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution3352_CountKReducibleNumbersLessThanN_Approach3 {
    static final int MOD = 1_000_000_007;

    public int countKReducibleNumbers(String s, int k) {
        int length = s.length();
        char[] binary = s.toCharArray();

        // Precompute the reduction steps required for each number
        int[] reductionSteps = new int[length + 1];
        Arrays.fill(reductionSteps, -1);
        reductionSteps[1] = 0;
        for (int i = 2; i <= length; i++) {
            reductionSteps[i] = 1 + reductionSteps[Integer.bitCount(i)];
        }

        // Compute binomial coefficients
        int[][] binomial = new int[length + 1][length + 1]; // Adjust size
        binomial[0][0] = 1;
        for (int i = 1; i <= length; i++) { // Adjust loop bounds
            binomial[i][0] = 1;
            for (int j = 1; j <= i; j++) {
                binomial[i][j] = (binomial[i - 1][j] + binomial[i - 1][j - 1]) % MOD;
            }
        }

        int count = 0;
        int onesSoFar = 0;

        for (int i = 0; i < length; i++) {
            if (binary[i] == '0') continue;
            int remainingBits = length - i - 1;

            for (int j = 0; j <= remainingBits; j++) {
                if (reductionSteps[onesSoFar + j] >= k) continue; // Fix condition
                count = (count + binomial[remainingBits][j]) % MOD;
            }
            onesSoFar++;
        }

        return count-1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3352_CountKReducibleNumbersLessThanN_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3352_count_k_reducible_numbers_less_than_n/java/Solution3352_CountKReducibleNumbersLessThanN_Approach1Test.java)
- [`Solution3352_CountKReducibleNumbersLessThanN_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3352_count_k_reducible_numbers_less_than_n/java/Solution3352_CountKReducibleNumbersLessThanN_Approach2Test.java)
- [`Solution3352_CountKReducibleNumbersLessThanN_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3352_count_k_reducible_numbers_less_than_n/java/Solution3352_CountKReducibleNumbersLessThanN_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
