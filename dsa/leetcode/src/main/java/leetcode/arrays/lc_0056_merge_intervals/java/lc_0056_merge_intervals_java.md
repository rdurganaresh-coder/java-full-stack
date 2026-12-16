<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #56 — Merge Intervals

### *Arrays, Hashing & Greedy · Array, Sorting, Quicksort*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#56** | 🟡 Medium | Array, Sorting, Quicksort | [`Solution0056_MergeIntervals_Approach1.java`](./Solution0056_MergeIntervals_Approach1.java) · [`Solution0056_MergeIntervals_Approach2.java`](./Solution0056_MergeIntervals_Approach2.java) · [`Solution0056_MergeIntervals_Approach3.java`](./Solution0056_MergeIntervals_Approach3.java) | [Open Problem](https://leetcode.com/problems/merge-intervals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of `intervals` where `intervals[i] = [start_i, end_i]`, merge all overlapping intervals, and return _an array of the non-overlapping intervals that cover all the intervals in the input_.

**Example 1:**
    
    
    **Input:** intervals = [[1,3],[2,6],[8,10],[15,18]]
    **Output:** [[1,6],[8,10],[15,18]]
    **Explanation:** Since intervals [1,3] and [2,6] overlap, merge them into [1,6].
    

**Example 2:**
    
    
    **Input:** intervals = [[1,4],[4,5]]
    **Output:** [[1,5]]
    **Explanation:** Intervals [1,4] and [4,5] are considered overlapping.
    

**Example 3:**
    
    
    **Input:** intervals = [[4,7],[1,4]]
    **Output:** [[1,7]]
    **Explanation:** Intervals [1,4] and [4,7] are considered overlapping.
    

**Constraints:**

  * `1 <= intervals.length <= 10^4`
  * `intervals[i].length == 2`
  * `0 <= start_i <= end_i <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Sorting Solution — [`Solution0056_MergeIntervals_Approach1.java`](./Solution0056_MergeIntervals_Approach1.java)

#### 📝 Explanation

**Intuition**

Compare starting time and ending time

**Solution Video**

**[⭐️ Merge Intervails video is available from here](https://youtu.be/DAppffTClNQ)**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

In this case, we should merge `[1,3]` and `[2,6]`.

---

Question

How can we know two intervales are overlapping?

---

It's simple. **If current starting time is less than ending time in previous interval, they are overlapping.**

For example, if current interval is `[2,6]`,

But problem here is there is some distance between `[1,3]` and `[2,6]` because we have `[15,18]` and `[8,10]`.

That's why it's good idea to sort all intervals with starting time before iteration. After sorting, we will have

Now we just compare current interval and previous interval and merge the two intervals if needed.

Let's see one by one.

We need previous interval, so initalized `prev` with the first interval. Let's iterate through the input array from index `1`.

Let's compare current starting time and previous ending time.

If true, we should merge them. After merging, the previous interval should `[1, 6]`. In `prev`, we already had `1` as starting time, so we don't do anything, but previous ending time is now `3` but we need `6` after merging.

---

⭐️　Points

Compare two ending time and take max number of ending time.

---
In this case,

In the end, update `prev[1]` with `6`.

Let's move next.

Current starting time(= `8`) is greater than previous ending time(= `6`), so they are not overlapping. In that case, it's time to add previous interval to `merged list`.

`[8,10]` and `[1,6]` are not overlapping, so `[8,10]` will be previous interval next time, so update `prev` with `[8,10]` before we move next.

I'll speed up. Compare `15` vs `10`. They are not overlapping. That's why

We stop iteration.

`[15,18]` is one of intervals we should return, so add `[15, 18]` before we return intervals.

Easy!😄
Let's see solution codes and step by step algorithm!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n log n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
Depends on language you use.

**Step by Step Algorithm**

**Step 1: Initialization**

- **Explanation**: Initialize an empty list `merged` to store the merged intervals.

**Step 2: Sorting the Intervals**

- **Explanation**: Sort the intervals based on their start times. The lambda function `lambda x: x[0]` is used to extract the start time of each interval for comparison during sorting.
- **Purpose**: Sorting helps in easily identifying and merging overlapping intervals, as overlapping intervals will be adjacent after sorting.

**Step 3: Initial Setup**

- **Explanation**: Initialize `prev` with the first interval from the sorted list. This `prev` interval will be used to compare and merge subsequent intervals.
- **Purpose**: This sets the baseline for the merging process, starting with the first interval.

**Step 4: Iterating Through the Intervals**

- **Explanation**: Iterate through the sorted intervals starting from the second interval (index 1) to the last interval.
- **Purpose**: To compare each interval with the `prev` interval to check for overlaps and merge them if necessary.

**Step 5: Checking for Overlap and Merging**

- **Explanation**:
  - **Condition**: `interval[0] <= prev[1]`
    - Check if the start time of the current interval (`interval[0]`) is less than or equal to the end time of the `prev` interval (`prev[1]`).
    - If true, this means the intervals overlap.
  - **Action**: `prev[1] = max(prev[1], interval[1])`
    - Merge the intervals by updating the end time of the `prev` interval to be the maximum end time between `prev` and the current interval.
- **Purpose**: To merge overlapping intervals by extending the end time of the `prev` interval.

**Step 6: Handling Non-Overlapping Intervals**

- **Explanation**:
  - **Action**: `merged.append(prev)`
    - If the intervals do not overlap (the condition in step 5 is false), add the `prev` interval to the `merged` list as it is.
  - **Action**: `prev = interval`
    - Update `prev` to be the current interval, as this interval does not overlap with the previous one and will be used for further comparisons.
- **Purpose**: To add non-overlapping intervals to the merged list and update the reference for the next set of comparisons.

**Step 7: Adding the Last Interval**

- **Explanation**: After the loop ends, add the last `prev` interval to the `merged` list. This step ensures the final interval is included in the merged list.
- **Purpose**: To include the last interval in the result, as the loop does not append the last interval by itself.

**Step 8: Returning the Result**

- **Explanation**: Return the `merged` list containing all merged intervals.
- **Purpose**: To provide the final output of merged intervals.

---

**⭐️ Subscribe URL**

---

**Previous video solution #724 - Find Pivot Index**

**[⭐️ 724. Find Pivot Index video is available from here](https://youtu.be/yAkCq7GnhC0)**

_Explanation source: [original post](https://leetcode.com/problems/merge-intervals/solutions/5513226/)_

```java
import java.util.*;

public class Solution0056_MergeIntervals_Approach1 {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();
        int[] prev = intervals[0];

        for (int i = 1; i < intervals.length; i++) {
            int[] interval = intervals[i];
            if (interval[0] <= prev[1]) {
                prev[1] = Math.max(prev[1], interval[1]);
            } else {
                merged.add(prev);
                prev = interval;
            }
        }

        merged.add(prev);

        return merged.toArray(new int[merged.size()][]);         
    }
}
```

### 💡 Approach 2: [Beats 97.95% 🔥] | Beginner Friendly Explanation🚀 | Java, Python, C++, JavaScript — [`Solution0056_MergeIntervals_Approach2.java`](./Solution0056_MergeIntervals_Approach2.java)

#### 📝 Explanation

**💡 Intuition**

We are given a list of intervals. If any intervals overlap, we want to **merge them into one**.
Sorting by start time allows us to scan through and **merge overlapping intervals on the go**.

---

**🧠 Approach**

* **Sort** intervals by starting time.
* Initialize a `prev` interval.
* Iterate through the intervals:

  * If current interval overlaps with `prev`, **merge them** by updating the end time.
  * Else, add `prev` to result and update `prev`.
* After loop ends, add the last `prev`.

---

**⏱️ Complexity**

* **Time complexity:** $O(n \log n)$ (for sorting)
* **Space complexity:** $O(n)$ (for storing merged intervals)

---

_Explanation source: [original post](https://leetcode.com/problems/merge-intervals/solutions/6805405/)_

```java
import java.util.*;

public class Solution0056_MergeIntervals_Approach2 {
    public int[][] merge(int[][] intervals) {
        // Sort intervals based on start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();
        int[] prev = intervals[0];

        for (int i = 1; i < intervals.length; i++) {
            // Overlap condition: current start <= previous end
            if (intervals[i][0] <= prev[1]) {
                // Merge intervals
                prev[1] = Math.max(prev[1], intervals[i][1]);
            } else {
                // No overlap, add previous interval to result
                merged.add(prev);
                prev = intervals[i];
            }
        }

        merged.add(prev); // Add the last interval
        return merged.toArray(new int[merged.size()][]);
    }
}
```

### 💡 Approach 3: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0056_MergeIntervals_Approach3.java`](./Solution0056_MergeIntervals_Approach3.java)

#### 📝 Explanation

**Approach: In-Place Merging**

Instead of using additional memory for a result array, we modify the input intervals list directly to store the merged intervals. This reduces memory usage, as no extra space is required beyond the input list.

---

**Algorithm**

1. **Sort Intervals**:
   - As before, sort the intervals based on their start times to simplify merging logic.

2. **In-Place Merging**:
   - Use an index variable `k` to track the position of the last merged interval.
   - Start iterating from the second interval:
     - If the current interval overlaps with the interval at `intervals[k]`, update the end of `intervals[k]`.
     - Otherwise, increment `k` and replace `intervals[k]` with the current interval (in-place).

3. **Truncate the List**:
   - After processing all intervals, the first `k + 1` intervals in the list represent the merged result.
   - Return only these intervals by slicing the input list.

---

**Complexity**

- **Time Complexity**: O(n log n)
  - Sorting the intervals dominates the complexity.
  - Iterating through the intervals is  O(n) .
- **Space Complexity**:  O(1)
  - The merging is done in-place, so no extra memory is required.

---

**Code Implementation**

**C++**

---

**Java**

---

**Python 3**

---

**Unique Properties of This Approach**

1. **In-Place Modification**:
   - The solution directly modifies the input array, avoiding the need for additional memory for the result array.

2. **Low Runtime Overhead**:
   - Sorting is efficient, and the single iteration for merging ensures \( O(n \log n) \) complexity.

3. **Memory Efficient**:
   - Memory usage is minimal, as no extra space is used beyond the input list.

---

**Examples**

**Example 1**

**Input**:

**Output**:

**Example 2**

**Input**:

**Output**:

**Example 3**

**Input**:

**Output**:

---

_Explanation source: [original post](https://leetcode.com/problems/merge-intervals/solutions/6096448/)_

```java
import java.util.*;
public class Solution0056_MergeIntervals_Approach3 {
public int[][] merge(int[][] intervals) {
Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
int k = 0;
for (int i = 1; i < intervals.length; i++) {
if (intervals[k][1] >= intervals[i][0]) {
intervals[k][1] = Math.max(intervals[k][1], intervals[i][1]);
} else {
k++;
intervals[k] = intervals[i];
}
}
return Arrays.copyOfRange(intervals, 0, k + 1);
}
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0056_MergeIntervals_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0056_merge_intervals/java/Solution0056_MergeIntervals_Approach1Test.java)
- [`Solution0056_MergeIntervals_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0056_merge_intervals/java/Solution0056_MergeIntervals_Approach2Test.java)
- [`Solution0056_MergeIntervals_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0056_merge_intervals/java/Solution0056_MergeIntervals_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
