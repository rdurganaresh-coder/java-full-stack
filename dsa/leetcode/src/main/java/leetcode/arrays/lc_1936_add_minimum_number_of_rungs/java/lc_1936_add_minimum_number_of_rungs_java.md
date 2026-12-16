<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1936 — Add Minimum Number of Rungs

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1936** | 🟡 Medium | Array, Greedy | [`Solution1936_AddMinimumNumberOfRungs_Approach1.java`](./Solution1936_AddMinimumNumberOfRungs_Approach1.java) · [`Solution1936_AddMinimumNumberOfRungs_Approach2.java`](./Solution1936_AddMinimumNumberOfRungs_Approach2.java) | [Open Problem](https://leetcode.com/problems/add-minimum-number-of-rungs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **strictly increasing** integer array `rungs` that represents the **height** of rungs on a ladder. You are currently on the **floor** at height `0`, and you want to reach the last rung.

You are also given an integer `dist`. You can only climb to the next highest rung if the distance between where you are currently at (the floor or on a rung) and the next rung is **at most** `dist`. You are able to insert rungs at any positive **integer** height if a rung is not already there.

Return _the**minimum** number of rungs that must be added to the ladder in order for you to climb to the last rung._

**Example 1:**
    
    
    **Input:** rungs = [1,3,5,10], dist = 2
    **Output:** 2
    **Explanation:** You currently cannot reach the last rung.
    Add rungs at heights 7 and 8 to climb this ladder. 
    The ladder will now have rungs at [1,3,5,_7_ ,_8_ ,10].
    

**Example 2:**
    
    
    **Input:** rungs = [3,6,8,10], dist = 3
    **Output:** 0
    **Explanation:**
    This ladder can be climbed without adding additional rungs.
    

**Example 3:**
    
    
    **Input:** rungs = [3,4,6,7], dist = 2
    **Output:** 1
    **Explanation:**
    You currently cannot reach the first rung from the ground.
    Add a rung at height 1 to climb this ladder.
    The ladder will now have rungs at [_1_ ,3,4,6,7].
    

**Constraints:**

  * `1 <= rungs.length <= 10^5`
  * `1 <= rungs[i] <= 10^9`
  * `1 <= dist <= 10^9`
  * `rungs` is **strictly increasing**.

---

## ☕ Java Solutions

### 💡 Approach 1: [Java] Easy 100% solution — [`Solution1936_AddMinimumNumberOfRungs_Approach1.java`](./Solution1936_AddMinimumNumberOfRungs_Approach1.java)

```java
import java.util.*;

public class Solution1936_AddMinimumNumberOfRungs_Approach1 {
    public int addRungs(final int[] rungs, final int dist) {
        int curr = 0, added = 0;

        for(final int rung : rungs) {
            final int d = rung - curr;

            added += (d - 1) / dist;

            curr = rung;
        }

        return added;
    }
}
```

### 💡 Approach 2: Mohan's Solution🔥|| Greedy Gap Filling Approach 100%🔥 — [`Solution1936_AddMinimumNumberOfRungs_Approach2.java`](./Solution1936_AddMinimumNumberOfRungs_Approach2.java)

#### 📝 Explanation

**Intuition**

We are given ladder rungs at certain heights and a maximum climbing distance `dist`.
We need to ensure that the gap between consecutive reachable positions does not exceed `dist`.

Key idea:
- If the gap between current position and next rung is greater than `dist`,
  we must insert extra rungs in between.
- The number of rungs needed depends on how large the gap is.

Formula insight:
- For a gap = (next - current),
- Required extra rungs = (gap - 1) / dist

---

**Approach**

1. Start from ground level (`curr = 0`).
2. Traverse each rung:
   - If the gap between current and next rung > dist:
     - Calculate how many rungs are needed using:
       `(rungs[i] - curr - 1) / dist`
     - Add it to the answer.
   - Move `curr` to the current rung.
3. Return the total added rungs.

---

**Complexity**

- Time complexity: O(n)
  Each rung is processed once.

- Space complexity: O(1)
  Only constant variables are used.

---

_Explanation source: [original post](https://leetcode.com/problems/add-minimum-number-of-rungs/solutions/7707504/)_

```java
import java.util.*;

public class Solution1936_AddMinimumNumberOfRungs_Approach2 {
    public int addRungs(int[] rungs, int dist) {
        int curr=0,ans=0;
        for(int i=0;i<rungs.length;i++){
            if((rungs[i]-curr)>dist){
                int val=(rungs[i]-curr-1)/dist;
                ans+=val;
            }
            curr=rungs[i];
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1936_AddMinimumNumberOfRungs_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1936_add_minimum_number_of_rungs/java/Solution1936_AddMinimumNumberOfRungs_Approach1Test.java)
- [`Solution1936_AddMinimumNumberOfRungs_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1936_add_minimum_number_of_rungs/java/Solution1936_AddMinimumNumberOfRungs_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
