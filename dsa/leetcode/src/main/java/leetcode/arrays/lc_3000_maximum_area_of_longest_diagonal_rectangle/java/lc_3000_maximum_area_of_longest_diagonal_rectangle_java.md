<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3000 — Maximum Area of Longest Diagonal Rectangle

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3000** | 🟢 Easy | Array | [`Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach1.java`](./Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach1.java) · [`Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach2.java`](./Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach2.java) · [`Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach3.java`](./Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-area-of-longest-diagonal-rectangle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D **0-indexed** integer array `dimensions`.

For all indices `i`, `0 <= i < dimensions.length`, `dimensions[i][0]` represents the length and `dimensions[i][1]` represents the width of the rectangle `i`.

Return _the**area** of the rectangle having the **longest** diagonal. If there are multiple rectangles with the longest diagonal, return the area of the rectangle having the **maximum** area._

**Example 1:**
    
    
    **Input:** dimensions = [[9,3],[8,6]]
    **Output:** 48
    **Explanation:** 
    For index = 0, length = 9 and width = 3. Diagonal length = sqrt(9 * 9 + 3 * 3) = sqrt(90) ≈ 9.487.
    For index = 1, length = 8 and width = 6. Diagonal length = sqrt(8 * 8 + 6 * 6) = sqrt(100) = 10.
    So, the rectangle at index 1 has a greater diagonal length therefore we return area = 8 * 6 = 48.
    

**Example 2:**
    
    
    **Input:** dimensions = [[3,4],[4,3]]
    **Output:** 12
    **Explanation:** Length of diagonal is the same for both which is 5, so maximum area = 12.
    

**Constraints:**

  * `1 <= dimensions.length <= 100`
  * `dimensions[i].length == 2`
  * `1 <= dimensions[i][0], dimensions[i][1] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach1.java`](./Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach1.java)

```java
import java.util.*;

public class Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach1 {

    public int areaOfMaxDiagonal(int[][] dimensions) {
        int maxDiaSq = 0;
        int maxArea = 0;
        for (int[] dim : dimensions) {
            int l = dim[0];
            int w = dim[1];
            int diaSq = l * l + w * w;
            int area = l * w;
            if (diaSq > maxDiaSq) {
                maxDiaSq = diaSq;
                maxArea = area;
            } else if (diaSq == maxDiaSq) {
                maxArea = Math.max(maxArea, area);
            }
        }
        return maxArea;
    }
}
```

### 💡 Approach 2: Maximum Area | 100% Beat | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach2.java`](./Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The problem is asking us to find the rectangle with the longest diagonal, and if there are multiple with the same diagonal length, we must choose the one with the largest area.
- The diagonal of a rectangle with length l and width w can be computed using the Pythagoras theorem:
d = sqrt(l^2 + w^2)
- Since the square root function is monotonic (increasing), instead of comparing the actual diagonal lengths, we can simply compare their squared values (l² + w²) to avoid floating-point operations.
**Approach**

<!-- Describe your approach to solving the problem. -->
- For each rectangle, calculate the squared diagonal.
- Track the maximum diagonal encountered.
- If multiple rectangles have the same diagonal, choose the one with the maximum area (l × w).
- Example:dimensions = [[9,3],[8,6]]

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-area-of-longest-diagonal-rectangle/solutions/7122579/)_

```java
import java.util.*;

public class Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach2 {
    public int areaOfMaxDiagonal(int[][] dimensions) {
        int n = dimensions.length;
        int maxArea = 0, maxDiag = 0;

        for (int i = 0; i < n; i++) {
            int l = dimensions[i][0];
            int w = dimensions[i][1];
            int currDiag = l * l + w * w;

            if (currDiag > maxDiag || (currDiag == maxDiag && l * w > maxArea)) {
                maxDiag = currDiag;
                maxArea = l * w;
            }
        }
        return maxArea;
    }
}
```

### 💡 Approach 3: Simple Solution ✅✅ || C++ || Java || Python — [`Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach3.java`](./Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem requires finding the rectangle with the largest diagonal length from a given set of rectangles. If multiple rectangles have the same maximum diagonal, we select the one with the largest area.
The diagonal of a rectangle with sides `l` and `b` can be calculated using the Pythagoras theorem:
**d = √(l² + b²)**

**Approach**

1. Iterate over each rectangle in the given list.
2. For each rectangle:
   - Calculate its diagonal length using the formula: `d = sqrt(l² + b²)`.
   - Compare it with the current maximum diagonal (`maxi`).
   - If this diagonal is larger, update `maxi` and store the area (`l * b`).
   - If the diagonal equals the maximum diagonal found so far, compare areas and take the larger one.
3. Return the maximum area found.

**Complexity**

- **Time complexity:**
  We iterate over all rectangles once, and for each rectangle, the operations (diagonal calculation, comparison) take O(1).
  **Overall: O(n)**, where n is the number of rectangles.

- **Space complexity:**
  We only use a few extra variables for tracking the maximum diagonal and area.
  **Overall: O(1)**

---

**C++ Code**

_Explanation source: [original post](https://leetcode.com/problems/maximum-area-of-longest-diagonal-rectangle/solutions/7123156/)_

```java
import java.util.*;

public class Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach3 {
    public int areaOfMaxDiagonal(int[][] dimensions) {
        double maxi = -1.0;
        int res = 0;
        
        for (int[] rect : dimensions) {
            int l = rect[0], b = rect[1];
            double d = Math.sqrt((double)l * l + (double)b * b);
            
            if (d > maxi) {
                maxi = d;
                res = l * b;
            } else if (d == maxi) {
                res = Math.max(res, l * b);
            }
        }
        
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3000_maximum_area_of_longest_diagonal_rectangle/java/Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach1Test.java)
- [`Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3000_maximum_area_of_longest_diagonal_rectangle/java/Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach2Test.java)
- [`Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3000_maximum_area_of_longest_diagonal_rectangle/java/Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
