<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #898 — Bitwise ORs of Subarrays

### *Dynamic Programming · Array, Dynamic Programming, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#898** | 🟡 Medium | Array, Dynamic Programming, Bit Manipulation | [`Solution0898_BitwiseOrsOfSubarrays_Approach1.java`](./Solution0898_BitwiseOrsOfSubarrays_Approach1.java) · [`Solution0898_BitwiseOrsOfSubarrays_Approach2.java`](./Solution0898_BitwiseOrsOfSubarrays_Approach2.java) · [`Solution0898_BitwiseOrsOfSubarrays_Approach3.java`](./Solution0898_BitwiseOrsOfSubarrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/bitwise-ors-of-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `arr`, return _the number of distinct bitwise ORs of all the non-empty subarrays of_ `arr`.

The bitwise OR of a subarray is the bitwise OR of each integer in the subarray. The bitwise OR of a subarray of one integer is that integer.

A **subarray** is a contiguous non-empty sequence of elements within an array.

**Example 1:**
    
    
    **Input:** arr = [0]
    **Output:** 1
    **Explanation:** There is only one possible result: 0.
    

**Example 2:**
    
    
    **Input:** arr = [1,1,2]
    **Output:** 3
    **Explanation:** The possible subarrays are [1], [1], [2], [1, 1], [1, 2], [1, 1, 2].
    These yield the results 1, 1, 2, 1, 3, 3.
    There are 3 unique values, so the answer is 3.
    

**Example 3:**
    
    
    **Input:** arr = [1,2,4]
    **Output:** 6
    **Explanation:** The possible results are 1, 2, 3, 4, 6, and 7.
    

**Constraints:**

  * `1 <= arr.length <= 5 * 10^4`
  * `0 <= arr[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Bitwise ORs of Subarrays [Python/C++/Java] — [`Solution0898_BitwiseOrsOfSubarrays_Approach1.java`](./Solution0898_BitwiseOrsOfSubarrays_Approach1.java)

#### 📝 Explanation

**Bitwise ORs of Subarrays [Python/C++/Java]**

**Intuition**

Let's figure out the core idea behind the efficient solution.

**Why is the simple approach too slow?**

First, you might think of just finding every single subarray, calculating its bitwise OR, and counting the unique results.

* Finding all subarrays is slow (`O(N^2)`).
* Calculating the OR for each can also be slow.

This brute-force method works for small arrays, but it will time out on larger ones. We need a smarter way!

---

**Finding a Clever Pattern**

Let's look at how bitwise OR works. Notice a neat pattern:

The OR of `[a, b, c]` is just `(the OR of [a, b]) | c`.

This means we can build our results as we step through the array. The results for subarrays ending at the current element are directly related to the results from the previous element. This hints at a step-by-step, dynamic programming approach.

---

**The "Aha!" Moment: The Magic of a Small Set ✨**

Here’s the real trick. Let's consider all subarrays that end at a specific position, say `arr[i]`. How many *unique* OR values can they possibly create?

You might think it's a lot, but it's surprisingly few! Why?

1.  **Bitwise OR is Monotonic:** When you OR a number with another, the result can only have the same bits set, or more bits set. It never loses a `1`.
    `a | b >= a`

2.  **Think of it like a light switch panel** with 32 switches. Once a switch is flipped ON, it stays ON. To get a *new* OR value, you must flip a switch that was previously OFF.

Since our numbers have at most 32 bits, you can only introduce a new "ON" switch about **32 times**. This means the set of unique OR values for all subarrays ending at *any single position* is tiny (at most ~32).

---

**Our Final Game Plan**

So, we can design an efficient algorithm:

1.  We'll iterate through the array, element by element.
2.  At each element `x`, we'll maintain a small set, `current_ors`, which holds all the unique OR values of subarrays ending at `x`.
3.  This set is easily calculated from the results of the previous element.
4.  We'll collect all the unique values we generate at each step into one big master set.
5.  The final answer is simply the size of this master set!

---

**Approach**

We can formalize the intuition into a clear algorithm:

1.  Initialize **`result_ors`**, a master set that will store all distinct bitwise ORs found across all subarrays.
2.  Initialize **`current_ors`**, a set that will store the distinct OR values of all subarrays ending at the *previous* index (`i-1`). Initially, it's empty.
3.  Iterate through each element `x` in the input array `arr`:
    a. Create a new temporary set, **`next_ors`**, to store the ORs of subarrays ending at the current element `x`.
    b. The OR of a subarray of just `[x]` is `x` itself. So, add `x` to `next_ors`.
    c. For each previous OR value `y` in `current_ors`, calculate the new OR value `x | y`. This represents extending all subarrays that ended at the previous element with the current element `x`. Add this new value to `next_ors`.
    d. Now, `next_ors` contains all possible ORs for subarrays ending at the current position. Add all of these values to our global `result_ors` set.
    e. For the next iteration, the `next_ors` becomes the `current_ors`. So, update `current_ors = next_ors`.
4.  After iterating through the entire array, the size of `result_ors` is the answer.

---

**Visual Explanation (A Clearer Walkthrough)**

Let's trace the algorithm with the input `arr = [1, 2, 4]`.

We need two main sets:
* `result_ors`: Our master set that collects all unique ORs we find.
* `current_ors`: A temporary set holding the ORs of subarrays ending at the *previous* element.

**Initial State:**
* `result_ors = {}`
* `current_ors = {}`

---

Here's a step-by-step breakdown in a table format:

| Element | `current_ors` (start of step) | `next_ors` (initial) | Calculations (`x` OR `y`) | `next_ors` (after calculations) | `result_ors` (updated) | `current_ors` (end of step) |
| :------------- | :---------------------------- | :------------------- | :-------------------------- | :-------------------------------- | :----------------------- | :-------------------------- |
| **`arr[0] = 1`** | `{}`                          | `{1}`                | (No `y` in `current_ors`)   | `{1}`                             | `{1}`                    | `{1}`                       |
| **`arr[1] = 2`** | `{1}`                         | `{2}`                | `2 OR 1 = 3`                | `{2, 3}`                          | `{1, 2, 3}`              | `{2, 3}`                    |
| **`arr[2] = 4`** | `{2, 3}`                      | `{4}`                | `4 OR 2 = 6`<br>`4 OR 3 = 7` | `{4, 6, 7}`                       | `{1, 2, 3, 4, 6, 7}`     | `{4, 6, 7}`                 |

---

**Final Result**

After iterating through the whole array, our final set is:
**`result_ors = {1, 2, 3, 4, 6, 7}`**

The number of distinct ORs is the size of this set, which is **6**.

---
**Complexity Analysis**

* **Time Complexity: `O(N * B)`**
    * We iterate through the array of size `N` once.
    * In each iteration, we compute `next_ors`. The size of `current_ors` is bounded by `B`, the number of bits in an integer (e.g., 32). This is because a new value is added to the set only if a new bit is set, which can happen at most `B` times.
    * Therefore, the inner loop (iterating over `current_ors`) runs at most `B` times.
    * This gives a total time complexity of `O(N * B)`.

* **Space Complexity: `O(N * B)`**
    * `current_ors` and `next_ors` require `O(B)` space.
    * The `result_ors` set stores all unique OR values. In the worst case, each of the `N` steps could introduce up to `B` new values. So, the size of `result_ors` can be at most `O(N * B)`. This gives us the overall space complexity.

---

_Explanation source: [original post](https://leetcode.com/problems/bitwise-ors-of-subarrays/solutions/7026280/)_

```java
import java.util.*;

import java.util.HashSet;
import java.util.Set;

public class Solution0898_BitwiseOrsOfSubarrays_Approach1 {
    public int subarrayBitwiseORs(int[] arr) {
        // This set will store all unique OR values found across all subarrays.
        Set<Integer> resultOrs = new HashSet<>();
        
        // This set stores the distinct ORs of all subarrays ending at the previous position.
        Set<Integer> currentOrs = new HashSet<>();

        for (int x : arr) {
            // `nextOrs` will store the ORs of subarrays ending at the current element `x`.
            Set<Integer> nextOrs = new HashSet<>();
            
            // The subarray of just the element x gives an OR of x.
            nextOrs.add(x);

            // Compute new ORs by extending previous subarrays with the current element x.
            for (int y : currentOrs) {
                nextOrs.add(x | y);
            }

            // Add all newly found ORs to the main result set.
            resultOrs.addAll(nextOrs);
            
            // For the next iteration, the current results become the previous results.
            currentOrs = nextOrs;
        }

        return resultOrs.size();
    }
}
```

### 💡 Approach 2: 🔥100% Runtime Beat | Optimal Bitwise ORs of Subarray🧩 |🚀Fastest Set-Based OR Trick! | Intuition💡 — [`Solution0898_BitwiseOrsOfSubarrays_Approach2.java`](./Solution0898_BitwiseOrsOfSubarrays_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

We want to find all **distinct bitwise ORs** from all non-empty subarrays.
Since OR is monotonic (i.e., once a bit is set, it stays set), we can avoid recomputing every subarray and instead build on previous OR results efficiently.

**Approach**

<!-- Describe your approach to solving the problem. -->

We iterate through the array while keeping track of all OR results that can end at the current index.

Let:
- `cur` be the set of all OR results ending at the current element.
- `res` be the set of all distinct OR values across the array.

For each number:
1. Start `cur` with just that number.
2. For every result `x` in the previous `cur`, compute `x | num` and add to new `cur`.
3. Update the global `res` set with all values in `cur`.

This takes advantage of OR's properties:
- OR-ing more numbers can only keep or set more bits (not reduce).
- So, the number of **distinct ORs is bounded**, making this efficient.

**Complexity**

- Time complexity:
  $$O(n \cdot \log M)$$
  where \( n \) is the array size and \( M \) is the max number value (due to bit-length of integers).

- Space complexity:
  $$O(n)$$
  for storing intermediate and final sets.

_Explanation source: [original post](https://leetcode.com/problems/bitwise-ors-of-subarrays/solutions/7026282/)_

```java
import java.util.*;

public class Solution0898_BitwiseOrsOfSubarrays_Approach2 {
    public int subarrayBitwiseORs(int[] arr) {
        Set<Integer> res = new HashSet<>();
        Set<Integer> cur = new HashSet<>();
        for (int num : arr) {
            Set<Integer> next = new HashSet<>();
            next.add(num);
            for (int x : cur) {
                next.add(x | num);
            }
            cur = next;
            res.addAll(cur);
        }
        return res.size();
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution0898_BitwiseOrsOfSubarrays_Approach3.java`](./Solution0898_BitwiseOrsOfSubarrays_Approach3.java)

#### 📝 Explanation

----

----

**🔍 Intuition**

Each subarray will generate a unique bitwise OR value.
However, iterating over all subarrays (O(n²)) would be inefficient.
Instead, we observe:

* The OR of a subarray ending at index `i` can be formed by:

  * OR-ing `arr[i]` with all previous subarray ORs ending at `i-1`.

By maintaining the set of current ORs ending at each index, we can **build the answer efficiently** using dynamic sets.

---

**🧠 Approach**

1. Initialize two sets:

   * `res` to store all unique OR results across all subarrays.
   * `cur` to store OR results of subarrays ending at current index.

2. For each number in `arr`:

   * Create a new `next` set starting with the current number.
   * For every value `x` in `cur`, compute `x | num` and add to `next`.
   * Assign `next` to `cur` and merge it into `res`.

3. Return the size of `res`.

---

**⏱️ Complexity**

* **Time complexity:** $O(n \cdot \log M)$, where $M$ is the maximum element in `arr`.

  * Each number can create at most $\log M$ new OR values due to the number of bits.
* **Space complexity:** $O(n \cdot \log M)$, to store all possible OR results.

---

**✅ Code**

----
----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/bitwise-ors-of-subarrays/solutions/7027231/)_

```java
import java.util.*;

public class Solution0898_BitwiseOrsOfSubarrays_Approach3 {
    public int subarrayBitwiseORs(int[] arr) {
        Set<Integer> res = new HashSet<>();
        Set<Integer> cur = new HashSet<>();

        for (int num : arr) {
            Set<Integer> next = new HashSet<>();
            next.add(num);
            for (int x : cur) {
                next.add(x | num);
            }
            cur = next;
            res.addAll(cur);
        }

        return res.size();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0898_BitwiseOrsOfSubarrays_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0898_bitwise_ors_of_subarrays/java/Solution0898_BitwiseOrsOfSubarrays_Approach1Test.java)
- [`Solution0898_BitwiseOrsOfSubarrays_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0898_bitwise_ors_of_subarrays/java/Solution0898_BitwiseOrsOfSubarrays_Approach2Test.java)
- [`Solution0898_BitwiseOrsOfSubarrays_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0898_bitwise_ors_of_subarrays/java/Solution0898_BitwiseOrsOfSubarrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
