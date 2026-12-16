<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3513 — Number of Unique XOR Triplets I

### *Bit Manipulation & Math · Array, Math, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3513** | 🟡 Medium | Array, Math, Bit Manipulation | [`Solution3513_NumberOfUniqueXorTripletsI_Approach1.java`](./Solution3513_NumberOfUniqueXorTripletsI_Approach1.java) · [`Solution3513_NumberOfUniqueXorTripletsI_Approach2.java`](./Solution3513_NumberOfUniqueXorTripletsI_Approach2.java) · [`Solution3513_NumberOfUniqueXorTripletsI_Approach3.java`](./Solution3513_NumberOfUniqueXorTripletsI_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-unique-xor-triplets-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of length `n`, where `nums` is a **permutation** of the numbers in the range `[1, n]`.

A **XOR triplet** is defined as the XOR of three elements `nums[i] XOR nums[j] XOR nums[k]` where `i <= j <= k`.

Return the number of **unique** XOR triplet values from all possible triplets `(i, j, k)`.

**Example 1:**

**Input:** nums = [1,2]

**Output:** 2

**Explanation:**

The possible XOR triplet values are:

  * `(0, 0, 0) → 1 XOR 1 XOR 1 = 1`
  * `(0, 0, 1) → 1 XOR 1 XOR 2 = 2`
  * `(0, 1, 1) → 1 XOR 2 XOR 2 = 1`
  * `(1, 1, 1) → 2 XOR 2 XOR 2 = 2`



The unique XOR values are `{1, 2}`, so the output is 2.

**Example 2:**

**Input:** nums = [3,1,2]

**Output:** 4

**Explanation:**

The possible XOR triplet values include:

  * `(0, 0, 0) → 3 XOR 3 XOR 3 = 3`
  * `(0, 0, 1) → 3 XOR 3 XOR 1 = 1`
  * `(0, 0, 2) → 3 XOR 3 XOR 2 = 2`
  * `(0, 1, 2) → 3 XOR 1 XOR 2 = 0`



The unique XOR values are `{0, 1, 2, 3}`, so the output is 4.

**Constraints:**

  * `1 <= n == nums.length <= 10^5`
  * `1 <= nums[i] <= n`
  * `nums` is a permutation of integers from `1` to `n`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3513_NumberOfUniqueXorTripletsI_Approach1.java`](./Solution3513_NumberOfUniqueXorTripletsI_Approach1.java)

```java
import java.util.*;

public class Solution3513_NumberOfUniqueXorTripletsI_Approach1 {

    public int uniqueXorTriplets(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }
        int ans = 1;
        while (ans <= n) {
            ans <<= 1;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Number of Unique XOR Triplets || Bit width || Bit Smearing || Branchless || Beats 100% — [`Solution3513_NumberOfUniqueXorTripletsI_Approach2.java`](./Solution3513_NumberOfUniqueXorTripletsI_Approach2.java)

#### 📝 Explanation

Any set of $XOR~triplets$ produces a $binary~value$.

We only need to determine how many $unique$ binary values are possible.

Since $nums$ is a permutation of integers from $1$ to $n$:
- It contains every integer from $1$ to $n$ exactly once, where $n$ is the largest possible value.
- Thus, all elements in $nums$ are bounded by $n$, and the values can be represented using at most $k$ bits, (where $k$ is the bit width of $n$).

<div align=center>

</div>

---

If every number from $1$ to $n$ uses at most $k$ bits, then their $cumulative~XOR$ also uses at most $k$ bits.

Thus, every $XOR~triplet$ value is a $k$-bit number, ranging from $0$ up to $2^{k}-1$.

---

Therefore, the number of unique $XOR$ triplet values is:

$$
\begin{aligned}
total = 2^k
\end{aligned}
$$

The only exception is when $n < 3$, since there are not enough elements to choose $three$ distinct values.

In this case, the $result$ is simply $n$.

---

**Using Built-in Libraries**

---
**Using Bit Smearing**

We can generate the required $mask$ of $1$'s without calculating the exact $bit~length$ by physically copying the most significant $1$ to all lower bit positions.

- By initializing a mask to $n$ and applying a sequence of bitwise right shifts and $\text{OR}$ assignments, we exponentially duplicate the existing $1$'s.

- Shifting the mask rightward by $1, 2, 4, 8$, and $16$ ensures that every bit below the leading $1$ is systematically filled and becomes $1$.

Finally adding $1$ converts the mask of all ones $$2^k - 1$$ into the next exact power of two $2^k$, which represents the total count of $unique~XOR$ values.

---

**Time Complexity:** $O(1)$
**Space Complexity:** $O(1)$

**⇧⇧ UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/number-of-unique-xor-triplets-i/solutions/8414044/)_

```java
import java.util.*;

public class Solution3513_NumberOfUniqueXorTripletsI_Approach2 {
    public int uniqueXorTriplets(int[] nums) {
        int n = nums.length;
        
        return 1 << (32 - Integer.numberOfLeadingZeros(n) - 3 / (n + 1));
    }
}
```

### 💡 Approach 3: ✅100% Observation ✨| O(n) | Simple Idea That Solves the Entire Problem — [`Solution3513_NumberOfUniqueXorTripletsI_Approach3.java`](./Solution3513_NumberOfUniqueXorTripletsI_Approach3.java)

#### 📝 Explanation

**Intuition**

At first glance, this looks like a brute-force problem since there are `O(n³)` possible triplets. But the constraints (`n ≤ 10⁵`) make that impossible.

The trick is to stop thinking about **triplets** and instead think about **what XOR values are possible**.

**Key Observations**

**1. Every element is already part of the answer.**

Choosing the same element three times gives the element itself.

So all `n` numbers are guaranteed to appear.

---

**2. If `n >= 3`, we can also obtain `0`.**

For example,

More generally, once the permutation has at least three elements, `0` is always achievable.

---

**3. XOR never creates a new higher bit.**

Suppose the highest set bit among all numbers is at position `k`.

No number contains a bit beyond `k`, so XORing any three numbers can never produce a bit higher than `k`.

Therefore, every possible answer lies within the bitmask formed by OR-ing all elements.

---

**4. Let**

`mask` contains every bit that ever appears in the array.

For `n >= 3`, every value from

is achievable as the XOR of some triplet.

Hence, the number of distinct XOR values is simply

because the range contains exactly `mask + 1` integers.

---

**Approach**

- If `n <= 2`, the only distinct XOR values are the numbers themselves, so return `n`.
- Otherwise:
    - Compute the bitwise OR of every element.
    - Return `OR + 1`.

---

**Why does `mask + 1` work?**

The bitwise OR tells us exactly which bit positions can ever become `1`.

Since XOR cannot generate bits outside this mask, every answer must belong to the range:

For permutations with at least three elements, every value in this range is attainable.

Therefore,

---

**Complexity**

- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(1)`

---

**Example**

**Input**

Bitwise OR:

Binary representation:

So,

The distinct XOR values are:

which are exactly all values in the range:

Hence, the answer is:

---

_Explanation source: [original post](https://leetcode.com/problems/number-of-unique-xor-triplets-i/solutions/8414031/)_

```java
import java.util.*;

public class Solution3513_NumberOfUniqueXorTripletsI_Approach3 {
    public int uniqueXorTriplets(int[] nums) {
        int n = nums.length;

        if (n <= 2) return n;

        int mask = 0;
        for (int num : nums) {
            mask |= num;
        }

        return mask + 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3513_NumberOfUniqueXorTripletsI_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3513_number_of_unique_xor_triplets_i/java/Solution3513_NumberOfUniqueXorTripletsI_Approach1Test.java)
- [`Solution3513_NumberOfUniqueXorTripletsI_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3513_number_of_unique_xor_triplets_i/java/Solution3513_NumberOfUniqueXorTripletsI_Approach2Test.java)
- [`Solution3513_NumberOfUniqueXorTripletsI_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3513_number_of_unique_xor_triplets_i/java/Solution3513_NumberOfUniqueXorTripletsI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
