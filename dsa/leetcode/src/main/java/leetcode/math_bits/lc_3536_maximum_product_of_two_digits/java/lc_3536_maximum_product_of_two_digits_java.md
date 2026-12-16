<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3536 — Maximum Product of Two Digits

### *Bit Manipulation & Math · Math, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3536** | 🟢 Easy | Math, Sorting | [`Solution3536_MaximumProductOfTwoDigits_Approach1.java`](./Solution3536_MaximumProductOfTwoDigits_Approach1.java) · [`Solution3536_MaximumProductOfTwoDigits_Approach2.java`](./Solution3536_MaximumProductOfTwoDigits_Approach2.java) · [`Solution3536_MaximumProductOfTwoDigits_Approach3.java`](./Solution3536_MaximumProductOfTwoDigits_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-product-of-two-digits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer `n`.

Return the **maximum** product of any two digits in `n`.

**Note:** You may use the **same** digit twice if it appears more than once in `n`.

**Example 1:**

**Input:** n = 31

**Output:** 3

**Explanation:**

  * The digits of `n` are `[3, 1]`.
  * The possible products of any two digits are: `3 * 1 = 3`.
  * The maximum product is 3.



**Example 2:**

**Input:** n = 22

**Output:** 4

**Explanation:**

  * The digits of `n` are `[2, 2]`.
  * The possible products of any two digits are: `2 * 2 = 4`.
  * The maximum product is 4.



**Example 3:**

**Input:** n = 124

**Output:** 8

**Explanation:**

  * The digits of `n` are `[1, 2, 4]`.
  * The possible products of any two digits are: `1 * 2 = 2`, `1 * 4 = 4`, `2 * 4 = 8`.
  * The maximum product is 8.



**Constraints:**

  * `10 <= n <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3536_MaximumProductOfTwoDigits_Approach1.java`](./Solution3536_MaximumProductOfTwoDigits_Approach1.java)

```java
import java.util.*;

public class Solution3536_MaximumProductOfTwoDigits_Approach1 {

    public int maxProduct(int n) {
        int first = 0,
            second = 0;
        while (n > 0) {
            int x = n % 10;
            if (x > first) {
                second = first;
                first = x;
            } else if (x > second) {
                second = x;
            }
            n /= 10;
        }
        return first * second;
    }
}
```

### 💡 Approach 2: Maximum Product of Two Digits | Bit Manipulation | Beats 100% — [`Solution3536_MaximumProductOfTwoDigits_Approach2.java`](./Solution3536_MaximumProductOfTwoDigits_Approach2.java)

#### 📝 Explanation

**Approach 1: Single-Pass Max Tracking**

We isolate the $digits$ while tracking the $two~largest$ values we find.
Then, we compute the $final~product$ using the top $two$ elements,

---

**Approach 2: Bit manipulation**

**Intuition**

We use a single $64-bit$ integer as a $frequency~table$ for the digits.

Each digit is assigned a $4-bit$ block, allowing us to store its frequency independently.

> Since a single digit frequency can be up to $9$, we need at least $4$ bits to store the data.

<div align=center>

</div>

---
**Digit Extraction**

For each extracted digit $d = n~\%~10$, we increase its counter by adding:

$$
\begin{aligned}
1 \ll (4\times d).
\end{aligned}
$$

---

**Example**

<div align=center>

</div>

---

**Maximum Product**

After extracting all digits, the highest set bit belongs to the largest digit that appears in the number.

We extract this digit using it's $bit~length$ or (bit_width),
<div align=center>

then dividing it with $4:$

</div>

---
We then remove one occurrence of that digit by subtracting $1 \ll (4\times d)$.
and repeat the same process to obtain the second largest digit.

<div align=center>

</div>

Finally, $return$ the product of these two digits.

$$
\begin{aligned}
ans &= max_1 \times max_2= 64
\end{aligned}
$$

---

**Alternatively, we can use a  2 "Hash Set" approach**

**Time Complexity:** $O(\log_{10} n)$
**Space Complexity:** $O(1)$

**⇧⇧ UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-two-digits/solutions/8418021/)_

```java
import java.util.*;

public class Solution3536_MaximumProductOfTwoDigits_Approach2 {
public:
    int maxProduct(int n) {
        int max1 = 0, max2 = 0;

        for (; n; n /= 10) {
            int d = n % 10;
            if (d >= max1) {
                max2 = max1;
                max1 = d;
            } else if (d > max2) 
                max2 = d;
        }

        return max1 * max2;
    }
};
```

### 💡 Approach 3:   4 Different Approaches✅ | Brute Force ➜ Heap ➜ Counting ➜ Optimal🔥 | Interview Friendly — [`Solution3536_MaximumProductOfTwoDigits_Approach3.java`](./Solution3536_MaximumProductOfTwoDigits_Approach3.java)

#### 📝 Explanation

**Approach 1: Find Two Largest Digits (Optimal)**

**Intuition**

To maximize the product, we only need the **two largest digits** in the number.

Instead of storing all digits or sorting them, we scan the digits once while maintaining the largest and second-largest digit seen so far.

Whenever a larger digit is found:

- Update the second largest.
- Update the largest.

Finally, return the product of these two digits.

**Approach**

1. Initialize `max1` and `max2` as `-1`.
2. Extract each digit using `% 10`.
3. If the current digit is greater than or equal to `max1`, update both maximum values.
4. Otherwise, if it is greater than `max2`, update `max2`.
5. Continue until all digits are processed.
6. Return `max1 * max2`.

**Complexity**

- **Time complexity:** `O(d)`

- **Space complexity:** `O(1)`

**Approach 2: Brute Force**

**Intuition**

Convert the number into a string so that each character represents one digit.

Now check every possible pair of digits, compute their product, and keep the maximum product obtained.

Although simple, this approach compares every pair of digits.

**Approach**

1. Convert the integer into a string.
2. Traverse every pair of digits using two nested loops.
3. Convert the characters into integers.
4. Compute their product.
5. Store the maximum product.
6. Return the maximum value.

**Complexity**

- **Time complexity:** `O(d²)`

- **Space complexity:** `O(d)`

**Approach 3: Priority Queue (Min Heap)**

**Intuition**

We only need the two largest digits.

A **min-heap of size 2** is enough to maintain these values.

Whenever the heap size exceeds 2, remove the smallest digit.

At the end, the heap contains exactly the two largest digits.

**Approach**

1. Create a min-heap.
2. Extract every digit from the number.
3. Insert each digit into the heap.
4. If the heap size becomes greater than 2, remove the smallest element.
5. Multiply the remaining two digits.

**Complexity**

- **Time complexity:** `O(d log 2)` = `O(d)`

- **Space complexity:** `O(1)`

**Approach 4: Frequency Array**

**Intuition**

Digits can only range from **0 to 9**.

Instead of comparing digits repeatedly, count the frequency of every digit.

Then traverse from **9 down to 0** to find the two largest available digits.

**Approach**

1. Create a frequency array of size 10.
2. Count the occurrence of every digit.
3. Traverse from 9 down to 0.
4. Pick the largest two digits.
5. Return their product.

**Complexity**

- **Time complexity:** `O(d + 10)` = `O(d)`

- **Space complexity:** `O(10)` = `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-two-digits/solutions/8418106/)_

```java
import java.util.*;

public class Solution3536_MaximumProductOfTwoDigits_Approach3 {
    public int maxProduct(int n) {
        int max1 = -1 , max2 = -1;
        while(n != 0){
            int rem = n % 10;
            if(max1 <= rem){
                max2 = max1;
                max1 = rem;
            }
            else if(max2 < rem){
                max2 = rem;
            }
            n /= 10;
        }
        return max1 * max2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3536_MaximumProductOfTwoDigits_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3536_maximum_product_of_two_digits/java/Solution3536_MaximumProductOfTwoDigits_Approach1Test.java)
- [`Solution3536_MaximumProductOfTwoDigits_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3536_maximum_product_of_two_digits/java/Solution3536_MaximumProductOfTwoDigits_Approach2Test.java)
- [`Solution3536_MaximumProductOfTwoDigits_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3536_maximum_product_of_two_digits/java/Solution3536_MaximumProductOfTwoDigits_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
