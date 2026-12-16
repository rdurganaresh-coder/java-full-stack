<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3411 — Maximum Subarray With Equal Products

### *Sliding Window & Two Pointers · Array, Math, Sliding Window, Enumeration, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3411** | 🟢 Easy | Array, Math, Sliding Window, Enumeration, Number Theory | [`Solution3411_MaximumSubarrayWithEqualProducts_Approach1.java`](./Solution3411_MaximumSubarrayWithEqualProducts_Approach1.java) · [`Solution3411_MaximumSubarrayWithEqualProducts_Approach2.java`](./Solution3411_MaximumSubarrayWithEqualProducts_Approach2.java) · [`Solution3411_MaximumSubarrayWithEqualProducts_Approach3.java`](./Solution3411_MaximumSubarrayWithEqualProducts_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-subarray-with-equal-products/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of **positive** integers `nums`.

An array `arr` is called **product equivalent** if `prod(arr) == lcm(arr) * gcd(arr)`, where:

  * `prod(arr)` is the product of all elements of `arr`.
  * `gcd(arr)` is the GCD of all elements of `arr`.
  * `lcm(arr)` is the LCM of all elements of `arr`.



Return the length of the **longest** **product equivalent** subarray of `nums`.

**Example 1:**

**Input:** nums = [1,2,1,2,1,1,1]

**Output:** 5

**Explanation:**

The longest product equivalent subarray is `[1, 2, 1, 1, 1]`, where `prod([1, 2, 1, 1, 1]) = 2`, `gcd([1, 2, 1, 1, 1]) = 1`, and `lcm([1, 2, 1, 1, 1]) = 2`.

**Example 2:**

**Input:** nums = [2,3,4,5,6]

**Output:** 3

**Explanation:**

The longest product equivalent subarray is `[3, 4, 5].`

**Example 3:**

**Input:** nums = [1,2,3,1,4,5,1]

**Output:** 5

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i] <= 10`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3411_MaximumSubarrayWithEqualProducts_Approach1.java`](./Solution3411_MaximumSubarrayWithEqualProducts_Approach1.java)

```java
import java.util.*;

public class Solution3411_MaximumSubarrayWithEqualProducts_Approach1 {

    public int maxLength(int[] nums) {
        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            long prodVal = nums[i];
            long gcdVal = nums[i];
            long lcmVal = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                prodVal = prodVal * nums[j];
                gcdVal = gcd(gcdVal, nums[j]);
                lcmVal = (lcmVal * nums[j]) / gcd(lcmVal, nums[j]);
                if (prodVal > gcdVal * lcmVal) {
                    break;
                }
                if (prodVal == gcdVal * lcmVal) {
                    res = Math.max(res, j - i + 1);
                }
            }
        }
        return res;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3411_MaximumSubarrayWithEqualProducts_Approach2.java`](./Solution3411_MaximumSubarrayWithEqualProducts_Approach2.java)

```java
import java.util.*;

public class Solution3411_MaximumSubarrayWithEqualProducts_Approach2 {

    public int maxLength(int[] nums) {
        int res = 2;
        int prodVal = 1;
        int n = nums.length;
        int start = 0,
            end = 0;

        while (end < n) {
            while (gcd(prodVal, nums[end]) > 1) {
                prodVal /= nums[start];
                start++;
            }
            prodVal *= nums[end];
            res = Math.max(res, end - start + 1);
            end++;
        }
        return res;
    }

    private int gcd(int num1, int num2) {
        while (num2 != 0) {
            int temp = num1;
            num1 = num2;
            num2 = temp % num2;
        }
        return num1;
    }
}
```

### 💡 Approach 3: ✅ Two Can Share a Prime, Three Can't | Proof | One Pass | O(nlogv) — [`Solution3411_MaximumSubarrayWithEqualProducts_Approach3.java`](./Solution3411_MaximumSubarrayWithEqualProducts_Approach3.java)

#### 📝 Explanation

**Intuition**

We need the longest subarray whose product equals . Try a few:

**Two numbers always work. Three or more work exactly when no two of them share a factor.**

**Why: One Prime at a Time**

Look only at the s inside each number, like  and :

The product gets every . The lcm gets only the largest group and the gcd only the smallest, so  gets two groups.

**Two numbers.**
Two groups are all there is, so the two sides always match.

**Three or more.**
The other groups are lost, so they must be empty. The smallest group can't be bigger than them, so it's empty too, and only one number has any s.

The same holds for every prime. Formal proof is at the end.

**Approach: Window Without Shared Factors**

**Start from 2.**
Any two neighbours work, so the answer is at least .

**The product knows every factor in the window.**
A new number  shares a factor with some number in the window exactly when it shares one with their product. While it does, drop numbers from the left:

**Then x joins, and we measure the window.**

**The product stays small.**
Numbers up to  that share no factors multiply to at most .

**Complexity**

$$O(nlogv)$$ Time and $$O(1)$$ Space

**Proof**

Take a prime $$p$$ and let $$e_1 \le e_2 \le \dots \le e_k$$ be its exponents in the $$k$$ numbers, in sorted order. The exponent of $$p$$ is $$e_1 + \dots + e_k$$ in the product, $$e_1$$ in the gcd and $$e_k$$ in the lcm. So the product equals  exactly when, for every prime,

$$e_1 + e_2 + \dots + e_k = e_1 + e_k$$

For $$k = 2$$ both sides are $$e_1 + e_2$$, so it always holds.
For $$k \ge 3$$ it says $$e_2 = \dots = e_{k-1} = 0$$, and then $$e_1 = 0$$ as well, because $$e_1 \le e_2$$. So $$p$$ divides at most one of the numbers. Conversely, if $$p$$ divides at most one number, then $$e_1 = \dots = e_{k-1} = 0$$ and both sides are $$e_k$$.
This holds for every prime exactly when no two numbers share a factor.

_Explanation source: [original post](https://leetcode.com/problems/maximum-subarray-with-equal-products/solutions/8622781/)_

```java
import java.util.*;

public class Solution3411_MaximumSubarrayWithEqualProducts_Approach3 {
    public int maxLength(int[] nums) {
        int best = 2, left = 0, product = 1;
        for (int right = 0; right < nums.length; right++) {
            int x = nums[right];
            while (gcd(product, x) > 1)
                product /= nums[left++];
            product *= x;
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3411_MaximumSubarrayWithEqualProducts_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3411_maximum_subarray_with_equal_products/java/Solution3411_MaximumSubarrayWithEqualProducts_Approach1Test.java)
- [`Solution3411_MaximumSubarrayWithEqualProducts_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3411_maximum_subarray_with_equal_products/java/Solution3411_MaximumSubarrayWithEqualProducts_Approach2Test.java)
- [`Solution3411_MaximumSubarrayWithEqualProducts_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3411_maximum_subarray_with_equal_products/java/Solution3411_MaximumSubarrayWithEqualProducts_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
