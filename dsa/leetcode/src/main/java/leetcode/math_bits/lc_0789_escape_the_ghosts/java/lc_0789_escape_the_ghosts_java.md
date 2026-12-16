<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #789 — Escape The Ghosts

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#789** | 🟡 Medium | Array, Math | [`Solution0789_EscapeTheGhosts_Approach1.java`](./Solution0789_EscapeTheGhosts_Approach1.java) · [`Solution0789_EscapeTheGhosts_Approach2.java`](./Solution0789_EscapeTheGhosts_Approach2.java) | [Open Problem](https://leetcode.com/problems/escape-the-ghosts/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are playing a simplified PAC-MAN game on an infinite 2-D grid. You start at the point `[0, 0]`, and you are given a destination point `target = [x_target, y_target]` that you are trying to get to. There are several ghosts on the map with their starting positions given as a 2D array `ghosts`, where `ghosts[i] = [x_i, y_i]` represents the starting position of the `i^th` ghost. All inputs are **integral coordinates**.

Each turn, you and all the ghosts may independently choose to either **move 1 unit** in any of the four cardinal directions: north, east, south, or west, or **stay still**. All actions happen **simultaneously**.

You escape if and only if you can reach the target **before** any ghost reaches you. If you reach any square (including the target) at the **same time** as a ghost, it **does not** count as an escape.

Return `true` _if it is possible to escape regardless of how the ghosts move, otherwise return_`false` _._

**Example 1:**
    
    
    **Input:** ghosts = [[1,0],[0,3]], target = [0,1]
    **Output:** true
    **Explanation:** You can reach the destination (0, 1) after 1 turn, while the ghosts located at (1, 0) and (0, 3) cannot catch up with you.
    

**Example 2:**
    
    
    **Input:** ghosts = [[1,0]], target = [2,0]
    **Output:** false
    **Explanation:** You need to reach the destination (2, 0), but the ghost at (1, 0) lies between you and the destination.
    

**Example 3:**
    
    
    **Input:** ghosts = [[2,0]], target = [1,0]
    **Output:** false
    **Explanation:** The ghost can reach the target at the same time as you.
    

**Constraints:**

  * `1 <= ghosts.length <= 100`
  * `ghosts[i].length == 2`
  * `-10^4 <= x_i, y_i <= 10^4`
  * There can be **multiple ghosts** in the same location.
  * `target.length == 2`
  * `-10^4 <= x_target, y_target <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Beginner-friendly, Java Solution, Beats 100% — [`Solution0789_EscapeTheGhosts_Approach1.java`](./Solution0789_EscapeTheGhosts_Approach1.java)

#### 📝 Explanation

**Intuition**

The key observation is that movement happens in a grid where the shortest path between two points is the Manhattan Distance.

You start from (0, 0) and want to reach target.
Ghosts can also move optimally toward the target.
If any ghost can reach the target before or at the same time as you, you will be caught.

So instead of simulating movement, we just compare distances:

Your distance → |tx - 0| + |ty - 0|
Ghost's distance → |gx - tx| + |gy - ty|

If your distance is strictly less than all ghost distances, you can escape.

**Approach**

1. Extract target coordinates (tx, ty).
2. Compute your Manhattan distance from (0,0) to target.
3. Iterate over all ghosts:
    - Compute each ghost's Manhattan distance to target.
    - Track the minimum ghost distance.
4. If your distance is less than the minimum ghost distance, return true.
5. Otherwise, return false.

**Complexity**

- Time complexity:
O(n)
We iterate through all ghosts once.

- Space complexity:
O(1)
No extra space is used.

_Explanation source: [original post](https://leetcode.com/problems/escape-the-ghosts/solutions/7862678/)_

```java
import java.util.*;

public class Solution0789_EscapeTheGhosts_Approach1 {
    public boolean escapeGhosts(int[][] ghosts, int[] target) {
        int minDist = Integer.MAX_VALUE;
        int tx = target[0];
        int ty = target[1];

        for(int[] ghost : ghosts){
            int x = ghost[0];
            int y = ghost[1];


            int gDist = Math.abs(x - tx) + Math.abs(y - ty);
            minDist = Math.min(minDist, gDist);
        }

        int mDist = Math.abs(tx - 0) + Math.abs(ty - 0);
        
        if(mDist < minDist){
            return true;
        }

        return false;
    }
}
```

### 💡 Approach 2: try this, i am sure you will find it easy || with INDIAN tAdka  — [`Solution0789_EscapeTheGhosts_Approach2.java`](./Solution0789_EscapeTheGhosts_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- You can move in 4 directions, one step per second.
- Each ghost can also move exactly like you.
- If any ghost can reach the target in less than or equal to your time — you lose.

**So:**

- Calculate your distance to the target from (0,0)

- For each ghost:

    - If ghost’s distance ≤ your distance, then you can’t escape.

---

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use Manhattan Distance for movement:

    - $$|x1 - x2| + |y1 - y2|$$

2. Calculate your distance from (0,0) to target

3. Loop through each ghost and calculate its distance to target

4. If any ghost’s distance ≤ your distance → return false

5. uOtherwise, return true

---

**Complexity**

- Time complexity:$$O(n)$$ , n = number of ghosts
<!-- Add your time complexity here, e.g.  -->

- Space complexity:$$O(1)$$
<!-- Add your space complexity here, e.g.  -->

---

**🇮🇳 Indian tAdka**

So bhai, yeh hai ek maze ka question! Tum ek point (0,0) se start karte ho aur ek target point par bhaagna hai. Par dikkat yeh hai ki kuch bhootiya dost bhi usi target par jaa sakte hain. Toh tum jeetoge tabhi jab tum target par un ghosts se pehle ya unke saath simultaneously na pahucho. Agar koi ghost tumse pehle ya barabar time mein pahuch gaya — pakde gaye!

Yeh race hai sirf steps ki — koi shortcut, jump ya 2x speed allowed nahi. Sirf straight up, down, left, right — i.e. Manhattan distance. Bas sabse chhota distance check karo aur nikal lo!

_Explanation source: [original post](https://leetcode.com/problems/escape-the-ghosts/solutions/6884532/)_

```java
import java.util.*;

public class Solution0789_EscapeTheGhosts_Approach2 {
    private int dist(int[] p1, int[] p2) {
        return Math.abs(p1[0] - p2[0]) + Math.abs(p1[1] - p2[1]);
    }

    public boolean escapeGhosts(int[][] ghosts, int[] target) {
        int myDist = dist(new int[]{0, 0}, target);

        for (int[] ghost : ghosts) {
            if (dist(ghost, target) <= myDist) return false;
        }

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0789_EscapeTheGhosts_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0789_escape_the_ghosts/java/Solution0789_EscapeTheGhosts_Approach1Test.java)
- [`Solution0789_EscapeTheGhosts_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0789_escape_the_ghosts/java/Solution0789_EscapeTheGhosts_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
