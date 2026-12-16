<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2511 — Maximum Enemy Forts That Can Be Captured

### *Sliding Window & Two Pointers · Array, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2511** | 🟢 Easy | Array, Two Pointers | [`Solution2511_MaximumEnemyFortsThatCanBeCaptured.java`](./Solution2511_MaximumEnemyFortsThatCanBeCaptured.java) | [Open Problem](https://leetcode.com/problems/maximum-enemy-forts-that-can-be-captured/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `forts` of length `n` representing the positions of several forts. `forts[i]` can be `-1`, `0`, or `1` where:

  * `-1` represents there is **no fort** at the `i^th` position.
  * `0` indicates there is an **enemy** fort at the `i^th` position.
  * `1` indicates the fort at the `i^th` the position is under your command.



Now you have decided to move your army from one of your forts at position `i` to an empty position `j` such that:

  * `0 <= i, j <= n - 1`
  * The army travels over enemy forts **only**. Formally, for all `k` where `min(i,j) < k < max(i,j)`, `forts[k] == 0.`



While moving the army, all the enemy forts that come in the way are **captured**.

Return _the**maximum** number of enemy forts that can be captured_. In case it is **impossible** to move your army, or you do not have any fort under your command, return `0` _._

**Example 1:**
    
    
    **Input:** forts = [1,0,0,-1,0,0,0,0,1]
    **Output:** 4
    **Explanation:**
    - Moving the army from position 0 to position 3 captures 2 enemy forts, at 1 and 2.
    - Moving the army from position 8 to position 3 captures 4 enemy forts.
    Since 4 is the maximum number of enemy forts that can be captured, we return 4.
    

**Example 2:**
    
    
    **Input:** forts = [0,0,1,-1]
    **Output:** 0
    **Explanation:** Since no enemy fort can be captured, 0 is returned.
    

**Constraints:**

  * `1 <= forts.length <= 1000`
  * `-1 <= forts[i] <= 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy | Beats 100% | Java — [`Solution2511_MaximumEnemyFortsThatCanBeCaptured.java`](./Solution2511_MaximumEnemyFortsThatCanBeCaptured.java)

#### 📝 Explanation

**Approach**

- Variable `max` tracks the maximum number of captured forts
- Variable `prev` tracks the index of the last seen non-zero fort initialized to `-1`
- Iterate through each index `i` in `forts`
	- If `forts[i]` is not `0` it means we found an army (`1`) or an empty position (`-1`)
		- If `prev` is not `-1` and `forts[prev] + forts[i] == 0` the two endpoints are opposites (one is `1` and the other is `-1`) meaning we have a valid capture range
			- Calculate `dist` as `i - prev - 1` the number of enemy forts  (`0`) between the two endpoints
			- Update `max` if `dist` is greater than the current `max`
		- Update `prev` to `i` to mark the current position as the last seen non-zero fort
- Return `max` as the result

**Complexity**

- Time complexity:
O(n) - We traverse each element in `forts` exactly once

- Space complexity:
O(1) - No extra space is used

_Explanation source: [original post](https://leetcode.com/problems/maximum-enemy-forts-that-can-be-captured/solutions/8124268/)_

```java
import java.util.*;

public class Solution2511_MaximumEnemyFortsThatCanBeCaptured {
    public int captureForts(int[] forts) {
        int max = 0;
        int prev = -1;

        for (int i = 0; i < forts.length; i++) {

            if (forts[i] != 0) {
                if (prev != -1 && forts[prev] + forts[i] == 0) {
                    int dist = i - prev - 1;
                    max = max < dist ? dist : max;
                }
                prev = i;
            }
        }

        return max;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2511_MaximumEnemyFortsThatCanBeCapturedTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_2511_maximum_enemy_forts_that_can_be_captured/java/Solution2511_MaximumEnemyFortsThatCanBeCapturedTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
