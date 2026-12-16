<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #519 — Random Flip Matrix

### *Bit Manipulation & Math · Hash Table, Math, Reservoir Sampling, Randomized*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#519** | 🟡 Medium | Hash Table, Math, Reservoir Sampling, Randomized | [`Solution0519_RandomFlipMatrix.java`](./Solution0519_RandomFlipMatrix.java) | [Open Problem](https://leetcode.com/problems/random-flip-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an `m x n` binary grid `matrix` with all the values set `0` initially. Design an algorithm to randomly pick an index `(i, j)` where `matrix[i][j] == 0` and flips it to `1`. All the indices `(i, j)` where `matrix[i][j] == 0` should be equally likely to be returned.

Optimize your algorithm to minimize the number of calls made to the **built-in** random function of your language and optimize the time and space complexity.

Implement the `Solution` class:

  * `Solution(int m, int n)` Initializes the object with the size of the binary matrix `m` and `n`.
  * `int[] flip()` Returns a random index `[i, j]` of the matrix where `matrix[i][j] == 0` and flips it to `1`.
  * `void reset()` Resets all the values of the matrix to be `0`.



**Example 1:**
    
    
    **Input**
    ["Solution", "flip", "flip", "flip", "reset", "flip"]
    [[3, 1], [], [], [], [], []]
    **Output**
    [null, [1, 0], [2, 0], [0, 0], null, [2, 0]]
    
    **Explanation**
    Solution solution = new Solution(3, 1);
    solution.flip();  // return [1, 0], [0,0], [1,0], and [2,0] should be equally likely to be returned.
    solution.flip();  // return [2, 0], Since [1,0] was returned, [2,0] and [0,0]
    solution.flip();  // return [0, 0], Based on the previously returned indices, only [0,0] can be returned.
    solution.reset(); // All the values are reset to 0 and can be returned.
    solution.flip();  // return [2, 0], [0,0], [1,0], and [2,0] should be equally likely to be returned.
    

**Constraints:**

  * `1 <= m, n <= 10^4`
  * There will be at least one free cell for each call to `flip`.
  * At most `1000` calls will be made to `flip` and `reset`.

---

## ☕ Java Solutions

### 💡 Approach 1: Java : Using HashMap — [`Solution0519_RandomFlipMatrix.java`](./Solution0519_RandomFlipMatrix.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

 Easy Solution
**Complexity**

- Time complexity:
O(1)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/random-flip-matrix/solutions/3131418/)_

```java
import java.util.*;

public class Solution0519_RandomFlipMatrix {

    private final int rows ; 
    private final int cols ;

    private final Random rowIndexGenerator = new Random();
    private final Random colIndexGenerator = new Random();

    private final Map<Integer, Set<Integer>> map = new HashMap<>();

    public Solution0519_RandomFlipMatrix(int m, int n) {
        this.rows = m;
        this.cols = n;
    }
    
    public int[] flip() {
        int rowIndex = rowIndexGenerator.nextInt(this.rows);
        int colIndex = colIndexGenerator.nextInt(this.cols);

        while(map.containsKey(rowIndex) && map.get(rowIndex).contains(colIndex)) {
            // the generated pair is present
            rowIndex = rowIndexGenerator.nextInt(this.rows);
            colIndex = colIndexGenerator.nextInt(this.cols);
        }

        map.computeIfAbsent(rowIndex, _ -> new HashSet<>()).add(colIndex);

        return new int[]{rowIndex, colIndex};
    }
    
    public void reset() {
        map.clear();
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution0519_RandomFlipMatrix(m, n);
 * int[] param_1 = obj.flip();
 * obj.reset();
 */
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0519_RandomFlipMatrixTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0519_random_flip_matrix/java/Solution0519_RandomFlipMatrixTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
