<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1997 — First Day Where You Have Been in All the Rooms

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1997** | 🟡 Medium | Array, Dynamic Programming | [`Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms.java`](./Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms.java) | [Open Problem](https://leetcode.com/problems/first-day-where-you-have-been-in-all-the-rooms/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` rooms you need to visit, labeled from `0` to `n - 1`. Each day is labeled, starting from `0`. You will go in and visit one room a day.

Initially on day `0`, you visit room `0`. The **order** you visit the rooms for the coming days is determined by the following **rules** and a given **0-indexed** array `nextVisit` of length `n`:

  * Assuming that on a day, you visit room `i`,
  * if you have been in room `i` an **odd** number of times (**including** the current visit), on the **next** day you will visit a room with a **lower or equal room number** specified by `nextVisit[i]` where `0 <= nextVisit[i] <= i`;
  * if you have been in room `i` an **even** number of times (**including** the current visit), on the **next** day you will visit room `(i + 1) mod n`.



Return _the label of the**first** day where you have been in **all** the rooms_. It can be shown that such a day exists. Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** nextVisit = [0,0]
    **Output:** 2
    **Explanation:**
    - On day 0, you visit room 0. The total times you have been in room 0 is 1, which is odd.
      On the next day you will visit room nextVisit[0] = 0
    - On day 1, you visit room 0, The total times you have been in room 0 is 2, which is even.
      On the next day you will visit room (0 + 1) mod 2 = 1
    - On day 2, you visit room 1. This is the first day where you have been in all the rooms.
    

**Example 2:**
    
    
    **Input:** nextVisit = [0,0,2]
    **Output:** 6
    **Explanation:**
    Your room visiting order for each day is: [0,0,1,0,0,1,2,...].
    Day 6 is the first day where you have been in all the rooms.
    

**Example 3:**
    
    
    **Input:** nextVisit = [0,1,2,0]
    **Output:** 6
    **Explanation:**
    Your room visiting order for each day is: [0,0,1,1,2,2,3,...].
    Day 6 is the first day where you have been in all the rooms.
    

**Constraints:**

  * `n == nextVisit.length`
  * `2 <= n <= 10^5`
  * `0 <= nextVisit[i] <= i`

---

## ☕ Java Solutions

### 💡 Approach 1: Dp with state solution — [`Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms.java`](./Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms.java)

#### 📝 Explanation

This problem falls under DP with state
I find this dp solution to be pretty tricky.
So I took an e.g of 0,0,0,1,1,2,0,0,1
Now the question talks about state so I started to traverse the array and considered both odd and even cnt of room. if you do that
you'll observe that subproblems are repeating.
if nextVisit[i] = 0, it's sf repeatiion from 0.
but for 0< nextvisit[i] < i, you'll obseve that the pattern will repeat itself if you happened to start from 0. so just subtract the odd count of nextVisit[i] and add 1 as you need to consider nextVisit[i] room

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: `O(n)`
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: `O(n*2)`
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/first-day-where-you-have-been-in-all-the-rooms/solutions/6898461/)_

```java
import java.util.*;

public class Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms {
    private final int MOD = 1_000_000_007;
    public int firstDayBeenInAllRooms(int[] nextVisit) {
        int i, n = nextVisit.length;
        long[][] dp = new long[n][2];

        dp[0][0] = 1; // odd
        dp[0][1] = 2; // even

        for(i=1; i<n; i++){
            dp[i][0] = dp[i-1][1]+1;
            dp[i][1] = dp[i][0]+1;
            if (nextVisit[i] < i){
                dp[i][1] = (dp[i][1] + dp[i-1][1] - (nextVisit[i] > 0 ? dp[nextVisit[i]][0] - 1 : 0) + MOD)%MOD; // dp[nextVisit[i]][0] - 1 : exclude the count to reach nextVisit[i] and include the ith room of nextVisit[i].
            }
        }
        return (int)(dp[n-1][0]-1+MOD)%MOD;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1997_FirstDayWhereYouHaveBeenInAllTheRoomsTest.java`](../../../../../../test/java/leetcode/dp/lc_1997_first_day_where_you_have_been_in_all_the_rooms/java/Solution1997_FirstDayWhereYouHaveBeenInAllTheRoomsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
