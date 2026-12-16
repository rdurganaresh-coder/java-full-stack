<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1943 — Describe the Painting

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1943** | 🟡 Medium | Array, Hash Table, Sorting, Prefix Sum | [`Solution1943_DescribeThePainting.java`](./Solution1943_DescribeThePainting.java) | [Open Problem](https://leetcode.com/problems/describe-the-painting/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a long and thin painting that can be represented by a number line. The painting was painted with multiple overlapping segments where each segment was painted with a **unique** color. You are given a 2D integer array `segments`, where `segments[i] = [start_i, end_i, color_i]` represents the **half-closed segment** `[start_i, end_i)` with `color_i` as the color.

The colors in the overlapping segments of the painting were **mixed** when it was painted. When two or more colors mix, they form a new color that can be represented as a **set** of mixed colors.

  * For example, if colors `2`, `4`, and `6` are mixed, then the resulting mixed color is `{2,4,6}`.



For the sake of simplicity, you should only output the **sum** of the elements in the set rather than the full set.

You want to **describe** the painting with the **minimum** number of non-overlapping **half-closed segments** of these mixed colors. These segments can be represented by the 2D array `painting` where `painting[j] = [left_j, right_j, mix_j]` describes a **half-closed segment** `[left_j, right_j)` with the mixed color **sum** of `mix_j`.

  * For example, the painting created with `segments = [[1,4,5],[1,7,7]]` can be described by `painting = [[1,4,12],[4,7,7]]` because: 
    * `[1,4)` is colored `{5,7}` (with a sum of `12`) from both the first and second segments.
    * `[4,7)` is colored `{7}` from only the second segment.



Return _the 2D array_`painting` _describing the finished painting (excluding any parts that are**not** painted). You may return the segments in **any order**_.

A **half-closed segment** `[a, b)` is the section of the number line between points `a` and `b` **including** point `a` and **not including** point `b`.

**Example 1:**

![](./images/lc_1943_describe_the_painting_img1.png)
    
    
    **Input:** segments = [[1,4,5],[4,7,7],[1,7,9]]
    **Output:** [[1,4,14],[4,7,16]]
    **Explanation:** The painting can be described as follows:
    - [1,4) is colored {5,9} (with a sum of 14) from the first and third segments.
    - [4,7) is colored {7,9} (with a sum of 16) from the second and third segments.
    

**Example 2:**

![](./images/lc_1943_describe_the_painting_img2.png)
    
    
    **Input:** segments = [[1,7,9],[6,8,15],[8,10,7]]
    **Output:** [[1,6,9],[6,7,24],[7,8,15],[8,10,7]]
    **Explanation:** The painting can be described as follows:
    - [1,6) is colored 9 from the first segment.
    - [6,7) is colored {9,15} (with a sum of 24) from the first and second segments.
    - [7,8) is colored 15 from the second segment.
    - [8,10) is colored 7 from the third segment.
    

**Example 3:**

![](./images/lc_1943_describe_the_painting_img3.png)
    
    
    **Input:** segments = [[1,4,5],[1,4,7],[4,7,1],[4,7,11]]
    **Output:** [[1,4,12],[4,7,12]]
    **Explanation:** The painting can be described as follows:
    - [1,4) is colored {5,7} (with a sum of 12) from the first and second segments.
    - [4,7) is colored {1,11} (with a sum of 12) from the third and fourth segments.
    Note that returning a single segment [1,7) is incorrect because the mixed color sets are different.
    

**Constraints:**

  * `1 <= segments.length <= 2 * 10^4`
  * `segments[i].length == 3`
  * `1 <= start_i < end_i <= 10^5`
  * `1 <= color_i <= 10^9`
  * Each `color_i` is distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: 🧩 Line Sweep Pattern Explained | Difference Array + Prefix Sum | O(n log n) | JS, Java, C++, Python — [`Solution1943_DescribeThePainting.java`](./Solution1943_DescribeThePainting.java)

#### 📝 Explanation

**Problem Understanding**

We are given several colored segments on a number line.

Each segment is represented as:

The color value contributes to every point between `start` and `end`.

If multiple segments overlap, their color values are added together.

We need to return all continuous intervals where the total color value remains the same.

**Example**

Visualization:

Answer:

---

**Approach (Line Sweep)**

**What is Line Sweep?**

Instead of coloring every point in an interval, we only record **where a color starts and where it ends**.

For a segment:

we store:

This means:

* At `l`, color becomes active.
* At `r`, color is removed.

After storing all changes:

1. Sort all boundary points.
2. Sweep from left to right.
3. Maintain current active color sum.
4. Between two consecutive points, the color sum remains constant.
5. Add that interval to the answer.

---

**Visualization**

Segments:

Events:

Sorted points:

Running sum:

Answer:

---

**Dry Run**

Input:

**Step 1: Build Difference Map**

Map:

**Step 2: Sort Points**

**Step 3: Sweep**

Initial:

**Point = 1**

**Point = 4**

Update:

**Point = 7**

Add:

Update:

Final Answer:

---

**Complexity Analysis**

**Time Complexity**

where:

* `n` = number of segments
* `k` = number of unique endpoints

Worst case:

**Space Complexity**

Worst case:

---

**JavaScript**

---

**Java**

---

**C++**

---

**Python**

---

_Explanation source: [original post](https://leetcode.com/problems/describe-the-painting/solutions/8341668/)_

```java
import java.util.*;

public class Solution1943_DescribeThePainting {
    public List<List<Long>> splitPainting(int[][] segments) {
        TreeMap<Integer, Long> map = new TreeMap<>();

        for (int[] seg : segments) {
            int l = seg[0];
            int r = seg[1];
            int color = seg[2];

            map.put(l, map.getOrDefault(l, 0L) + color);
            map.put(r, map.getOrDefault(r, 0L) - color);
        }

        List<List<Long>> res = new ArrayList<>();

        long currColor = 0;
        Integer prev = null;

        for (int point : map.keySet()) {
            if (prev != null && currColor > 0) {
                res.add(Arrays.asList(
                    (long) prev,
                    (long) point,
                    currColor
                ));
            }

            currColor += map.get(point);
            prev = point;
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1943_DescribeThePaintingTest.java`](../../../../../../test/java/leetcode/arrays/lc_1943_describe_the_painting/java/Solution1943_DescribeThePaintingTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
