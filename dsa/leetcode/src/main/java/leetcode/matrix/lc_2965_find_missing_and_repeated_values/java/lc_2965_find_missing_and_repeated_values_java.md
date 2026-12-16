<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2965 — Find Missing and Repeated Values

### *Matrices & Grids · Array, Hash Table, Math, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2965** | 🟢 Easy | Array, Hash Table, Math, Matrix | [`Solution2965_FindMissingAndRepeatedValues_Approach1.java`](./Solution2965_FindMissingAndRepeatedValues_Approach1.java) · [`Solution2965_FindMissingAndRepeatedValues_Approach2.java`](./Solution2965_FindMissingAndRepeatedValues_Approach2.java) · [`Solution2965_FindMissingAndRepeatedValues_Approach3.java`](./Solution2965_FindMissingAndRepeatedValues_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-missing-and-repeated-values/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 2D integer matrix `grid` of size `n * n` with values in the range `[1, n^2]`. Each integer appears **exactly once** except `a` which appears **twice** and `b` which is **missing**. The task is to find the repeating and missing numbers `a` and `b`.

Return _a**0-indexed** integer array _`ans` _of size_`2` _where_`ans[0]`_equals to_`a` _and_`ans[1]`_equals to_`b` _._

**Example 1:**
    
    
    **Input:** grid = [[1,3],[2,2]]
    **Output:** [2,4]
    **Explanation:** Number 2 is repeated and number 4 is missing so the answer is [2,4].
    

**Example 2:**
    
    
    **Input:** grid = [[9,1,7],[8,9,2],[3,4,6]]
    **Output:** [9,5]
    **Explanation:** Number 9 is repeated and number 5 is missing so the answer is [9,5].
    

**Constraints:**

  * `2 <= n == grid.length == grid[i].length <= 50`
  * `1 <= grid[i][j] <= n * n`
  * For all `x` that `1 <= x <= n * n` there is exactly one `x` that is not equal to any of the grid members.
  * For all `x` that `1 <= x <= n * n` there is exactly one `x` that is equal to exactly two of the grid members.
  * For all `x` that `1 <= x <= n * n` except two of them there is exactly one pair of `i, j` that `0 <= i, j <= n - 1` and `grid[i][j] == x`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2965_FindMissingAndRepeatedValues_Approach1.java`](./Solution2965_FindMissingAndRepeatedValues_Approach1.java)

```java
import java.util.*;

public class Solution2965_FindMissingAndRepeatedValues_Approach1 {

    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int n = grid.length;
        int missing = -1, repeat = -1;

        // Store frequency of each number in the grid
        Map<Integer, Integer> freq = new HashMap<>();
        for (int[] row : grid) {
            for (int num : row) {
                freq.put(num, freq.getOrDefault(num, 0) + 1);
            }
        }

        // Check numbers from 1 to n^2 to find missing and repeated values
        for (int num = 1; num <= n * n; num++) {
            if (!freq.containsKey(num)) {
                missing = num; // Number not present in grid
            } else if (freq.get(num) == 2) {
                repeat = num; // Number appears twice
            }
        }

        return new int[] { repeat, missing };
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2965_FindMissingAndRepeatedValues_Approach2.java`](./Solution2965_FindMissingAndRepeatedValues_Approach2.java)

```java
import java.util.*;

public class Solution2965_FindMissingAndRepeatedValues_Approach2 {

    public int[] findMissingAndRepeatedValues(int[][] grid) {
        long sum = 0, sqrSum = 0;
        long n = grid.length;
        long total = n * n;

        // Calculate actual sum and squared sum from grid
        for (int row = 0; row < n; ++row) {
            for (int col = 0; col < n; ++col) {
                sum += grid[row][col];
                sqrSum += (long) grid[row][col] * grid[row][col];
            }
        }

        // Calculate differences from expected sums
        // Expected sum: n(n+1)/2, Expected square sum: n(n+1)(2n+1)/6
        long sumDiff = sum - (total * (total + 1)) / 2;
        long sqrDiff = sqrSum - (total * (total + 1) * (2 * total + 1)) / 6;

        // Using math: If x is repeated and y is missing
        // sumDiff = x - y
        // sqrDiff = x² - y²
        int repeat = (int) (sqrDiff / sumDiff + sumDiff) / 2;
        int missing = (int) (sqrDiff / sumDiff - sumDiff) / 2;

        return new int[] { repeat, missing };
    }
}
```

### 💡 Approach 3: ✔️ Counting & Math | Python | C++ | Java | JS | C# | Go | Swift — [`Solution2965_FindMissingAndRepeatedValues_Approach3.java`](./Solution2965_FindMissingAndRepeatedValues_Approach3.java)

#### 📝 Explanation

**📚 Solution 1 (Counting)**

**Intuition**

The key insight is that we can use a **counting approach**. If we count the frequency of each number, the one **with frequency 2** is our **repeated number**, and the one **with frequency 0** is our **missing number**.

**Approach**

1. Calculate the total number of elements expected (n²)
2. Create a frequency counter for numbers 1 to n²
3. Iterate through the grid and count the occurrences of each number
4. Identify the number that appears twice (frequency = 2) as 'a'
5. Identify the number that is missing (frequency = 0) as 'b'
6. Return [a, b]

**Complexity**

- Time complexity: O(n²)

- Space complexity: O(n²)

**📚 Solution 2 (Math)**

**Intuition**

We can use **math** to solve this problem with O(1) memory. The key insight is that we can use **sum and sum of squares** to identify the repeated and missing values without counting frequencies.

**Approach**

Let's consider the mathematical relationships:
  1. Let S be the sum of all numbers from 1 to n²
  2. Let P be the sum of squares of all numbers from 1 to n²
  3. Let S' be the actual sum of the grid elements
  4. Let P' be the actual sum of squares of the grid elements

The differences between these values can help us identify the repeated number `a` and the missing number `b`:
  - S' - S = a - b (difference between actual sum and expected sum)
  - P' - P = a² - b² = (a - b) * (a + b) (difference between actual sum of squares and expected sum of squares)

**Now from these two equations, we can find `a` and `b`.**

**Complexity**

- Time complexity: O(n²)

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/find-missing-and-repeated-values/solutions/6503987/)_

```java
import java.util.*;

public class Solution2965_FindMissingAndRepeatedValues_Approach3 {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int n = grid.length;
        int size = n * n;
        int[] count = new int[size + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                count[grid[i][j]]++;
            }
        }

        int a = -1, b = -1;

        for (int num = 1; num <= size; num++) {
            if (count[num] == 2) {
                a = num;
            } else if (count[num] == 0) {
                b = num;
            }
        }

        return new int[]{a, b};
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2965_FindMissingAndRepeatedValues_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2965_find_missing_and_repeated_values/java/Solution2965_FindMissingAndRepeatedValues_Approach1Test.java)
- [`Solution2965_FindMissingAndRepeatedValues_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2965_find_missing_and_repeated_values/java/Solution2965_FindMissingAndRepeatedValues_Approach2Test.java)
- [`Solution2965_FindMissingAndRepeatedValues_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_2965_find_missing_and_repeated_values/java/Solution2965_FindMissingAndRepeatedValues_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
