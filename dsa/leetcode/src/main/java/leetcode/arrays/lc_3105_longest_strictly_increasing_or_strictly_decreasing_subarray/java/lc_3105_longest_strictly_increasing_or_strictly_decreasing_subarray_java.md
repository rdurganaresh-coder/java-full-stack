<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3105 — Longest Strictly Increasing or Strictly Decreasing Subarray

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3105** | 🟢 Easy | Array | [`Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach1.java`](./Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach1.java) · [`Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach2.java`](./Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach2.java) · [`Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach3.java`](./Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-strictly-increasing-or-strictly-decreasing-subarray/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums`. Return _the length of the**longest** subarray of _`nums` _which is either**strictly increasing** or **strictly decreasing**_.

**Example 1:**

**Input:** nums = [1,4,3,3,2]

**Output:** 2

**Explanation:**

The strictly increasing subarrays of `nums` are `[1]`, `[2]`, `[3]`, `[3]`, `[4]`, and `[1,4]`.

The strictly decreasing subarrays of `nums` are `[1]`, `[2]`, `[3]`, `[3]`, `[4]`, `[3,2]`, and `[4,3]`.

Hence, we return `2`.

**Example 2:**

**Input:** nums = [3,3,3,3]

**Output:** 1

**Explanation:**

The strictly increasing subarrays of `nums` are `[3]`, `[3]`, `[3]`, and `[3]`.

The strictly decreasing subarrays of `nums` are `[3]`, `[3]`, `[3]`, and `[3]`.

Hence, we return `1`.

**Example 3:**

**Input:** nums = [3,2,1]

**Output:** 3

**Explanation:**

The strictly increasing subarrays of `nums` are `[3]`, `[2]`, and `[1]`.

The strictly decreasing subarrays of `nums` are `[3]`, `[2]`, `[1]`, `[3,2]`, `[2,1]`, and `[3,2,1]`.

Hence, we return `3`.

**Constraints:**

  * `1 <= nums.length <= 50`
  * `1 <= nums[i] <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach1.java`](./Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach1.java)

```java
import java.util.*;

public class Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach1 {

    public int longestMonotonicSubarray(int[] nums) {
        int maxLength = 0;

        // Find longest strictly increasing subarray
        for (int start = 0; start < nums.length; start++) {
            int currLength = 1;
            for (int pos = start + 1; pos < nums.length; pos++) {
                // Extend subarray if next element is larger
                if (nums[pos] > nums[pos - 1]) {
                    currLength++;
                } else {
                    // Break if sequence is not increasing anymore
                    break;
                }
            }
            maxLength = Math.max(maxLength, currLength);
        }

        // Find longest strictly decreasing subarray
        for (int start = 0; start < nums.length; start++) {
            int currLength = 1;
            for (int pos = start + 1; pos < nums.length; pos++) {
                // Extend subarray if next element is smaller
                if (nums[pos] < nums[pos - 1]) {
                    currLength++;
                } else {
                    // Break if sequence is not decreasing anymore
                    break;
                }
            }
            maxLength = Math.max(maxLength, currLength);
        }

        return maxLength; // Return the longer of increasing or decreasing sequences
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach2.java`](./Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach2.java)

```java
import java.util.*;

public class Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach2 {

    public int longestMonotonicSubarray(int[] nums) {
        // Track current lengths of increasing and decreasing sequences
        int incLength = 1, decLength = 1;
        int maxLength = 1;

        // Iterate through array comparing adjacent elements
        for (int pos = 0; pos < nums.length - 1; pos++) {
            if (nums[pos + 1] > nums[pos]) {
                // If next element is larger, extend increasing sequence
                incLength++;
                decLength = 1; // Reset decreasing sequence
            } else if (nums[pos + 1] < nums[pos]) {
                // If next element is smaller, extend decreasing sequence
                decLength++;
                incLength = 1; // Reset increasing sequence
            } else {
                // If elements are equal, reset both sequences
                incLength = 1;
                decLength = 1;
            }

            // Update max length considering both sequences
            maxLength = Math.max(maxLength, Math.max(incLength, decLength));
        }
        return maxLength;
    }
}
```

### 💡 Approach 3: ✅ Keep the Streak Alive | One Pass — [`Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach3.java`](./Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach3.java)

#### 📝 Explanation

For each number,  and  are the lengths of the increasing and decreasing streaks that end there. They work just like LeetCode streak: a step in the right direction keeps the streak alive, a wrong step breaks it back to 1:

The answer is the longest streak: 4, for . Hope this one keeps your streak alive too!

**Complexity**

$$O(n)$$ Time and $$O(1)$$ Space

-----

**Bonus: Group the Arrows**

Every step between neighbours is an arrow: up, down or flat. A strictly monotone subarray is a streak of equal arrows, and k arrows cover k + 1 numbers:

So the answer is the longest non-flat streak plus one, which is exactly what  gives:

A single number or an all-flat array has no non-flat streak, so  gives 1.

**Complexity**

$$O(n)$$ Time and $$O(n)$$ Space

_Explanation source: [original post](https://leetcode.com/problems/longest-strictly-increasing-or-strictly-decreasing-subarray/solutions/8609693/)_

```java
import java.util.*;

public class Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach3 {
    public int longestMonotonicSubarray(int[] nums) {
        int best = 1, up = 1, down = 1;
        for (int i = 1; i < nums.length; i++) {
            up = nums[i - 1] < nums[i] ? up + 1 : 1;  // increasing streak ending at nums[i]
            down = nums[i - 1] > nums[i] ? down + 1 : 1;  // decreasing streak ending at nums[i]
            best = Math.max(best, Math.max(up, down));
        }
        return best;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3105_longest_strictly_increasing_or_strictly_decreasing_subarray/java/Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach1Test.java)
- [`Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3105_longest_strictly_increasing_or_strictly_decreasing_subarray/java/Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach2Test.java)
- [`Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3105_longest_strictly_increasing_or_strictly_decreasing_subarray/java/Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
