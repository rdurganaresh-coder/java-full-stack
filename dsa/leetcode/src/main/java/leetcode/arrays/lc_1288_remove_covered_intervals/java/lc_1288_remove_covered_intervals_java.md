<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1288 — Remove Covered Intervals

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1288** | 🟡 Medium | Array, Sorting | [`Solution1288_RemoveCoveredIntervals_Approach1.java`](./Solution1288_RemoveCoveredIntervals_Approach1.java) · [`Solution1288_RemoveCoveredIntervals_Approach2.java`](./Solution1288_RemoveCoveredIntervals_Approach2.java) · [`Solution1288_RemoveCoveredIntervals_Approach3.java`](./Solution1288_RemoveCoveredIntervals_Approach3.java) | [Open Problem](https://leetcode.com/problems/remove-covered-intervals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `intervals` where `intervals[i] = [l_i, r_i]` represent the interval `[l_i, r_i)`, remove all intervals that are covered by another interval in the list.

The interval `[a, b)` is covered by the interval `[c, d)` if and only if `c <= a` and `b <= d`.

Return _the number of remaining intervals_.

**Example 1:**
    
    
    **Input:** intervals = [[1,4],[3,6],[2,8]]
    **Output:** 2
    **Explanation:** Interval [3,6] is covered by [2,8], therefore it is removed.
    

**Example 2:**
    
    
    **Input:** intervals = [[1,4],[2,3]]
    **Output:** 1
    

**Constraints:**

  * `1 <= intervals.length <= 1000`
  * `intervals[i].length == 2`
  * `0 <= l_i < r_i <= 10^5`
  * All the given intervals are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Why Sorting Works? | 100% Runtime | Easy Explanation + C++, Java & Python — [`Solution1288_RemoveCoveredIntervals_Approach1.java`](./Solution1288_RemoveCoveredIntervals_Approach1.java)

#### 📝 Explanation

**Remove Covered Intervals**

**👋 Short on Time?**

Feel free to grab the code below.
 **If you're interested in understanding *why* this approach works, you'll find a beginner-friendly explanation right after the implementations.**

**🧠 Understanding the Problem**

Before thinking about code, let's understand what the question is actually asking.

We are given several intervals.

An interval is **covered** if there exists another interval that completely contains it.

For example,

Since **B is completely inside A**, interval **B is covered**.

So after removing every covered interval, we only need to return **how many intervals remain.**

---

**🤔 How Should We Think?**

A brute-force idea would be:

For every interval,
compare it with every other interval and check whether it is covered.

This certainly works.

But...

If there are `n` intervals,

Time Complexity becomes

which is unnecessary.

Can we avoid comparing every pair?

Yes.

---

**💡 Key Observation**

Suppose the intervals are sorted like this:

Example

After sorting by

- smaller start first
- if start is same → larger end first

we get

Notice something interesting.

Whenever two intervals start at the same position,

we intentionally place the **larger interval first**.

Why?

Because if

comes first,

then later

would never know that it should cover it.

Sorting longer intervals first immediately solves this issue.

---

**📌 Why Sort Like This?**

We use

Example

Here,

When we reach `[2,8]`

we incorrectly think it is a new interval.

---

Correct order

Now

When `[2,5]` comes,

Immediately we know

---

**🚶 Walking Through the Algorithm**

After sorting, we only need to remember the **current interval that can cover others.**

Let's keep

representing the latest interval.

Initially

Now look at the next interval.

---

**Case 1**

Diagram

Since

the second interval is completely inside.

Covered.

Answer decreases.

---

**Case 2**

Diagram

Again,

Covered.

---

**Case 3**

Diagram

This interval is outside.

So it becomes our new current interval.

---

**Special Case**

What if two intervals have the same start?

Diagram

Because both start together,

the shorter interval is automatically covered.

In our code,

handles this situation directly.

---

**🎯 Approach**

1. Sort intervals by:
   - Increasing start.
   - If starts are equal, decreasing end.
2. Assume every interval survives initially.
3. Keep the current interval using `low` and `high`.
4. Traverse the remaining intervals.
5. If:
   - start is the same as current, **or**
   - end is smaller than or equal to current end,
   then the interval is covered.
6. Otherwise, update the current interval.
7. Return the remaining count.

---

**📊 Dry Run**

Input

After sorting

Initially

---

Visit

Not covered.

Update

---

Visit

Covered.

Final

Answer

---

**✅ Why This Works**

After sorting,

every interval that could possibly cover the current interval has already appeared before it.

So while traversing,

we only need to compare with the latest interval having the farthest end.

This eliminates unnecessary comparisons and allows us to solve the problem in one linear scan after sorting.

---

**Complexity**

**Time Complexity**

- Sorting takes **O(n log n)**
- One traversal takes **O(n)**

Overall:

---

**Space Complexity**

Only a few variables are used.

(ignoring the space used by the sorting algorithm)

---

_Explanation source: [original post](https://leetcode.com/problems/remove-covered-intervals/solutions/8378725/)_

```java
import java.util.*;

public class Solution1288_RemoveCoveredIntervals_Approach1 {
    public int removeCoveredIntervals(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> {
            if (a[0] != b[0])
                return a[0] - b[0];
            return b[1] - a[1];
        });

        int ans = intervals.length;

        int low = intervals[0][0];
        int high = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {

            if (intervals[i][0] == low || intervals[i][1] <= high) {
                ans--;
            } else {
                low = intervals[i][0];
                high = intervals[i][1];
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: Super Easy Solution ✅ - Beats 90% Using Sorting 🔥 — [`Solution1288_RemoveCoveredIntervals_Approach2.java`](./Solution1288_RemoveCoveredIntervals_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n * logn)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/remove-covered-intervals/solutions/8378610/)_

```java
import java.util.*;

public class Solution1288_RemoveCoveredIntervals_Approach2 {
    public int removeCoveredIntervals(int[][] intervals) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->{
            if(a[0] == b[0]){
              return  Integer.compare(b[1],a[1]);
            }
            return Integer.compare(a[0],b[0]);
        });
        for(int[] interval : intervals){
            pq.offer(interval);
        }
        int cnt = 1;
        int[] node = pq.poll();
        while(!pq.isEmpty()){
            if(pq.peek()[0] >= node[0] && pq.peek()[1] <= node[1]){
                pq.poll();
            }
            else{
                cnt++;
                node = pq.poll();
            }
        }
        return cnt;
    }
}
```

### 💡 Approach 3: 1ms | Beats 52.98% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1288_RemoveCoveredIntervals_Approach3.java`](./Solution1288_RemoveCoveredIntervals_Approach3.java)

#### 📝 Explanation

---

**Approach**

I used these steps:

1. Sort the intervals by starting point in ascending order.
2. If two intervals have the same starting point, sort the larger ending point first.
3. Keep a variable called `maxEnd`.
4. Start `maxEnd` with a value smaller than every possible ending point.
5. Go through every interval.
6. If the current ending point is greater than `maxEnd`, the interval is not covered.
7. Count that interval and update `maxEnd`.
8. Otherwise, the interval is covered, so I skip it.
9. Return the count of intervals that remain.

The special sorting rule for equal starting points is important.

Suppose I have:

`[1, 4]` and `[1, 8]`

If `[1, 4]` comes first, I may count it before seeing `[1, 8]`. That would be wrong because `[1, 4]` is covered.

By placing `[1, 8]` first, I set `maxEnd = 8`, and then `[1, 4]` is correctly skipped.

---

_Explanation source: [original post](https://leetcode.com/problems/remove-covered-intervals/solutions/8378639/)_

```java
import java.util.*;

public class Solution1288_RemoveCoveredIntervals_Approach3 {
    public int removeCoveredIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> {
            if (a[0] == b[0]) {
                return Integer.compare(b[1], a[1]);
            }
            return Integer.compare(a[0], b[0]);
        });

        int maxEnd = -1;

        int remaining = 0;

        for (int[] interval : intervals) {
            if (interval[1] > maxEnd) {
                remaining++;

                maxEnd = interval[1];
            }
        }

        return remaining;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1288_RemoveCoveredIntervals_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1288_remove_covered_intervals/java/Solution1288_RemoveCoveredIntervals_Approach1Test.java)
- [`Solution1288_RemoveCoveredIntervals_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1288_remove_covered_intervals/java/Solution1288_RemoveCoveredIntervals_Approach2Test.java)
- [`Solution1288_RemoveCoveredIntervals_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1288_remove_covered_intervals/java/Solution1288_RemoveCoveredIntervals_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
