<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #495 — Teemo Attacking

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#495** | 🟢 Easy | Array, Simulation | [`Solution0495_TeemoAttacking_Approach1.java`](./Solution0495_TeemoAttacking_Approach1.java) · [`Solution0495_TeemoAttacking_Approach2.java`](./Solution0495_TeemoAttacking_Approach2.java) | [Open Problem](https://leetcode.com/problems/teemo-attacking/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Our hero Teemo is attacking an enemy Ashe with poison attacks! When Teemo attacks Ashe, Ashe gets poisoned for a exactly `duration` seconds. More formally, an attack at second `t` will mean Ashe is poisoned during the **inclusive** time interval `[t, t + duration - 1]`. If Teemo attacks again **before** the poison effect ends, the timer for it is **reset** , and the poison effect will end `duration` seconds after the new attack.

You are given a **non-decreasing** integer array `timeSeries`, where `timeSeries[i]` denotes that Teemo attacks Ashe at second `timeSeries[i]`, and an integer `duration`.

Return _the**total** number of seconds that Ashe is poisoned_.

**Example 1:**
    
    
    **Input:** timeSeries = [1,4], duration = 2
    **Output:** 4
    **Explanation:** Teemo's attacks on Ashe go as follows:
    - At second 1, Teemo attacks, and Ashe is poisoned for seconds 1 and 2.
    - At second 4, Teemo attacks, and Ashe is poisoned for seconds 4 and 5.
    Ashe is poisoned for seconds 1, 2, 4, and 5, which is 4 seconds in total.
    

**Example 2:**
    
    
    **Input:** timeSeries = [1,2], duration = 2
    **Output:** 3
    **Explanation:** Teemo's attacks on Ashe go as follows:
    - At second 1, Teemo attacks, and Ashe is poisoned for seconds 1 and 2.
    - At second 2 however, Teemo attacks again and resets the poison timer. Ashe is poisoned for seconds 2 and 3.
    Ashe is poisoned for seconds 1, 2, and 3, which is 3 seconds in total.

**Constraints:**

  * `1 <= timeSeries.length <= 10^4`
  * `0 <= timeSeries[i], duration <= 10^7`
  * `timeSeries` is sorted in **non-decreasing** order.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0495_TeemoAttacking_Approach1.java`](./Solution0495_TeemoAttacking_Approach1.java)

```java
import java.util.*;

public class Solution0495_TeemoAttacking_Approach1 {
  public int findPoisonedDuration(int[] timeSeries, int duration) {
    int n = timeSeries.length;
    if (n == 0) return 0;

    int total = 0;
    for(int i = 0; i < n - 1; ++i)
      total += Math.min(timeSeries[i + 1] - timeSeries[i], duration);
    return total + duration;
  }
}
```

### 💡 Approach 2: 82% beats 👌👌very easy for beginners — [`Solution0495_TeemoAttacking_Approach2.java`](./Solution0495_TeemoAttacking_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
try own logic that fits on the answer like adding something or subtracting it and keeping it in mind about duration .

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->O(n)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/teemo-attacking/solutions/6699493/)_

```java
import java.util.*;

public class Solution0495_TeemoAttacking_Approach2 {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int n = timeSeries.length;
        if(n==0){
            return 0;
        }
        int ans = 0;
        for(int i=0; i<n-1;i++){
            ans = ans + Math.min(duration,timeSeries[i+1]-timeSeries[i]);
        }
        ans += duration ;
        return ans ;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0495_TeemoAttacking_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0495_teemo_attacking/java/Solution0495_TeemoAttacking_Approach1Test.java)
- [`Solution0495_TeemoAttacking_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0495_teemo_attacking/java/Solution0495_TeemoAttacking_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
