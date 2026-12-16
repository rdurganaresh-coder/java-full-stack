<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3289 — The Two Sneaky Numbers of Digitville

### *Bit Manipulation & Math · Array, Hash Table, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3289** | 🟢 Easy | Array, Hash Table, Math | [`Solution3289_TheTwoSneakyNumbersOfDigitville_Approach1.java`](./Solution3289_TheTwoSneakyNumbersOfDigitville_Approach1.java) · [`Solution3289_TheTwoSneakyNumbersOfDigitville_Approach2.java`](./Solution3289_TheTwoSneakyNumbersOfDigitville_Approach2.java) · [`Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3.java`](./Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3.java) | [Open Problem](https://leetcode.com/problems/the-two-sneaky-numbers-of-digitville/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In the town of Digitville, there was a list of numbers called `nums` containing integers from `0` to `n - 1`. Each number was supposed to appear **exactly once** in the list, however, **two** mischievous numbers sneaked in an _additional time_ , making the list longer than usual.

As the town detective, your task is to find these two sneaky numbers. Return an array of size **two** containing the two numbers (in _any order_), so peace can return to Digitville.

**Example 1:**

**Input:** nums = [0,1,1,0]

**Output:** [0,1]

**Explanation:**

The numbers 0 and 1 each appear twice in the array.

**Example 2:**

**Input:** nums = [0,3,2,1,3,2]

**Output:** [2,3]

**Explanation:**

The numbers 2 and 3 each appear twice in the array.

**Example 3:**

**Input:** nums = [7,1,5,4,3,4,6,0,9,5,8,2]

**Output:** [4,5]

**Explanation:**

The numbers 4 and 5 each appear twice in the array.

**Constraints:**

  * `2 <= n <= 100`
  * `nums.length == n + 2`
  * `0 <= nums[i] < n`
  * The input is generated such that `nums` contains **exactly** two repeated elements.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3289_TheTwoSneakyNumbersOfDigitville_Approach1.java`](./Solution3289_TheTwoSneakyNumbersOfDigitville_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

In this method, we only need to know that any number $\text{XOR}ed$ with itself becomes zero.

For example, regardless of the order of elements, if an array contains duplicates, $\text{XOR}ing$ all elements together cancels out the numbers appearing twice:
$$
\begin{aligned}
[1, 1, 2, 3, 2, 3] \implies 1 \oplus 1 \oplus 2 \oplus 3 \oplus 2 \oplus 3 = 0
\end{aligned}
$$

Here every duplicated number cancels itself, leaving zero.

---

Now our case is slightly different: We want to find the two sneaky numbers among otherwise distinct elements.

To cancel out the distinct numbers, we can $\text{XOR}$ the array elements with their corresponding $\text{INDEX}$.

This way, all numbers that appear exactly once cancel out, leaving only the $\text{XOR}$ of the two duplicates.

---

Using these facts, we can now find the two sneaky numbers efficiently.

Consider the base case where there are no sneaky numbers:

<div align = center>

</div>

Since order doesn't matter, we presorted the elements and use ($1-$index) for SIMPLICITY:

In this case, the total $XOR$ is zero, as expected.

---

Now, let’s introduce two duplicate values without adding extra indices:

<div align = center>

</div>

If we duplicate $2$ and $5$, the resulting $XOR$ is $7$, which is exactly $2⊕5$

---

Therefore, by $\text{XOR}ing$ all elements with their corresponding indices, the distinct numbers cancel out, leaving only $a \oplus b = 7$.

This gives us the $\text{XOR}$ of the two sneaky numbers, from which we can isolate each one.

---

**ISOLATE a and b**

Now, assuming we don't know the sneaky numbers yet, how can we isolate $a$ and $b$?

It might seem like we are stuck at first, because we only know $a \oplus b$.

But the insight is that **any bit where (a) and (b) differ must be set in $a \oplus b$**.

Any differing bit can work. But we can use the **least significant** (rightmost) **set bit**, because there is an elegant and convenient formula to find it:

$$
\begin{aligned}
\text{diffBit} = \text{XOR}~\text{\&} \text{~-XOR}
\end{aligned}
$$

This bit tells us that one sneaky number has this bit set and the other does not, which allows us to partition the numbers into two groups to isolate $a$ and $b$.

---

In our case $\text{diffBit} = \text{7}~\text{\&} \text{~-7}$:

$$
\begin{aligned}
00000000~00000000~00000000~00000111 = 1

\end{aligned}
$$

Hence, the diffBit is $1$, which is also conveniently least significant bit (last bit).

Finally we can finally isolate the two sneaky numbers, by $XORing$ each correspoding group where they differ by the LSB.

</div>

<div align = center>

</div>

---

Time Complexity : $O(n)$
Space Complexity : $O(1)$

---

_Explanation source: [original post](https://leetcode.com/problems/the-two-sneaky-numbers-of-digitville/solutions/7314614/)_

```java
import java.util.*;

public class Solution3289_TheTwoSneakyNumbersOfDigitville_Approach1 {

    public int[] getSneakyNumbers(int[] nums) {
        List<Integer> res = new ArrayList<>();
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums) {
            int c = count.getOrDefault(x, 0) + 1;
            count.put(x, c);
            if (c == 2) {
                res.add(x);
            }
        }
        return res.stream().mapToInt(Integer::intValue).toArray();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3289_TheTwoSneakyNumbersOfDigitville_Approach2.java`](./Solution3289_TheTwoSneakyNumbersOfDigitville_Approach2.java)

```java
import java.util.*;

public class Solution3289_TheTwoSneakyNumbersOfDigitville_Approach2 {

    public int[] getSneakyNumbers(int[] nums) {
        int n = nums.length - 2;
        int y = 0;
        for (int x : nums) {
            y ^= x;
        }
        for (int i = 0; i < n; i++) {
            y ^= i;
        }
        int lowBit = y & -y;
        int x1 = 0;
        int x2 = 0;
        for (int x : nums) {
            if ((x & lowBit) != 0) {
                x1 ^= x;
            } else {
                x2 ^= x;
            }
        }
        for (int i = 0; i < n; i++) {
            if ((i & lowBit) != 0) {
                x1 ^= i;
            } else {
                x2 ^= i;
            }
        }
        return new int[] { x1, x2 };
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3.java`](./Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3.java)

```java
import java.util.*;

public class Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3 {

    public int[] getSneakyNumbers(int[] nums) {
        int n = nums.length - 2;
        double sum = 0;
        double squaredSum = 0;
        for (int x : nums) {
            sum += x;
            squaredSum += x * x;
        }
        double sum2 = sum - (n * (n - 1)) / 2.0;
        double squaredSum2 = squaredSum - (n * (n - 1) * (2 * n - 1)) / 6.0;
        int x1 = (int) ((sum2 - Math.sqrt(2 * squaredSum2 - sum2 * sum2)) / 2);
        int x2 = (int) ((sum2 + Math.sqrt(2 * squaredSum2 - sum2 * sum2)) / 2);
        return new int[] { x1, x2 };
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3289_TheTwoSneakyNumbersOfDigitville_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3289_the_two_sneaky_numbers_of_digitville/java/Solution3289_TheTwoSneakyNumbersOfDigitville_Approach1Test.java)
- [`Solution3289_TheTwoSneakyNumbersOfDigitville_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3289_the_two_sneaky_numbers_of_digitville/java/Solution3289_TheTwoSneakyNumbersOfDigitville_Approach2Test.java)
- [`Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3289_the_two_sneaky_numbers_of_digitville/java/Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
