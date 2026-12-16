<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #452 — Minimum Number of Arrows to Burst Balloons

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#452** | 🟡 Medium | Array, Greedy, Sorting | [`Solution0452_MinimumNumberOfArrowsToBurstBalloons.java`](./Solution0452_MinimumNumberOfArrowsToBurstBalloons.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are some spherical balloons taped onto a flat wall that represents the XY-plane. The balloons are represented as a 2D integer array `points` where `points[i] = [x_start, x_end]` denotes a balloon whose **horizontal diameter** stretches between `x_start` and `x_end`. You do not know the exact y-coordinates of the balloons.

Arrows can be shot up **directly vertically** (in the positive y-direction) from different points along the x-axis. A balloon with `x_start` and `x_end` is **burst** by an arrow shot at `x` if `x_start <= x <= x_end`. There is **no limit** to the number of arrows that can be shot. A shot arrow keeps traveling up infinitely, bursting any balloons in its path.

Given the array `points`, return _the**minimum** number of arrows that must be shot to burst all balloons_.

**Example 1:**
    
    
    **Input:** points = [[10,16],[2,8],[1,6],[7,12]]
    **Output:** 2
    **Explanation:** The balloons can be burst by 2 arrows:
    - Shoot an arrow at x = 6, bursting the balloons [2,8] and [1,6].
    - Shoot an arrow at x = 11, bursting the balloons [10,16] and [7,12].
    

**Example 2:**
    
    
    **Input:** points = [[1,2],[3,4],[5,6],[7,8]]
    **Output:** 4
    **Explanation:** One arrow needs to be shot for each balloon for a total of 4 arrows.
    

**Example 3:**
    
    
    **Input:** points = [[1,2],[2,3],[3,4],[4,5]]
    **Output:** 2
    **Explanation:** The balloons can be burst by 2 arrows:
    - Shoot an arrow at x = 2, bursting the balloons [1,2] and [2,3].
    - Shoot an arrow at x = 4, bursting the balloons [3,4] and [4,5].
    

**Constraints:**

  * `1 <= points.length <= 10^5`
  * `points[i].length == 2`
  * `-2^31 <= x_start < x_end <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0452_MinimumNumberOfArrowsToBurstBalloons.java`](./Solution0452_MinimumNumberOfArrowsToBurstBalloons.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

No offense but the currently highest voted java solution is not ideal, the sorting can be adjusted so that there\'s no need to check again in the for loop.

**Idea:**
We know that eventually we have to shoot down every balloon, so for each ballon there must be an arrow whose position is between **balloon[0]** and **balloon[1]** inclusively. Given that, we can sort the array of balloons by their **ending position**. Then we make sure that **while we take care of each balloon in order, we can shoot as many following balloons as possible.**

So what position should we pick each time? We should shoot as to the right as possible, because since balloons are sorted, this gives you the best chance to take down more balloons. Therefore the position should always be **balloon[i][1]** for the *i*th balloon.

This is exactly what I do in the for loop: check how many balloons I can shoot down with one shot aiming at the **ending position of the current balloon**. Then I skip all these balloons and start again from the next one (or the leftmost remaining one) that needs another arrow.

**Example:**

After sorting, it becomes:

So first of all, we shoot at position **4**, we go through the array and see that all first 4 balloons can be taken care of by this single shot. Then we need another shot for one last balloon. So the result should be 2.
<br>

**Code:**

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/solutions/93703/)_

```java
import java.util.*;

public class Solution0452_MinimumNumberOfArrowsToBurstBalloons {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, Comparator.comparingInt((int[] a) -> a[0])
                              .thenComparingInt((int[] a) -> a[1]));

        var res = points.length;
        var prev = points[0];
        for (int i = 1; i < points.length; i++) {
            int[] curr = points[i];
            if (curr[0] <= prev[1]) {
                res--;
                prev[0] = curr[0];
                prev[1] = Math.min(curr[1], prev[1]);
            } else {
                prev = curr;
            }
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0452_MinimumNumberOfArrowsToBurstBalloonsTest.java`](../../../../../../test/java/leetcode/arrays/lc_0452_minimum_number_of_arrows_to_burst_balloons/java/Solution0452_MinimumNumberOfArrowsToBurstBalloonsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
