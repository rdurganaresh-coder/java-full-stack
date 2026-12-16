<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2572 — Count the Number of Square-Free Subsets

### *Dynamic Programming · Array, Math, Dynamic Programming, Bit Manipulation, Number Theory, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2572** | 🟡 Medium | Array, Math, Dynamic Programming, Bit Manipulation, Number Theory, Bitmask | [`Solution2572_CountTheNumberOfSquareFreeSubsets.java`](./Solution2572_CountTheNumberOfSquareFreeSubsets.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-square-free-subsets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer **0-indexed** array `nums`.

A subset of the array `nums` is **square-free** if the product of its elements is a **square-free integer**.

A **square-free integer** is an integer that is divisible by no square number other than `1`.

Return _the number of square-free non-empty subsets of the array_ **nums**. Since the answer may be too large, return it **modulo** `10^9 + 7`.

A **non-empty** **subset** of `nums` is an array that can be obtained by deleting some (possibly none but not all) elements from `nums`. Two subsets are different if and only if the chosen indices to delete are different.

**Example 1:**
    
    
    **Input:** nums = [3,4,4,5]
    **Output:** 3
    **Explanation:** There are 3 square-free subsets in this example:
    - The subset consisting of the 0^th element [3]. The product of its elements is 3, which is a square-free integer.
    - The subset consisting of the 3^rd element [5]. The product of its elements is 5, which is a square-free integer.
    - The subset consisting of 0^th and 3^rd elements [3,5]. The product of its elements is 15, which is a square-free integer.
    It can be proven that there are no more than 3 square-free subsets in the given array.

**Example 2:**
    
    
    **Input:** nums = [1]
    **Output:** 1
    **Explanation:** There is 1 square-free subset in this example:
    - The subset consisting of the 0^th element [1]. The product of its elements is 1, which is a square-free integer.
    It can be proven that there is no more than 1 square-free subset in the given array.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 30`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Java Solution — [`Solution2572_CountTheNumberOfSquareFreeSubsets.java`](./Solution2572_CountTheNumberOfSquareFreeSubsets.java)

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

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-square-free-subsets/solutions/7479959/)_

```java
import java.util.*;

public class Solution2572_CountTheNumberOfSquareFreeSubsets {
    List<Integer> prime = new ArrayList<>();
    int n;
    int[][] primes;
    int mod = 1_000_000_007;
    Long dp[][];
    boolean isPrime(int val) {
        if (val < 2) return false;
        for (int i = 2; i * i <= val; i++) {
            if (val % i == 0) return false;
        }
        return true;
    }

    void setprime(int val, int[] arr) {
        for (int i = 0; i < n; i++) {
            int c = 0;
            int v = val;
            while (v % prime.get(i) == 0) {
                c++;
                v /= prime.get(i);
            }
            arr[i] = c;
        }
    }

    long helper(List<Integer> pos, int idx, int mask) {
        if (idx == pos.size()) return 1;
        if(dp[mask][idx]!=null) return dp[mask][idx];
        long res = helper(pos, idx + 1, mask) % mod;
        
        int val = pos.get(idx);
        int newMask = mask;
        boolean ok = true;

        for (int i = 0; i < n; i++) {
            if (primes[val][i] == 1) {
                if ((mask & (1 << i)) != 0) {
                    ok = false;
                    break;
                }
                newMask |= (1 << i);
            }
        }

        if (ok) {
            res = (res + helper(pos, idx + 1, newMask)) % mod;
        }

        return dp[mask][idx]=res;
    }

    public int squareFreeSubsets(int[] nums) {
       
        for (int i = 2; i <= 30; i++) {
            if (isPrime(i)) prime.add(i);
        }

        n = prime.size();
        primes = new int[31][n];

        for (int i = 2; i <= 30; i++) {
            setprime(i, primes[i]);
        }

    
        List<Integer> pos = new ArrayList<>();
        for (int x : nums) {
            boolean ok = true;
            for (int i = 0; i < n; i++) {
                if (primes[x][i] > 1) {
                    ok = false;
                    break;
                }
            }
            if (ok) pos.add(x);
        }
        dp=new Long[1<<n][pos.size()];
        long ans = helper(pos, 0, 0) - 1; 
        return (int)((ans + mod) % mod);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2572_CountTheNumberOfSquareFreeSubsetsTest.java`](../../../../../../test/java/leetcode/dp/lc_2572_count_the_number_of_square_free_subsets/java/Solution2572_CountTheNumberOfSquareFreeSubsetsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
