<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1291 — Sequential Digits

### *Arrays, Hashing & Greedy · Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1291** | 🟡 Medium | Enumeration | [`Solution1291_SequentialDigits_Approach1.java`](./Solution1291_SequentialDigits_Approach1.java) · [`Solution1291_SequentialDigits_Approach2.java`](./Solution1291_SequentialDigits_Approach2.java) · [`Solution1291_SequentialDigits_Approach3.java`](./Solution1291_SequentialDigits_Approach3.java) | [Open Problem](https://leetcode.com/problems/sequential-digits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An integer has _sequential digits_ if and only if each digit in the number is one more than the previous digit.

Return a **sorted** list of all the integers in the range `[low, high]` inclusive that have sequential digits.

**Example 1:**
    
    
    **Input:** low = 100, high = 300
    **Output:** [123,234]
    

**Example 2:**
    
    
    **Input:** low = 1000, high = 13000
    **Output:** [1234,2345,3456,4567,5678,6789,12345]
    

**Constraints:**

  * `10 <= low <= high <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1:  Sequential Digits Generator | Simple BFS | Global Precomputation |  Beats 100% — [`Solution1291_SequentialDigits_Approach1.java`](./Solution1291_SequentialDigits_Approach1.java)

#### 📝 Explanation

**Using Breadth-First Search**

Let's start with the $base~case$ (all single digit numbers):

- Let $d$ be the $last~digit$ of a current number $x$ in the array $q$.
- We can $append$ the next $digit$ $(d+1)$ to generate new valid  sequential digit:

$$
\begin{aligned}
s = (x \times 10) + (d + 1)
\end{aligned}
$$

Since $9$ cannot be followed by another digit, we need to exclude the generated $s$ when $d \ge 9$.

> We iterate directly over the array $q$ instead of using an actual $queue$ to avoid the $overhead$ of enqueue and dequeue operations.
$ $
> This will also let us use the $q$ itself as the precomputed table of  Sequential Digits.

---

By repeatedly applying the rules above:

- We can $generate$ every sequential-digit number $exactly~once$, from $(1-123456789)$.
- The elements are guaranteed to be $sorted$ in $increasing~order$.

Finally, since $q$ is already sorted, we can simply $search$ the precomputed array to $return$ the sequences within $[low, high]$.

---

**Time Complexity:** $O(1)$
**Space Complexity:** $O(1)$

> $\text{*Unbounded Complexity}:O\left(\frac{d(d-1)}{2}\right)$.
• In this case, the maximum the digit is $9$.
• Thus, up to $45$ Iterations.
---

<a href="https://leetcode.com/problems/sliding-puzzle/solutions/8363207/bfs-over-compressed-states-precomputatio-awbl">773. Sliding Puzzle | BFS over Compressed States | O(1) Look-up</a>

<div align=center>

</div>

_Explanation source: [original post](https://leetcode.com/problems/sequential-digits/solutions/8393146/)_

```java
import java.util.*;

public class Solution1291_SequentialDigits_Approach1 {
    static final int[] q = new int[45];

    static {
        int n = 0;
        for (int i = 1; i < 10; i++)
            q[n++] = i;
        for (int i = 0; i < n; i++) {
            int d = q[i] % 10;
            if (d < 9) 
                q[n++] = q[i] * 10 + d + 1;
        }
    }

    public List<Integer> sequentialDigits(int low, int high) {
        List<Integer> res = new ArrayList<>();

        for (int x : q)
            if (x >= low && x <= high)
                res.add(x);

        return res;
    }
}
```

### 💡 Approach 2: BEATS 100% | EASY UNDERSTANDING CODE | STRING  — [`Solution1291_SequentialDigits_Approach2.java`](./Solution1291_SequentialDigits_Approach2.java)

#### 📝 Explanation

**Follow for More Solutions & UPVOTE !**

**Intuition**

A sequential digit number is uniquely determined by its **length** and **starting digit**. For example, every 4-digit sequential number is one of:

`1234, 2345, 3456, 4567, 5678, 6789`

Notice that all these numbers are simply **contiguous substrings** of the string `"123456789"`.

Instead of generating numbers digit by digit, we can use `"123456789"` as a template. We only need to generate substrings whose lengths are between the number of digits in `low` and `high`, convert them to integers, and keep the ones that lie within the given range.

**Approach**

1. Store `"123456789"` in a string.
2. Convert `low` and `high` to strings to determine their digit lengths.
3. Iterate over every possible length from `low.size()` to `high.size()`.
4. For each length, slide a window over `"123456789"` to generate every possible substring.
5. Convert each substring to an integer using `stoi()`.
6. If the number lies within `[low, high]`, add it to the answer.
7. Return the collected numbers.

**Complexity**

- **Time complexity:**
  $$O(1)$$

  Since the string `"123456789"` has only 9 digits, the total number of substrings generated is bounded by a constant (at most 36).

- **Space complexity:**
  $$O(1)$$

  Ignoring the output array, only a few extra variables are used.

_Explanation source: [original post](https://leetcode.com/problems/sequential-digits/solutions/8393231/)_

```java
import java.util.*;

public class Solution1291_SequentialDigits_Approach2 {
    public List<Integer> sequentialDigits(int low, int high) {
        List<Integer> ans = new ArrayList<>();

        String s = "123456789";
        String l = String.valueOf(low);
        String h = String.valueOf(high);

        for (int len = l.length(); len <= h.length(); len++) {
            for (int start = 0; start <= 9 - len; start++) {
                int num = Integer.parseInt(s.substring(start, start + len));
                if (num >= low && num <= high) {
                    ans.add(num);
                }
            }
        }

        return ans;
    }
}
```

### 💡 Approach 3: ✅✅Beats 100.00% | Enumeration + Sorting | O(1) — [`Solution1291_SequentialDigits_Approach3.java`](./Solution1291_SequentialDigits_Approach3.java)

#### 📝 Explanation

**Intuition**

Sequential digits are numbers where each digit is exactly 1 more than the previous (like `123`, `234`, `456`). Since digits only go from `1–9`, there are very few such numbers total. We can **generate all of them** by trying every possible starting digit and extending it.

**Approach**

1. Loop over every starting digit `i` from `1` to `9`.
2. Extend the number by appending `i+1, i+2, ...` up to `9`.
3. If the formed number falls within `[low, high]`, add to result.
4. Sort the result (since inner loop generates by start digit, not by value).

**Complexity**

- Time complexity: $$O(1)$$ — at most 36 sequential digit numbers exist (fixed upper bound)

- Space complexity: $$O(1)$$ — output size is bounded by 36

---

**🧠 Dry Run**

**Input:** `low = 100, high = 300`

**Generate All Sequential Numbers**

**All Sequential Numbers (1–9 digits)**

**Filter `[100, 300]` & Sort**

**🟢Don't Forget to UPVOTE⬆️**

_Explanation source: [original post](https://leetcode.com/problems/sequential-digits/solutions/8393258/)_

```java
import java.util.*;

public class Solution1291_SequentialDigits_Approach3 {
    public List<Integer> sequentialDigits(int low, int high) {
        List<Integer> res = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            int num = i;
            for (int j = i + 1; j <= 9; j++) {
                num = num * 10 + j;
                if (num >= low && num <= high)
                    res.add(num);
            }
        }
        Collections.sort(res);
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1291_SequentialDigits_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1291_sequential_digits/java/Solution1291_SequentialDigits_Approach1Test.java)
- [`Solution1291_SequentialDigits_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1291_sequential_digits/java/Solution1291_SequentialDigits_Approach2Test.java)
- [`Solution1291_SequentialDigits_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1291_sequential_digits/java/Solution1291_SequentialDigits_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
