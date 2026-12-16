<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #991 — Broken Calculator

### *Bit Manipulation & Math · Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#991** | 🟡 Medium | Math, Greedy | [`Solution0991_BrokenCalculator_Approach1.java`](./Solution0991_BrokenCalculator_Approach1.java) · [`Solution0991_BrokenCalculator_Approach2.java`](./Solution0991_BrokenCalculator_Approach2.java) | [Open Problem](https://leetcode.com/problems/broken-calculator/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a broken calculator that has the integer `startValue` on its display initially. In one operation, you can:

  * multiply the number on display by `2`, or
  * subtract `1` from the number on display.



Given two integers `startValue` and `target`, return _the minimum number of operations needed to display_`target` _on the calculator_.

**Example 1:**
    
    
    **Input:** startValue = 2, target = 3
    **Output:** 2
    **Explanation:** Use double operation and then decrement operation {2 -> 4 -> 3}.
    

**Example 2:**
    
    
    **Input:** startValue = 5, target = 8
    **Output:** 2
    **Explanation:** Use decrement and then double {5 -> 4 -> 8}.
    

**Example 3:**
    
    
    **Input:** startValue = 3, target = 10
    **Output:** 3
    **Explanation:** Use double, decrement and double {3 -> 6 -> 5 -> 10}.
    

**Constraints:**

  * `1 <= startValue, target <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0991_BrokenCalculator_Approach1.java`](./Solution0991_BrokenCalculator_Approach1.java)

```java
import java.util.*;

public class Solution0991_BrokenCalculator_Approach1 {
    public int brokenCalc(int startValue, int target) {
        int ans = 0;
        while (target > startValue) {
            ans++;
            if (target % 2 == 1)
                target++;
            else
                target /= 2;
        }

        return ans + startValue - target;
    }
}
```

### 💡 Approach 2: Broken Calculator — Greedy Reverse Simulation in Java — [`Solution0991_BrokenCalculator_Approach2.java`](./Solution0991_BrokenCalculator_Approach2.java)

#### 📝 Explanation

**Intuition**

Instead of moving forward from `startValue` to `target`, which involves many branching choices,
we think **in reverse** — from `target` back to `startValue`.

When we move backward:
- The reverse of multiplying by 2 is dividing by 2 (if the number is even).
- The reverse of subtracting 1 is adding 1 (if the number is odd).

By repeatedly applying these reverse operations, we can quickly reduce `target` until it becomes less than or equal to `startValue`.
Finally, if `target` is smaller than `startValue`, we can cover the remaining gap by simply subtracting `1` in the forward direction `(startValue - target)` times.

**Approach**

1. Initialize a counter `c = 0` for the number of operations.
2. While `target > startValue`:
   - If `target` is even, divide it by 2 (`target /= 2`).
   - If `target` is odd, add 1 (`target += 1`).
   - Increment the counter `c` after each operation.
3. Once `target <= startValue`, the remaining difference `(startValue - target)` represents how many `-1` operations are still needed.
4. Return the total operations:
   `c + (startValue - target)`.

This greedy reverse approach guarantees the minimum number of steps, as dividing by 2 reduces the number faster than subtracting sequentially.
**Complexity**

- Time complexity:
O(log(target - startValue))
  Each division by 2 reduces `target` roughly by half, so the loop runs logarithmically with respect to `target`.

- Space complexity:
 O(1)
  We only use a few integer variables; no extra data structures are needed.

_Explanation source: [original post](https://leetcode.com/problems/broken-calculator/solutions/7290946/)_

```java
import java.util.*;

public class Solution0991_BrokenCalculator_Approach2 {
    public int brokenCalc(int startValue, int target) {
        int c = 0;
        while(target > startValue){
            if(target % 2 == 0){
                target /= 2;
            }
            else{
                target += 1;
            }
            c += 1;
        }
        // agar target equal hogya start ke to no prblm but if chota hogya  to hume extra step chaiye startvalue ko target ke equal karne ko 
        return c+(startValue-target);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0991_BrokenCalculator_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0991_broken_calculator/java/Solution0991_BrokenCalculator_Approach1Test.java)
- [`Solution0991_BrokenCalculator_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0991_broken_calculator/java/Solution0991_BrokenCalculator_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
