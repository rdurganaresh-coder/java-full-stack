<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3208 — Alternating Groups II

### *Sliding Window & Two Pointers · Array, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3208** | 🟡 Medium | Array, Sliding Window | [`Solution3208_AlternatingGroupsIi_Approach1.java`](./Solution3208_AlternatingGroupsIi_Approach1.java) · [`Solution3208_AlternatingGroupsIi_Approach2.java`](./Solution3208_AlternatingGroupsIi_Approach2.java) · [`Solution3208_AlternatingGroupsIi_Approach3.java`](./Solution3208_AlternatingGroupsIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/alternating-groups-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a circle of red and blue tiles. You are given an array of integers `colors` and an integer `k`. The color of tile `i` is represented by `colors[i]`:

  * `colors[i] == 0` means that tile `i` is **red**.
  * `colors[i] == 1` means that tile `i` is **blue**.



An **alternating** group is every `k` contiguous tiles in the circle with **alternating** colors (each tile in the group except the first and last one has a different color from its **left** and **right** tiles).

Return the number of **alternating** groups.

**Note** that since `colors` represents a **circle** , the **first** and the **last** tiles are considered to be next to each other.

**Example 1:**

**Input:** colors = [0,1,0,1,0], k = 3

**Output:** 3

**Explanation:**

**![](./images/lc_3208_alternating_groups_ii_img1.png)**

Alternating groups:

![](./images/lc_3208_alternating_groups_ii_img2.png)![](./images/lc_3208_alternating_groups_ii_img3.png)![](./images/lc_3208_alternating_groups_ii_img4.png)

**Example 2:**

**Input:** colors = [0,1,0,0,1,0,1], k = 6

**Output:** 2

**Explanation:**

**![](./images/lc_3208_alternating_groups_ii_img5.png)**

Alternating groups:

![](./images/lc_3208_alternating_groups_ii_img6.png)![](./images/lc_3208_alternating_groups_ii_img7.png)

**Example 3:**

**Input:** colors = [1,1,0,1], k = 4

**Output:** 0

**Explanation:**

![](./images/lc_3208_alternating_groups_ii_img8.png)

**Constraints:**

  * `3 <= colors.length <= 10^5`
  * `0 <= colors[i] <= 1`
  * `3 <= k <= colors.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3208_AlternatingGroupsIi_Approach1.java`](./Solution3208_AlternatingGroupsIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The problem requires finding alternating groups of length `k`. A key observation is that we can extend the array to simulate a cyclic sequence, ensuring we check all possible groups without worrying about wrapping around.

**Approach**

1. Extend the array
    - We append the first `(k-1)` elements to the end of the array. This simulates a cyclic sequence, allowing us to check alternating groups that might wrap around.
2. Sliding Window Technique:
    - Maintain two pointers: `left` and `right`, where `right` iterates over the array.
    - If two consecutive elements are the same, reset `left` = `right`, breaking the alternating sequence.
    - Whenever the window size reaches at least `k`, count it as a valid alternating group.

**Complexity**

- Time complexity: O(n + k)

- Space complexity: O(k)

**Bonus (without using extra space)**

---

_Explanation source: [original post](https://leetcode.com/problems/alternating-groups-ii/solutions/6515222/)_

```java
import java.util.*;

public class Solution3208_AlternatingGroupsIi_Approach1 {

    public int numberOfAlternatingGroups(int[] colors, int k) {
        int[] extendedColors = new int[colors.length + k - 1];
        // Extend the array to handle circular sequences
        for (int i = 0; i < colors.length; i++) {
            extendedColors[i] = colors[i];
        }
        for (int i = 0; i < k - 1; i++) {
            extendedColors[colors.length + i] = colors[i];
        }

        int length = extendedColors.length;
        int result = 0;
        // Initialize the bounds of the sliding window
        int left = 0;
        int right = 1;

        while (right < length) {
            // Check if the current color is the same as the last one
            if (extendedColors[right] == extendedColors[right - 1]) {
                // Pattern breaks, reset window from the current position
                left = right;
                right++;
                continue;
            }

            // Expand the window to the right
            right++;

            // Skip counting sequence if its length is less than k
            if (right - left < k) continue;

            // Record a valid sequence and shrink window from the left to search for more
            result++;
            left++;
        }

        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3208_AlternatingGroupsIi_Approach2.java`](./Solution3208_AlternatingGroupsIi_Approach2.java)

```java
import java.util.*;

public class Solution3208_AlternatingGroupsIi_Approach2 {

    public int numberOfAlternatingGroups(int[] colors, int k) {
        int length = colors.length;
        int result = 0;
        // Tracks the length of the current alternating sequence
        int alternatingElementsCount = 1;
        int lastColor = colors[0];

        for (int index = 1; index < length; index++) {
            // Check if the current color is the same as the last one
            if (colors[index] == lastColor) {
                // Pattern breaks, reset sequence length
                alternatingElementsCount = 1;
                lastColor = colors[index];
                continue;
            }
            // Sequence can be extended
            alternatingElementsCount++;

            // Record a new alternating sequence
            if (alternatingElementsCount >= k) {
                result++;
            }

            lastColor = colors[index];
        }

        // Wrap around to the first k - 1 elements
        for (int index = 0; index < k - 1; index++) {
            // Pattern breaks. Since there are less than k elements remaining,
            // no more sequences can be formed
            if (colors[index] == lastColor) break;

            // Extend the pattern
            alternatingElementsCount++;

            // Record a new alternating sequence
            if (alternatingElementsCount >= k) {
                result++;
            }

            lastColor = colors[index];
        }
        return result;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution3208_AlternatingGroupsIi_Approach3.java`](./Solution3208_AlternatingGroupsIi_Approach3.java)

```java
import java.util.*;

public class Solution3208_AlternatingGroupsIi_Approach3 {

    public int numberOfAlternatingGroups(int[] colors, int k) {
        int length = colors.length;
        int result = 0;
        // Length of current alternating sequence
        int alternatingElementsCount = 1;
        int lastColor = colors[0];

        // Loop through array with circular traversal
        for (int i = 1; i < length + k - 1; i++) {
            int index = i % length; // Wrap around using modulo

            // Check if current color is the same as last color
            if (colors[index] == lastColor) {
                // Pattern breaks, reset sequence length
                alternatingElementsCount = 1;
                lastColor = colors[index];
                continue;
            }

            // Extend alternating sequence
            alternatingElementsCount += 1;

            // If sequence length reaches at least k, count it
            if (alternatingElementsCount >= k) {
                result++;
            }

            lastColor = colors[index];
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3208_AlternatingGroupsIi_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3208_alternating_groups_ii/java/Solution3208_AlternatingGroupsIi_Approach1Test.java)
- [`Solution3208_AlternatingGroupsIi_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3208_alternating_groups_ii/java/Solution3208_AlternatingGroupsIi_Approach2Test.java)
- [`Solution3208_AlternatingGroupsIi_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3208_alternating_groups_ii/java/Solution3208_AlternatingGroupsIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
