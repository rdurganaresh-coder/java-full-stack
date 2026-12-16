<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2580 — Count Ways to Group Overlapping Ranges

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2580** | 🟡 Medium | Array, Sorting | [`Solution2580_CountWaysToGroupOverlappingRanges.java`](./Solution2580_CountWaysToGroupOverlappingRanges.java) | [Open Problem](https://leetcode.com/problems/count-ways-to-group-overlapping-ranges/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `ranges` where `ranges[i] = [start_i, end_i]` denotes that all integers between `start_i` and `end_i` (both **inclusive**) are contained in the `i^th` range.

You are to split `ranges` into **two** (possibly empty) groups such that:

  * Each range belongs to exactly one group.
  * Any two **overlapping** ranges must belong to the **same** group.



Two ranges are said to be **overlapping** if there exists at least **one** integer that is present in both ranges.

  * For example, `[1, 3]` and `[2, 5]` are overlapping because `2` and `3` occur in both ranges.



Return _the**total number** of ways to split_ `ranges` _into two groups_. Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** ranges = [[6,10],[5,15]]
    **Output:** 2
    **Explanation:** 
    The two ranges are overlapping, so they must be in the same group.
    Thus, there are two possible ways:
    - Put both the ranges together in group 1.
    - Put both the ranges together in group 2.
    

**Example 2:**
    
    
    **Input:** ranges = [[1,3],[10,20],[2,5],[4,8]]
    **Output:** 4
    **Explanation:** 
    Ranges [1,3], and [2,5] are overlapping. So, they must be in the same group.
    Again, ranges [2,5] and [4,8] are also overlapping. So, they must also be in the same group. 
    Thus, there are four possible ways to group them:
    - All the ranges in group 1.
    - All the ranges in group 2.
    - Ranges [1,3], [2,5], and [4,8] in group 1 and [10,20] in group 2.
    - Ranges [1,3], [2,5], and [4,8] in group 2 and [10,20] in group 1.
    

**Constraints:**

  * `1 <= ranges.length <= 10^5`
  * `ranges[i].length == 2`
  * `0 <= start_i <= end_i <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Combinatorics Solution Beats 91% TC/97% SC — [`Solution2580_CountWaysToGroupOverlappingRanges.java`](./Solution2580_CountWaysToGroupOverlappingRanges.java)

#### 📝 Explanation

**Approach**

  First, sort all ranges based on their starting points. This helps us process intervals in order and easily detect overlaps.

🧠 Key Observation
  While iterating through the ranges,
If the current range overlaps with the previous one, then
👉 it must be placed in the same group (no choice)
If the current range does not overlap, then
👉 it can be placed in Group 1 or Group 2
So every time a non-overlapping range appears, we get 2 independent choices.

res represents the total no. of valid ways. initially, the first range can be placed in Group 1 or Group 2.
👉 So, res = 2

🔁 Iteration Logic
We track the maximum end:
  max = ranges[0][1];
Now for each range:
  if(ranges[i][0] > max)
if no overlap, we found new independent choice so current range can go into Group 1 or Group 2
  So: res = (res * 2) % mod;
👉 max = Math.max(max, ranges[i][1]);
This ensures we correctly track overlapping ranges.

Summary
Overlap → only one valid placement
No overlap → 2 choices (Group 1 or Group 2)
Multiply choices to get final answer

**Complexity**

- Time complexity: O(nlogn)

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/count-ways-to-group-overlapping-ranges/solutions/7787468/)_

```java
import java.util.*;

public class Solution2580_CountWaysToGroupOverlappingRanges {
    public int countWays(int[][] ranges) {
        Arrays.sort(ranges,(a,b)->Integer.compare(a[0],b[0]));
        int res=2, max=ranges[0][1], mod=1_000_000_007;
        for(int i=1;i<ranges.length;i++){
            if(ranges[i][0]>max){
                res=(res*2)%mod;
            }
            max=Math.max(max,ranges[i][1]);
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2580_CountWaysToGroupOverlappingRangesTest.java`](../../../../../../test/java/leetcode/arrays/lc_2580_count_ways_to_group_overlapping_ranges/java/Solution2580_CountWaysToGroupOverlappingRangesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
