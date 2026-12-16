<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2364 — Count Number of Bad Pairs

### *Bit Manipulation & Math · Array, Hash Table, Math, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2364** | 🟡 Medium | Array, Hash Table, Math, Counting | [`Solution2364_CountNumberOfBadPairs_Approach1.java`](./Solution2364_CountNumberOfBadPairs_Approach1.java) · [`Solution2364_CountNumberOfBadPairs_Approach2.java`](./Solution2364_CountNumberOfBadPairs_Approach2.java) · [`Solution2364_CountNumberOfBadPairs_Approach3.java`](./Solution2364_CountNumberOfBadPairs_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-number-of-bad-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. A pair of indices `(i, j)` is a **bad pair** if `i < j` and `j - i != nums[j] - nums[i]`.

Return _the total number of**bad pairs** in _`nums`.

**Example 1:**
    
    
    **Input:** nums = [4,1,3,3]
    **Output:** 5
    **Explanation:** The pair (0, 1) is a bad pair since 1 - 0 != 1 - 4.
    The pair (0, 2) is a bad pair since 2 - 0 != 3 - 4, 2 != -1.
    The pair (0, 3) is a bad pair since 3 - 0 != 3 - 4, 3 != -1.
    The pair (1, 2) is a bad pair since 2 - 1 != 3 - 1, 1 != 2.
    The pair (2, 3) is a bad pair since 3 - 2 != 3 - 3, 1 != 0.
    There are a total of 5 bad pairs, so we return 5.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** 0
    **Explanation:** There are no bad pairs.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2364_CountNumberOfBadPairs_Approach1.java`](./Solution2364_CountNumberOfBadPairs_Approach1.java)

```java
import java.util.*;

public class Solution2364_CountNumberOfBadPairs_Approach1 {

    public long countBadPairs(int[] nums) {
        long badPairs = 0;
        Map<Integer, Integer> diffCount = new HashMap<>();

        for (int pos = 0; pos < nums.length; pos++) {
            int diff = pos - nums[pos];

            // Count of previous positions with same difference
            int goodPairsCount = diffCount.getOrDefault(diff, 0);

            // Total possible pairs minus good pairs = bad pairs
            badPairs += pos - goodPairsCount;

            // Update count of positions with this difference
            diffCount.put(diff, goodPairsCount + 1);
        }

        return badPairs;
    }
}
```

### 💡 Approach 2: 🚀 Beats 100% | 🔥 HashMap + Math Approach 💡| Easiest Solution Ever | Algorithm Explained   — [`Solution2364_CountNumberOfBadPairs_Approach2.java`](./Solution2364_CountNumberOfBadPairs_Approach2.java)

#### 📝 Explanation

**Youtube**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

We are given an array and need to count **bad pairs**. A pair $$(i, j) $$is bad if:

$$j−i $$ !=$$ nums[j]−nums[i]$$

This can be rewritten as:

$$nums[j]−j $$!=$$ nums[i]−i
$$

So, we just need to track how many times each nums[i] - i value appears and use it to count **good pairs**.

---

**📝 Game Plan**

1️⃣ **Total Pairs Formula**
   - The total number of pairs in an array of size \( n \) is:
    (n(n-1))/2

2️⃣ **Counting Good Pairs Efficiently**
   - Use a **hash map** to track the frequency of \( nums[i] - i \).
   - Each time we see the same value again, it forms a **good pair**.

3️⃣ **Subtract Good Pairs from Total Pairs**
   - This gives us the **bad pairs** count.

---

**🚀 Code Implementations**

**🟢 Java Solution**

---

**🔵 Python 3 Solution**

---

**🟣 C++ Solution**

---

---

**📊 Complexity Analysis**

- **Time Complexity:** **O(n)** → One pass through the array.
- **Space Complexity:** **O(n)** → Hash map stores differences.

---

**💡 Why This Works Like Magic?**

✔️ **Avoids brute force**
✔️ **Uses a single loop, making it super fast**
✔️ **No sorting or nested loops**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-bad-pairs/solutions/6395666/)_

```java
import java.util.*;

public class Solution2364_CountNumberOfBadPairs_Approach2 {
    public long countBadPairs(int[] nums) {
        Map<Integer, Integer> bag = new HashMap<>();
        long count = 0;
        for (int i = 0; i < nums.length; i++) {
            count += -1 + bag.merge(nums[i] - i, 1, Integer::sum);
        }
        int len = nums.length;
        return 1L * len * (len - 1) / 2 - count;
    }
}
```

### 💡 Approach 3: Mathematical Explanation | Example Walkthrough | BEATS 100% — [`Solution2364_CountNumberOfBadPairs_Approach3.java`](./Solution2364_CountNumberOfBadPairs_Approach3.java)

#### 📝 Explanation

**Mathematical Explanation**

Let the input array be

We need to count the number of **bad pairs** `(i, j)` with `i < j` that do **not** satisfy:

Rearrange the equation:

Define:

A pair `(i, j)` is considered **good** if and only if `d_i == d_j`.

The **total number of pairs** in an array of size `n` is:

For a unique value `d` with frequency `k`, the number of **good pairs** in that group is:

Thus, the number of **bad pairs** is:

Alternatively, as we iterate through the array, we can use a frequency map for `d_i` and subtract the number of good pairs on the fly.

---

**Detailed Example**

Consider the array:

Compute `d_i = nums[i] - i` for each index:

| Index `i` | Value `nums[i]` | Calculation         | `d_i = nums[i] - i` |
|-----------|-----------------|---------------------|---------------------|
| 0         | 1               | `1 - 0 = 1`         | 1                   |
| 1         | 3               | `3 - 1 = 2`         | 2                   |
| 2         | 2               | `2 - 2 = 0`         | 0                   |
| 3         | 4               | `4 - 3 = 1`         | 1                   |
| 4         | 5               | `5 - 4 = 1`         | 1                   |

The frequency of each `d` is:
- `d = 1`: 3 times
- `d = 2`: 1 time
- `d = 0`: 1 time

Total pairs in an array of 5 elements:

Good pairs contributed by `d = 1`:

For `d = 2` and `d = 0`, only one occurrence exists, so no pairs are formed.

Thus, the number of bad pairs is:

---

**Code Solutions**

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-bad-pairs/solutions/6395796/)_

```java
import java.util.*;

import java.util.HashMap;
import java.util.Map;
public class Solution2364_CountNumberOfBadPairs_Approach3 {
    public long countBadPairs(int[] nums) {
        int n = nums.length;
        long totalPairs = (long)n * (n - 1) / 2;
        Map<Integer, Long> diffCount = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int diff = nums[i] - i;
            totalPairs -= diffCount.getOrDefault(diff, 0L);
            diffCount.put(diff, diffCount.getOrDefault(diff, 0L) + 1);
        }
        return totalPairs;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2364_CountNumberOfBadPairs_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2364_count_number_of_bad_pairs/java/Solution2364_CountNumberOfBadPairs_Approach1Test.java)
- [`Solution2364_CountNumberOfBadPairs_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2364_count_number_of_bad_pairs/java/Solution2364_CountNumberOfBadPairs_Approach2Test.java)
- [`Solution2364_CountNumberOfBadPairs_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2364_count_number_of_bad_pairs/java/Solution2364_CountNumberOfBadPairs_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
