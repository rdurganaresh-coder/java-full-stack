<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2001 — Number of Pairs of Interchangeable Rectangles

### *Bit Manipulation & Math · Array, Hash Table, Math, Counting, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2001** | 🟡 Medium | Array, Hash Table, Math, Counting, Number Theory | [`Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1.java`](./Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1.java) · [`Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach2.java`](./Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach2.java) | [Open Problem](https://leetcode.com/problems/number-of-pairs-of-interchangeable-rectangles/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given `n` rectangles represented by a **0-indexed** 2D integer array `rectangles`, where `rectangles[i] = [width_i, height_i]` denotes the width and height of the `i^th` rectangle.

Two rectangles `i` and `j` (`i < j`) are considered **interchangeable** if they have the **same** width-to-height ratio. More formally, two rectangles are **interchangeable** if `width_i/height_i == width_j/height_j` (using decimal division, not integer division).

Return _the**number** of pairs of **interchangeable** rectangles in _`rectangles`.

**Example 1:**
    
    
    **Input:** rectangles = [[4,8],[3,6],[10,20],[15,30]]
    **Output:** 6
    **Explanation:** The following are the interchangeable pairs of rectangles by index (0-indexed):
    - Rectangle 0 with rectangle 1: 4/8 == 3/6.
    - Rectangle 0 with rectangle 2: 4/8 == 10/20.
    - Rectangle 0 with rectangle 3: 4/8 == 15/30.
    - Rectangle 1 with rectangle 2: 3/6 == 10/20.
    - Rectangle 1 with rectangle 3: 3/6 == 15/30.
    - Rectangle 2 with rectangle 3: 10/20 == 15/30.
    

**Example 2:**
    
    
    **Input:** rectangles = [[4,5],[7,8]]
    **Output:** 0
    **Explanation:** There are no interchangeable pairs of rectangles.
    

**Constraints:**

  * `n == rectangles.length`
  * `1 <= n <= 10^5`
  * `rectangles[i].length == 2`
  * `1 <= width_i, height_i <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: 😀Very Good Problem |💡 Hashing |✅ Precision Concept | Java — [`Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1.java`](./Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1.java)

#### 📝 Explanation

**Intuition**

    ratios = [1.1, 1.1, 2.1, 2.1, 3.1]

    We have:
    Two 1.1s → 1 pair
    Two 2.1s → 1 pair
    One 3.1 → 0 pairs
    Total pairs = 2

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-pairs-of-interchangeable-rectangles/solutions/7016400/)_

```java
import java.util.*;

public class Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1 {
    public long interchangeableRectangles(int[][] rectangles) {
        long totalCount = 0;
        int n = rectangles.length;
        double arr[] = new double[n];

        for (int i = 0; i < n; i++) {
            arr[i] = ((rectangles[i][0] * 1.0) / rectangles[i][1]);
        }

        Arrays.sort(arr);

        int c = 1;
        for (int i = 0; i < arr.length - 1; i++) {
            if (isEqual(arr[i], arr[i + 1])) {
                c++;
            } else if (c > 1) {
                long totalPair = (long)c * (c - 1) / 2;
                totalCount += totalPair;
                c = 1;
            }
        }
        if (c > 1) {
            long totalPair = (long)c * (c - 1) / 2;
            totalCount += totalPair;
        }
        return totalCount;
    }

    private boolean isEqual(double a, double b) {
        final double EPSILON = 1e-9;
        return Math.abs(a - b) < EPSILON;
    }
}

// Solution : 
// Why is it needed?
// In Java (and most programming languages), floating-point numbers
// like double are not precise due to how they're stored in memory.

// Problem:
// System.out.println(0.1 + 0.2 == 0.3); // false!
// This prints false because:
// 0.1 + 0.2 results in 0.30000000000000004


// It's not exactly equal to 0.3 due to binary representation issues.
// Instead of checking:
// if (a == b)

// We check:
// if (Math.abs(a - b) < EPSILON)his means:
// “If the numbers are close enough, we’ll consider them equal.”
// “If the absolute difference between a and b is less than 0.000000001,
// treat them as equal.”
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach2.java`](./Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach2.java)

```java
import java.util.*;

public class Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach2 {
    public long interchangeableRectangles(int[][] rectangles) {
        Map<Double, Long> count = new HashMap<>();
        for (int[] rec : rectangles) {
            double key = (double) rec[0] / rec[1];
            count.put(key, count.getOrDefault(key, (long) 0) + 1);
        }

        long res = 0;
        for (long c : count.values()) {
            res += c * (c - 1) / 2;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2001_number_of_pairs_of_interchangeable_rectangles/java/Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1Test.java)
- [`Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2001_number_of_pairs_of_interchangeable_rectangles/java/Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
