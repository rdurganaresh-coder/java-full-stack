<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #957 — Prison Cells After N Days

### *Bit Manipulation & Math · Array, Hash Table, Math, Bit Manipulation, Floyd's Cycle Finding Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#957** | 🟡 Medium | Array, Hash Table, Math, Bit Manipulation, Floyd's Cycle Finding Algorithm | [`Solution0957_PrisonCellsAfterNDays.java`](./Solution0957_PrisonCellsAfterNDays.java) | [Open Problem](https://leetcode.com/problems/prison-cells-after-n-days/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `8` prison cells in a row and each cell is either occupied or vacant.

Each day, whether the cell is occupied or vacant changes according to the following rules:

  * If a cell has two adjacent neighbors that are both occupied or both vacant, then the cell becomes occupied.
  * Otherwise, it becomes vacant.



**Note** that because the prison is a row, the first and the last cells in the row can't have two adjacent neighbors.

You are given an integer array `cells` where `cells[i] == 1` if the `i^th` cell is occupied and `cells[i] == 0` if the `i^th` cell is vacant, and you are given an integer `n`.

Return the state of the prison after `n` days (i.e., `n` such changes described above).

**Example 1:**
    
    
    **Input:** cells = [0,1,0,1,1,0,0,1], n = 7
    **Output:** [0,0,1,1,0,0,0,0]
    **Explanation:** The following table summarizes the state of the prison on each day:
    Day 0: [0, 1, 0, 1, 1, 0, 0, 1]
    Day 1: [0, 1, 1, 0, 0, 0, 0, 0]
    Day 2: [0, 0, 0, 0, 1, 1, 1, 0]
    Day 3: [0, 1, 1, 0, 0, 1, 0, 0]
    Day 4: [0, 0, 0, 0, 0, 1, 0, 0]
    Day 5: [0, 1, 1, 1, 0, 1, 0, 0]
    Day 6: [0, 0, 1, 0, 1, 1, 0, 0]
    Day 7: [0, 0, 1, 1, 0, 0, 0, 0]
    

**Example 2:**
    
    
    **Input:** cells = [1,0,0,1,0,0,1,0], n = 1000000000
    **Output:** [0,0,1,1,1,1,1,0]
    

**Constraints:**

  * `cells.length == 8`
  * `cells[i]` is either `0` or `1`.
  * `1 <= n <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy to understand — [`Solution0957_PrisonCellsAfterNDays.java`](./Solution0957_PrisonCellsAfterNDays.java)

#### 📝 Explanation

**Intuition**

The prison state evolves deterministically and there are only finitely many possible states.

Because the two end cells always become 0, the only degrees of freedom are the middle 6 cells → at most `64` distinct states

**Approach**

`HashSet<String> seen` stores string representations of states we have already seen.

`hasCycle` flags that we detected a repeat.

`cycleLength` counts how many distinct states we added to `seen`

When a cycle was detected , reduce the remaining number of days by
`n = n % cycleLength`. This keeps only the remainder days we still need to simulate.

Call `return prisonAfterNDays(cells, n)` — recursively simulate the (now much smaller) remaining n days starting from the current cells state and return the result.

Note: if n becomes 0 after the modulus, the recursive call will immediately return `cells` because the for loop won't run.

**Complexity**

- Time complexity:
O(1) since the cycle always can be detected at most after 64 states.

- Space complexity:
O(1) since the size of array is only 8.

_Explanation source: [original post](https://leetcode.com/problems/prison-cells-after-n-days/solutions/7239387/)_

```java
import java.util.*;

public class Solution0957_PrisonCellsAfterNDays {
    public int[] prisonAfterNDays(int[] cells, int n) {
        HashSet<String> seen = new HashSet<>();
        boolean hasCycle = false;
        int cycleLength = 0;

        for (int i = 0; i < n; i++) {
            int[] next = new int[8];
            for (int j = 1; j < 7; j++) {
                next[j] = (cells[j - 1] == cells[j + 1]) ? 1 : 0;
            }
            String state = Arrays.toString(next);
            if (seen.contains(state)) { 
                hasCycle = true;
                break;
            } else {
                seen.add(state);
                cycleLength++;
            }
            cells = next;
        }

        if (hasCycle) {
            n = n % cycleLength;
            return prisonAfterNDays(cells, n);
        }
        return cells;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0957_PrisonCellsAfterNDaysTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0957_prison_cells_after_n_days/java/Solution0957_PrisonCellsAfterNDaysTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
