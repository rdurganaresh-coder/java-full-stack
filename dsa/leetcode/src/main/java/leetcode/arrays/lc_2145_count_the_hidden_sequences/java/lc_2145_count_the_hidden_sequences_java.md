<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2145 — Count the Hidden Sequences

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2145** | 🟡 Medium | Array, Prefix Sum | [`Solution2145_CountTheHiddenSequences_Approach1.java`](./Solution2145_CountTheHiddenSequences_Approach1.java) · [`Solution2145_CountTheHiddenSequences_Approach2.java`](./Solution2145_CountTheHiddenSequences_Approach2.java) · [`Solution2145_CountTheHiddenSequences_Approach3.java`](./Solution2145_CountTheHiddenSequences_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-the-hidden-sequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array of `n` integers `differences`, which describes the **differences** between each pair of **consecutive** integers of a **hidden** sequence of length `(n + 1)`. More formally, call the hidden sequence `hidden`, then we have that `differences[i] = hidden[i + 1] - hidden[i]`.

You are further given two integers `lower` and `upper` that describe the **inclusive** range of values `[lower, upper]` that the hidden sequence can contain.

  * For example, given `differences = [1, -3, 4]`, `lower = 1`, `upper = 6`, the hidden sequence is a sequence of length `4` whose elements are in between `1` and `6` (**inclusive**). 
    * `[3, 4, 1, 5]` and `[4, 5, 2, 6]` are possible hidden sequences.
    * `[5, 6, 3, 7]` is not possible since it contains an element greater than `6`.
    * `[1, 2, 3, 4]` is not possible since the differences are not correct.



Return _the number of**possible** hidden sequences there are._ If there are no possible sequences, return `0`.

**Example 1:**
    
    
    **Input:** differences = [1,-3,4], lower = 1, upper = 6
    **Output:** 2
    **Explanation:** The possible hidden sequences are:
    - [3, 4, 1, 5]
    - [4, 5, 2, 6]
    Thus, we return 2.
    

**Example 2:**
    
    
    **Input:** differences = [3,-4,5,1,-2], lower = -4, upper = 5
    **Output:** 4
    **Explanation:** The possible hidden sequences are:
    - [-3, 0, -4, 1, 2, 0]
    - [-2, 1, -3, 2, 3, 1]
    - [-1, 2, -2, 3, 4, 2]
    - [0, 3, -1, 4, 5, 3]
    Thus, we return 4.
    

**Example 3:**
    
    
    **Input:** differences = [4,-7,2], lower = 3, upper = 6
    **Output:** 0
    **Explanation:** There are no possible hidden sequences. Thus, we return 0.
    

**Constraints:**

  * `n == differences.length`
  * `1 <= n <= 10^5`
  * `-10^5 <= differences[i] <= 10^5`
  * `-10^5 <= lower <= upper <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2145_CountTheHiddenSequences_Approach1.java`](./Solution2145_CountTheHiddenSequences_Approach1.java)

```java
import java.util.*;

public class Solution2145_CountTheHiddenSequences_Approach1 {

    public int numberOfArrays(int[] differences, int lower, int upper) {
        int x = 0, y = 0, cur = 0;
        for (int d : differences) {
            cur += d;
            x = Math.min(x, cur);
            y = Math.max(y, cur);
            if (y - x > upper - lower) {
                return 0;
            }
        }
        return (upper - lower) - (y - x) + 1;
    }
}
```

### 💡 Approach 2: Prefix Sum In-depth |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution2145_CountTheHiddenSequences_Approach2.java`](./Solution2145_CountTheHiddenSequences_Approach2.java)

#### 📝 Explanation

**🤔 Understanding the Question**

- We're given an array `differences` which states the difference between **adjacent elements** in an array.
- We need to find the number of arrays in which the difference between the adjacent elements satisfies the differences given in the `differences` array.
- The values in these arrays should also lie in `[lower, upper]`
- **For example :** For `differences` = `[3, 5]`, `lower` = `1`, `upper` = `10`
- The **Valid Arrays** would be `[1, 4, 9]`, `[2, 5, 10]`.
---
**🚀 Using Prefix Sum**

- We use 3 iterators
1. `sum` → stores the sum of the difference array
2. `maxi` → stores the maximum value of prefix sum attained in `diff` array
3. `mini` → stores the minimum value of prefix sum attained in `diff` array
- The two iterators `maxi` and `mini` are initialized with `0` because the initial difference for `a[0]` is `0` as there is no element present to the left of it.
- And lastly we use this formula to return the answer

---
**🔍 How did we get to this formula?**

- Note that this can also be written in the form

- As we are given the bounds in the question so

- So this can also be written as
`lower - mini` <= `x` <= `upper - maxi`
- Like for the given example let's say `lower = 3` & `upper = 15`,
- So `3 - (-1)` <= **starting value of array** <= `15 - 11`
        `4` <= **starting value of array** <= `4`
- Therefore the **only valid** starting value of array is `4` which would generate the result array `[4, 5, 8, 3, 15]`, where all the elements are present within the range `[lower, upper]`.
**But what if there is a large range?**

- If the `[lower, upper]` range is large & we need to find multiple valid arrays we use the formula `upper - lower - maxi + mini + 1`
- As we know that the starting values lie in the range `[lower - mini, upper + maxi]` therfore we can just find every number in the range using →
- `upper - maxi` - (`lower - mini`) + `1`, and this will return us all the valid x's in the range `[lower, upper]`.
- **🕒 Time Complexity →** $$O(n)$$
- **💾 Space Complexity →** $$O(1)$$
---
**🧐 Why do we take max with 0 while returning?**

- We check with `0` as the max to avoid the edge case of returning a negative number of possible arrays.
---
**🚶‍♂️Example Walkthrough**

- For `diff = [1, 2]` and `lower = 1`, `upper = 5`:
  - **Initialize** `sum = 0`, `mini = 0`, `maxi = 0`
  - **Compute** prefix sums:
    1. After `diff[0] = 1`:
       `sum = 1`, `mini = 0`, `maxi = 1`
    2. After `diff[1] = 2`:
       `sum = 3`, `mini = 0`, `maxi = 3`
  - **Translate** bounds into `x` range:
    `lower - mini = 1 - 0 = 1`
    `upper - maxi = 5 - 3 = 2`
    → `1 ≤ x ≤ 2`
  - **Count** valid `x`:
    `(upper - maxi) - (lower - mini) + 1`
    `2 - 1 + 1 = 2`
- **Valid starting values**:
  - `x = 1` → `[1, 1 + 1 = 2, 2 + 2 = 4]` = `[1, 2, 4]`
  - `x = 2` → `[2, 2 + 1 = 3, 3 + 2 = 5]` = `[2, 3, 5]`
---
**💻 Prefix Sum Implementation**

_Explanation source: [original post](https://leetcode.com/problems/count-the-hidden-sequences/solutions/6672358/)_

```java
import java.util.*;

public class Solution2145_CountTheHiddenSequences_Approach2 {
    public int numberOfArrays(int[] differences, int lower, int upper) {
        long sum = 0, maxi = 0, mini = 0;
        for (int x : differences) {
            sum += x;
            maxi = Math.max(maxi, sum);
            mini = Math.min(mini, sum);
        }
        return (int)Math.max(0, upper - lower - maxi + mini + 1);
    }
}
```

### 💡 Approach 3: Simple Approach✅✅ — [`Solution2145_CountTheHiddenSequences_Approach3.java`](./Solution2145_CountTheHiddenSequences_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem gives us an array of differences. We're to find how many arrays can be formed with elements in the range [lower, upper]
such that the consecutive differences match the given array. The key idea is that we can start from a value `start` within [lower, upper]
and generate the rest of the array using prefix sums of `differences`. The final values of the array must all remain within the range [lower, upper].

**Approach**

Let the prefix sum of the differences be used to track how the values shift from the starting value.
We compute the minimum and maximum values the array will reach (relative to the starting point).
Let `mini` be the minimum prefix sum and `maxi` be the maximum prefix sum.
If we start with a value `x`, then the smallest element in the array becomes `x + mini` and the largest becomes `x + maxi`.

So we need to find all values `x` in the range [lower, upper] such that:
- `x + mini >= lower` → `x >= lower - mini`
- `x + maxi <= upper` → `x <= upper - maxi`

We then count all such valid values of `x`.

**Complexity**

- Time complexity:
  $$O(n)$$ — where n is the size of the `differences` array, since we iterate through it once to compute prefix sums.

- Space complexity:
  $$O(1)$$ — we use only a few variables for tracking sums and limits.

_Explanation source: [original post](https://leetcode.com/problems/count-the-hidden-sequences/solutions/6673310/)_

```java
import java.util.*;

public class Solution2145_CountTheHiddenSequences_Approach3 {
    public int numberOfArrays(int[] differences, int lower, int upper) {
        long sum = 0;
        long mini = 0, maxi = 0;

        for (int diff : differences) {
            sum += diff;
            mini = Math.min(mini, sum);
            maxi = Math.max(maxi, sum);
        }

        long validLow = lower - mini;
        long validHigh = upper - maxi;

        return (int)Math.max(0, validHigh - validLow + 1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2145_CountTheHiddenSequences_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2145_count_the_hidden_sequences/java/Solution2145_CountTheHiddenSequences_Approach1Test.java)
- [`Solution2145_CountTheHiddenSequences_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2145_count_the_hidden_sequences/java/Solution2145_CountTheHiddenSequences_Approach2Test.java)
- [`Solution2145_CountTheHiddenSequences_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2145_count_the_hidden_sequences/java/Solution2145_CountTheHiddenSequences_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
