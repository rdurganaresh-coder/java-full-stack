<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #754 — Reach a Number

### *Binary Search · Math, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#754** | 🟡 Medium | Math, Binary Search | [`Solution0754_ReachANumber_Approach1.java`](./Solution0754_ReachANumber_Approach1.java) · [`Solution0754_ReachANumber_Approach2.java`](./Solution0754_ReachANumber_Approach2.java) | [Open Problem](https://leetcode.com/problems/reach-a-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are standing at position `0` on an infinite number line. There is a destination at position `target`.

You can make some number of moves `numMoves` so that:

  * On each move, you can either go left or right.
  * During the `i^th` move (starting from `i == 1` to `i == numMoves`), you take `i` steps in the chosen direction.



Given the integer `target`, return _the**minimum** number of moves required (i.e., the minimum _`numMoves` _) to reach the destination_.

**Example 1:**
    
    
    **Input:** target = 2
    **Output:** 3
    **Explanation:**
    On the 1^st move, we step from 0 to 1 (1 step).
    On the 2^nd move, we step from 1 to -1 (2 steps).
    On the 3^rd move, we step from -1 to 2 (3 steps).
    

**Example 2:**
    
    
    **Input:** target = 3
    **Output:** 2
    **Explanation:**
    On the 1^st move, we step from 0 to 1 (1 step).
    On the 2^nd move, we step from 1 to 3 (2 steps).
    

**Constraints:**

  * `-10^9 <= target <= 10^9`
  * `target != 0`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0754_ReachANumber_Approach1.java`](./Solution0754_ReachANumber_Approach1.java)

```java
import java.util.*;

public class Solution0754_ReachANumber_Approach1 {
    public int reachNumber(int target) {
        target = Math.abs(target);
        int k = 0;
        while (target > 0)
            target -= ++k;
        return target % 2 == 0 ? k : k + 1 + k%2;
    }
}
```

### 💡 Approach 2: Binary Search solution beats 100% easy to understand JAVA — [`Solution0754_ReachANumber_Approach2.java`](./Solution0754_ReachANumber_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/reach-a-number/solutions/6708249/)_

```java
import java.util.*;

public class Solution0754_ReachANumber_Approach2 {
    public int reachNumber(int target) {
//         // target = Math.abs(target); // We only care about the absolute value
//         // int sum = 0;
//         // int steps = 0;

//         // while (sum < target || (sum - target) % 2 != 0) {
//         //     steps++;
//         //     sum += steps;
//         // }

//         // return steps;

        // Optimised approach

        target = Math.abs(target);
        int start = 0, end = target; 
        while (start < end) {
            int mid = start + (end - start) / 2;
            long sum = ((long) mid * (mid + 1)) / 2; 
            if (sum < target) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }
        int n = end;
        long sum = ((long) n * (n + 1)) / 2;
        
        while ((sum - target) % 2 != 0) {
            n++;
            sum += n;
        }
        
        return n;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0754_ReachANumber_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0754_reach_a_number/java/Solution0754_ReachANumber_Approach1Test.java)
- [`Solution0754_ReachANumber_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0754_reach_a_number/java/Solution0754_ReachANumber_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
