<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2579 — Count Total Number of Colored Cells

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2579** | 🟡 Medium | Math | [`Solution2579_CountTotalNumberOfColoredCells_Approach1.java`](./Solution2579_CountTotalNumberOfColoredCells_Approach1.java) · [`Solution2579_CountTotalNumberOfColoredCells_Approach2.java`](./Solution2579_CountTotalNumberOfColoredCells_Approach2.java) · [`Solution2579_CountTotalNumberOfColoredCells_Approach3.java`](./Solution2579_CountTotalNumberOfColoredCells_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-total-number-of-colored-cells/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There exists an infinitely large two-dimensional grid of uncolored unit cells. You are given a positive integer `n`, indicating that you must do the following routine for `n` minutes:

  * At the first minute, color **any** arbitrary unit cell blue.
  * Every minute thereafter, color blue **every** uncolored cell that touches a blue cell.



Below is a pictorial representation of the state of the grid after minutes 1, 2, and 3.

![](./images/lc_2579_count_total_number_of_colored_cells_img1.png)

Return _the number of**colored cells** at the end of _`n` _minutes_.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** 1
    **Explanation:** After 1 minute, there is only 1 blue cell, so we return 1.
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** 5
    **Explanation:** After 2 minutes, there are 4 colored cells on the boundary and 1 in the center, so we return 5. 
    

**Constraints:**

  * `1 <= n <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2579_CountTotalNumberOfColoredCells_Approach1.java`](./Solution2579_CountTotalNumberOfColoredCells_Approach1.java)

```java
import java.util.*;

public class Solution2579_CountTotalNumberOfColoredCells_Approach1 {

    public long coloredCells(int n) {
        long numBlueCells = 1;
        int addend = 4;

        // Iterate n - 1 times
        while (--n > 0) {
            // Add and update current multiple of 4
            numBlueCells += addend;
            addend += 4;
        }
        return numBlueCells;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2579_CountTotalNumberOfColoredCells_Approach2.java`](./Solution2579_CountTotalNumberOfColoredCells_Approach2.java)

```java
import java.util.*;

public class Solution2579_CountTotalNumberOfColoredCells_Approach2 {

    public long coloredCells(int n) {
        return 1 + (long) n * (n - 1) * 2;
    }
}
```

### 💡 Approach 3: ✔️ Arithmetic Sequence | Python | C++ |  Java | JS | C# | Go | Swift | Kotlin — [`Solution2579_CountTotalNumberOfColoredCells_Approach3.java`](./Solution2579_CountTotalNumberOfColoredCells_Approach3.java)

#### 📝 Explanation

**Solution**

- **Minute 1:**
    - Only the center cell is colored
    - Total cells: 1
    - Added cells: 0
- **Minute 2:**
    - 4 cells are added around the center
    - Total cells: 5 (1 + 4)
    - Added cells: 4
- **Minute 3:**
    - 8 additional cells are added around the previous region
    - Total cells: 13 (1 + 4 * 3)
    - Added cells: 8
- **Minute 4:**
    - 12 additional cells are added around the previous region
    - Total cells: 25 (1 + 4 * 6)
    - Added cells: 12

---

---

**The pattern of added cells follows an arithmetic sequence:** `4, 8, 12, 16, ...`
  - This sequence can be represented as `4 * (1, 2, 3, 4, ...)`
  - For minute n, the number of added cells is `4 * (n-1)`
  - The total number of added cells is the sum of this sequence: `4 * (1 + 2 + ... + (n-1))`
  - This sum is calculated by the formula: `4 * ((n-1) * n / 2)`

**Therefore, the total number of cells at minute n is:** `1 + 4 * (n * (n-1) / 2)`

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-total-number-of-colored-cells/solutions/6499078/)_

```java
import java.util.*;

public class Solution2579_CountTotalNumberOfColoredCells_Approach3 {
    public long coloredCells(int n) {
        return 1 + 4L * n * (n - 1) / 2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2579_CountTotalNumberOfColoredCells_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2579_count_total_number_of_colored_cells/java/Solution2579_CountTotalNumberOfColoredCells_Approach1Test.java)
- [`Solution2579_CountTotalNumberOfColoredCells_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2579_count_total_number_of_colored_cells/java/Solution2579_CountTotalNumberOfColoredCells_Approach2Test.java)
- [`Solution2579_CountTotalNumberOfColoredCells_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2579_count_total_number_of_colored_cells/java/Solution2579_CountTotalNumberOfColoredCells_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
