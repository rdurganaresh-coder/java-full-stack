<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3168 — Minimum Number of Chairs in a Waiting Room

### *Strings · String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3168** | 🟢 Easy | String, Simulation | [`Solution3168_MinimumNumberOfChairsInAWaitingRoom.java`](./Solution3168_MinimumNumberOfChairsInAWaitingRoom.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-chairs-in-a-waiting-room/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`. Simulate events at each second `i`:

  * If `s[i] == 'E'`, a person enters the waiting room and takes one of the chairs in it.
  * If `s[i] == 'L'`, a person leaves the waiting room, freeing up a chair.



Return the **minimum** number of chairs needed so that a chair is available for every person who enters the waiting room given that it is initially **empty**.

**Example 1:**

**Input:** s = "EEEEEEE"

**Output:** 7

**Explanation:**

After each second, a person enters the waiting room and no person leaves it. Therefore, a minimum of 7 chairs is needed.

**Example 2:**

**Input:** s = "ELELEEL"

**Output:** 2

**Explanation:**

Let's consider that there are 2 chairs in the waiting room. The table below shows the state of the waiting room at each second.

Second | Event | People in the Waiting Room | Available Chairs  
---|---|---|---  
0 | Enter | 1 | 1  
1 | Leave | 0 | 2  
2 | Enter | 1 | 1  
3 | Leave | 0 | 2  
4 | Enter | 1 | 1  
5 | Enter | 2 | 0  
6 | Leave | 1 | 1  
  
**Example 3:**

**Input:** s = "ELEELEELLL"

**Output:** 3

**Explanation:**

Let's consider that there are 3 chairs in the waiting room. The table below shows the state of the waiting room at each second.

Second | Event | People in the Waiting Room | Available Chairs  
---|---|---|---  
0 | Enter | 1 | 2  
1 | Leave | 0 | 3  
2 | Enter | 1 | 2  
3 | Enter | 2 | 1  
4 | Leave | 1 | 2  
5 | Enter | 2 | 1  
6 | Enter | 3 | 0  
7 | Leave | 2 | 1  
8 | Leave | 1 | 2  
9 | Leave | 0 | 3  
  
**Constraints:**

  * `1 <= s.length <= 50`
  * `s` consists only of the letters `'E'` and `'L'`.
  * `s` represents a valid sequence of entries and exits.

---

## ☕ Java Solutions

### 💡 Approach 1: SIMPLE IF-ELSE SOLUTION ||PYTHON||JAVA||C++||BEATS 100% — [`Solution3168_MinimumNumberOfChairsInAWaitingRoom.java`](./Solution3168_MinimumNumberOfChairsInAWaitingRoom.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Each 'E' represents a person entering the waiting room, while each 'L' represents a person leaving.

We want to calculate the minimum number of chairs needed. When a person leaves the room, a chair becomes available, so we do not need an additional chair when a new person enters.

So we only update the number of chairs needed if the available chairs are less than the number of people currently in the waiting room.

Therefore, the minimum number of chairs required is always equal to the maximum number of people present in the room at any point in time.
**Approach**

<!-- Describe your approach to solving the problem. -->
We maintain two variables:

people → current number of people inside the room.
chairs → minimum chairs required so far.

If the event is 'E', a person enters, so increment people.
If the event is 'L', a person leaves, so decrement people.
If the current number of people exceeds the number of available chairs, add a new chair.

At the end, chairs stores the minimum number of chairs required.

EXAMPLE
**Example Walkthrough**

For `s = "ELELEEL"`:

| Time (i) | Event | People | Chairs Needed |
|----------|-------|--------|---------------|
| 0 | E | 1 | 1 |
| 1 | L | 0 | 1 |
| 2 | E | 1 | 1 |
| 3 | L | 0 | 1 |
| 4 | E | 1 | 1 |
| 5 | E | 2 | 2 |
| 6 | L | 1 | 2 |

**Therefore, minimum chairs required = 2**

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
        O(N)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
        O(1)

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-chairs-in-a-waiting-room/solutions/8314934/)_

```java
import java.util.*;

public class Solution3168_MinimumNumberOfChairsInAWaitingRoom {
    public int minimumChairs(String s) {
        int chair=0;
        int people=0;
        for(char ch:s.toCharArray()){
            if(ch=='E'){
                people+=1;
                if(chair < people){
                    chair+=1;
                }
            }
            else{
                people-=1;
            }
        }
        return chair;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3168_MinimumNumberOfChairsInAWaitingRoomTest.java`](../../../../../../test/java/leetcode/strings/lc_3168_minimum_number_of_chairs_in_a_waiting_room/java/Solution3168_MinimumNumberOfChairsInAWaitingRoomTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
