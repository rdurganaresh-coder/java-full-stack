<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #497 — Random Point in Non-overlapping Rectangles

### *Binary Search · Array, Math, Binary Search, Reservoir Sampling, Prefix Sum, Ordered Set, Randomized*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#497** | 🟡 Medium | Array, Math, Binary Search, Reservoir Sampling, Prefix Sum, Ordered Set, Randomized | [`Solution0497_RandomPointInNonOverlappingRectangles.java`](./Solution0497_RandomPointInNonOverlappingRectangles.java) | [Open Problem](https://leetcode.com/problems/random-point-in-non-overlapping-rectangles/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of non-overlapping axis-aligned rectangles `rects` where `rects[i] = [a_i, b_i, x_i, y_i]` indicates that `(a_i, b_i)` is the bottom-left corner point of the `i^th` rectangle and `(x_i, y_i)` is the top-right corner point of the `i^th` rectangle. Design an algorithm to pick a random integer point inside the space covered by one of the given rectangles. A point on the perimeter of a rectangle is included in the space covered by the rectangle.

Any integer point inside the space covered by one of the given rectangles should be equally likely to be returned.

**Note** that an integer point is a point that has integer coordinates.

Implement the `Solution` class:

  * `Solution(int[][] rects)` Initializes the object with the given rectangles `rects`.
  * `int[] pick()` Returns a random integer point `[u, v]` inside the space covered by one of the given rectangles.



**Example 1:**

![](./images/lc_0497_random_point_in_non_overlapping_rectangles_img1.jpg)
    
    
    **Input**
    ["Solution", "pick", "pick", "pick", "pick", "pick"]
    [[[[-2, -2, 1, 1], [2, 2, 4, 6]]], [], [], [], [], []]
    **Output**
    [null, [1, -2], [1, -1], [-1, -2], [-2, -2], [0, 0]]
    
    **Explanation**
    Solution solution = new Solution([[-2, -2, 1, 1], [2, 2, 4, 6]]);
    solution.pick(); // return [1, -2]
    solution.pick(); // return [1, -1]
    solution.pick(); // return [-1, -2]
    solution.pick(); // return [-2, -2]
    solution.pick(); // return [0, 0]
    

**Constraints:**

  * `1 <= rects.length <= 100`
  * `rects[i].length == 4`
  * `-10^9 <= a_i < x_i <= 10^9`
  * `-10^9 <= b_i < y_i <= 10^9`
  * `x_i - a_i <= 2000`
  * `y_i - b_i <= 2000`
  * All the rectangles do not overlap.
  * At most `10^4` calls will be made to `pick`.

---

## ☕ Java Solutions

### 💡 Approach 1: simple java code — [`Solution0497_RandomPointInNonOverlappingRectangles.java`](./Solution0497_RandomPointInNonOverlappingRectangles.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To pick a point uniformly at random across all rectangles, we cannot just choose a rectangle at random—larger rectangles with more integer points must have a higher probability of being selected.

**Approach**

<!-- Describe your approach to solving the problem. -->
Prefix Sums: Calculate the total number of integer points in each rectangle: $\text{width} \times \text{height} = (x_2 - x_1 + 1) \times (y_2 - y_1 + 1)$. Store these accumulated totals in a prefix sum array.Binary Search: Generate a random target number between 1 and the total number of points across all rectangles. Use Arrays.binarySearch on the prefix array to quickly find the chosen rectangle index in $O(\log N)$ time.Random Point Selection: Once the rectangle is selected, pick a random $X$ coordinate and $Y$ coordinate within its boundaries

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->Initialization: $O(N)$ to build the prefix sum array.pick(): $O(\log N)$ to binary search the rectangle index.

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(N)$ to store the prefix sums for $N$ rectangles

_Explanation source: [original post](https://leetcode.com/problems/random-point-in-non-overlapping-rectangles/solutions/8506275/)_

```java
import java.util.*;

public class Solution0497_RandomPointInNonOverlappingRectangles {
    private int[][] rects;
    private int[] prefix;
    private Random rand = new Random();

    public Solution0497_RandomPointInNonOverlappingRectangles(int[][] rects) {
        this.rects = rects;
        this.prefix = new int[rects.length];
        int sum = 0;
        
        for (int i = 0; i < rects.length; i++) {
            sum += (rects[i][2] - rects[i][0] + 1) * (rects[i][3] - rects[i][1] + 1);
            prefix[i] = sum;
        }
    }
    
    public int[] pick() {
        int target = rand.nextInt(prefix[prefix.length - 1]) + 1;
        
        // Binary search for prefix sum >= target
        int idx = Arrays.binarySearch(prefix, target);
        if (idx < 0) idx = -idx - 1;
        
        int[] r = rects[idx];
        int x = r[0] + rand.nextInt(r[2] - r[0] + 1);
        int y = r[1] + rand.nextInt(r[3] - r[1] + 1);
        
        return new int[]{x, y};
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0497_RandomPointInNonOverlappingRectanglesTest.java`](../../../../../../test/java/leetcode/binary_search/lc_0497_random_point_in_non_overlapping_rectangles/java/Solution0497_RandomPointInNonOverlappingRectanglesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
