<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1994 — The Number of Good Subsets

### *Dynamic Programming · Array, Hash Table, Math, Dynamic Programming, Bit Manipulation, Counting, Number Theory, Bitmask, Sieve Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1994** | 🔴 Hard | Array, Hash Table, Math, Dynamic Programming, Bit Manipulation, Counting, Number Theory, Bitmask, Sieve Theory | [`Solution1994_TheNumberOfGoodSubsets_Approach1.java`](./Solution1994_TheNumberOfGoodSubsets_Approach1.java) · [`Solution1994_TheNumberOfGoodSubsets_Approach2.java`](./Solution1994_TheNumberOfGoodSubsets_Approach2.java) | [Open Problem](https://leetcode.com/problems/the-number-of-good-subsets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. We call a subset of `nums` **good** if its product can be represented as a product of one or more **distinct prime** numbers.

  * For example, if `nums = [1, 2, 3, 4]`: 
    * `[2, 3]`, `[1, 2, 3]`, and `[1, 3]` are **good** subsets with products `6 = 2*3`, `6 = 2*3`, and `3 = 3` respectively.
    * `[1, 4]` and `[4]` are not **good** subsets with products `4 = 2*2` and `4 = 2*2` respectively.



Return _the number of different**good** subsets in _`nums` _**modulo** _`10^9 + 7`.

A **subset** of `nums` is any array that can be obtained by deleting some (possibly none or all) elements from `nums`. Two subsets are different if and only if the chosen indices to delete are different.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 6
    **Explanation:** The good subsets are:
    - [1,2]: product is 2, which is the product of distinct prime 2.
    - [1,2,3]: product is 6, which is the product of distinct primes 2 and 3.
    - [1,3]: product is 3, which is the product of distinct prime 3.
    - [2]: product is 2, which is the product of distinct prime 2.
    - [2,3]: product is 6, which is the product of distinct primes 2 and 3.
    - [3]: product is 3, which is the product of distinct prime 3.
    

**Example 2:**
    
    
    **Input:** nums = [4,2,3,15]
    **Output:** 5
    **Explanation:** The good subsets are:
    - [2]: product is 2, which is the product of distinct prime 2.
    - [2,3]: product is 6, which is the product of distinct primes 2 and 3.
    - [2,15]: product is 30, which is the product of distinct primes 2, 3, and 5.
    - [3]: product is 3, which is the product of distinct prime 3.
    - [15]: product is 15, which is the product of distinct primes 3 and 5.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 30`

---

## ☕ Java Solutions

### 💡 Approach 1: Well Implemented Solution || BitMask DP || knapsack-Like Pb  — [`Solution1994_TheNumberOfGoodSubsets_Approach1.java`](./Solution1994_TheNumberOfGoodSubsets_Approach1.java)

```java
import java.util.*;

public class Solution1994_TheNumberOfGoodSubsets_Approach1 {
    int[] primes = new int[]{ 2 , 3 , 5 , 7 , 11 , 13 , 17 , 19 , 23, 29 } ; 
    int mod = 1_000_000_007 ;
    long modE( int n ){
        if( n == 0 ) return 1 ; 
        if( n <= 30 ) return 1 << n ; 
        long rs = modE( n/2 ) ; 
        rs = ( rs * rs ) % mod ; 
        if( n % 2 == 1 ){
            rs = ( rs * 2 ) % mod ; 
        }
        return rs ;
    }
    int getMask( int n ){
        int mask = 0 ; 
        for( int i=0 ; i<10 ; ++i ){
            if( n % primes[i] == 0 ){
                if( (n/primes[i]) % primes[i] == 0 ) return -1; 
                mask |= ( 1 << i ) ; 
            }       
        }
        return mask ; 
    }
    public int numberOfGoodSubsets(int[] nums) {
        int n = nums.length ; 
        int mask = 1 << 10 ; 
        long[] dp = new long[mask] ; 
        dp[0] = 1 ; 
        int[] count= new int[31] ; 
        for( int num : nums ){
            count[num]++ ; 
        }
        for( int i=2 ; i<=30 ; ++i ){
            if( count[i] == 0 ) continue ; 
            int m = getMask(i) ;
            if( m != -1 ){
                for( int j=mask-1 ;j>=0 ; --j ){
                    if( ( j & m ) == 0 ){
                        dp[j|m] = ( dp[j|m] + dp[j] * count[i] ) % mod ; 
                    }
                }
            }  
        }
        long rs = 0 ; 
        for( int i=1 ; i<mask ; ++i ){
            rs = ( rs + dp[i] ) % mod ; 
        }
        rs = ( rs * modE(count[1])) % mod ; 
        return (int) rs ; 
    }
}
```

### 💡 Approach 2: 4ms — [`Solution1994_TheNumberOfGoodSubsets_Approach2.java`](./Solution1994_TheNumberOfGoodSubsets_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/the-number-of-good-subsets/solutions/6388996/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution1994_TheNumberOfGoodSubsets_Approach2 {
    public int numberOfGoodSubsets(int[] nums) {
        int MOD = 1000000007;
        int[] primes = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};
        int[] masks = new int[31];

        for (int num = 2; num <= 30; ++num) {
            int mask = 0;
            int temp = num;
            boolean good = true;
            for (int i = 0; i < primes.length; ++i) {
                int p = primes[i];
                if (temp % p == 0) {
                    int count = 0;
                    while (temp % p == 0) {
                        temp /= p;
                        count++;
                    }
                    if (count > 1) {
                        good = false;
                        break;
                    }
                    mask |= (1 << i);
                }
            }
            if (good) {
                masks[num] = mask;
            } else {
                masks[num] = -1; // Mark as not good
            }
        }

        int[] counts = new int[31];
        int count1 = 0;
        for (int num : nums) {
            if (num == 1) {
                count1++;
            } else if (num <= 30) {
                counts[num]++;
            }
        }

        long[] dp = new long[1 << 10];
        dp[0] = 1;

        for (int num = 2; num <= 30; ++num) {
            if (masks[num] == -1 || counts[num] == 0) {
                continue;
            }
            for (int mask = 0; mask < (1 << 10); ++mask) {
                if (dp[mask] > 0 && (mask & masks[num]) == 0) {
                    int newMask = mask | masks[num];
                    dp[newMask] = (dp[newMask] + dp[mask] * counts[num]) % MOD;
                }
            }
        }

        long ans = 0;
        for (int mask = 1; mask < (1 << 10); ++mask) {
            ans = (ans + dp[mask]) % MOD;
        }

        if (count1 > 0) {
            long powerOf2 = 1;
            for (int i = 0; i < count1; ++i) {
                powerOf2 = (powerOf2 * 2) % MOD;
            }
            ans = (ans * powerOf2) % MOD;
        }

        return (int) ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1994_TheNumberOfGoodSubsets_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1994_the_number_of_good_subsets/java/Solution1994_TheNumberOfGoodSubsets_Approach1Test.java)
- [`Solution1994_TheNumberOfGoodSubsets_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1994_the_number_of_good_subsets/java/Solution1994_TheNumberOfGoodSubsets_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
