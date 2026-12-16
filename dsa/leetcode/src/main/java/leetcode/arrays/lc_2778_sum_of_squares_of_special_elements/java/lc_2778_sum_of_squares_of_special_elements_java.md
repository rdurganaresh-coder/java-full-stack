<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2778 — Sum of Squares of Special Elements

### *Arrays, Hashing & Greedy · Array, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2778** | 🟢 Easy | Array, Enumeration | [`Solution2778_SumOfSquaresOfSpecialElements_Approach1.java`](./Solution2778_SumOfSquaresOfSpecialElements_Approach1.java) · [`Solution2778_SumOfSquaresOfSpecialElements_Approach2.java`](./Solution2778_SumOfSquaresOfSpecialElements_Approach2.java) · [`Solution2778_SumOfSquaresOfSpecialElements_Approach3.java`](./Solution2778_SumOfSquaresOfSpecialElements_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-of-squares-of-special-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **1-indexed** integer array `nums` of length `n`.

An element `nums[i]` of `nums` is called **special** if `i` divides `n`, i.e. `n % i == 0`.

Return _the**sum of the squares** of all **special** elements of _`nums`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 21
    **Explanation:** There are exactly 3 special elements in nums: nums[1] since 1 divides 4, nums[2] since 2 divides 4, and nums[4] since 4 divides 4. 
    Hence, the sum of the squares of all special elements of nums is nums[1] * nums[1] + nums[2] * nums[2] + nums[4] * nums[4] = 1 * 1 + 2 * 2 + 4 * 4 = 21.  
    

**Example 2:**
    
    
    **Input:** nums = [2,7,1,19,18,3]
    **Output:** 63
    **Explanation:** There are exactly 4 special elements in nums: nums[1] since 1 divides 6, nums[2] since 2 divides 6, nums[3] since 3 divides 6, and nums[6] since 6 divides 6. 
    Hence, the sum of the squares of all special elements of nums is nums[1] * nums[1] + nums[2] * nums[2] + nums[3] * nums[3] + nums[6] * nums[6] = 2 * 2 + 7 * 7 + 1 * 1 + 3 * 3 = 63. 
    

**Constraints:**

  * `1 <= nums.length == n <= 50`
  * `1 <= nums[i] <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2778_SumOfSquaresOfSpecialElements_Approach1.java`](./Solution2778_SumOfSquaresOfSpecialElements_Approach1.java)

```java
import java.util.*;

public class Solution2778_SumOfSquaresOfSpecialElements_Approach1 {

    public int sumOfSquares(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (n % (i + 1) == 0) {
                ans += nums[i] * nums[i];
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2778_SumOfSquaresOfSpecialElements_Approach2.java`](./Solution2778_SumOfSquaresOfSpecialElements_Approach2.java)

```java
import java.util.*;

public class Solution2778_SumOfSquaresOfSpecialElements_Approach2 {

    public int sumOfSquares(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for (int i = 1; i * i <= n; ++i) {
            if (n % i == 0) {
                ans += nums[i - 1] * nums[i - 1];
                if (i * i != n) {
                    ans += nums[n / i - 1] * nums[n / i - 1];
                }
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution2778_SumOfSquaresOfSpecialElements_Approach3.java`](./Solution2778_SumOfSquaresOfSpecialElements_Approach3.java)

#### 📝 Explanation

---

**Approach**

1. Get the array length `n` and initialize `ans = 0`.
2. Loop through each index `i` from `1` to `n`.
3. If `n % i == 0`, square `nums[i - 1]` and add it to `ans`.
4. Return `ans`.

---

_Explanation source: [original post](https://leetcode.com/problems/sum-of-squares-of-special-elements/solutions/8566405/)_

```java
import java.util.*;

public class Solution2778_SumOfSquaresOfSpecialElements_Approach3 {
    public int sumOfSquares(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                ans += nums[i - 1] * nums[i - 1];
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2778_SumOfSquaresOfSpecialElements_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2778_sum_of_squares_of_special_elements/java/Solution2778_SumOfSquaresOfSpecialElements_Approach1Test.java)
- [`Solution2778_SumOfSquaresOfSpecialElements_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2778_sum_of_squares_of_special_elements/java/Solution2778_SumOfSquaresOfSpecialElements_Approach2Test.java)
- [`Solution2778_SumOfSquaresOfSpecialElements_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2778_sum_of_squares_of_special_elements/java/Solution2778_SumOfSquaresOfSpecialElements_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
