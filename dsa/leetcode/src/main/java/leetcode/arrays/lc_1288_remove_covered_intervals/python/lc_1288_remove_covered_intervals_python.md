[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1288 — Remove Covered Intervals (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution1288_RemoveCoveredIntervals_Approach1_test.py`](../../../../../../test/python/arrays/lc_1288_remove_covered_intervals/Solution1288_RemoveCoveredIntervals_Approach1_test.py) · [`Solution1288_RemoveCoveredIntervals_Approach2_test.py`](../../../../../../test/python/arrays/lc_1288_remove_covered_intervals/Solution1288_RemoveCoveredIntervals_Approach2_test.py) · [`Solution1288_RemoveCoveredIntervals_Approach3_test.py`](../../../../../../test/python/arrays/lc_1288_remove_covered_intervals/Solution1288_RemoveCoveredIntervals_Approach3_test.py)

### 🐍 Python 1: Remove Covered Intervals | Custom Sort | Simple Explanation — [`Solution1288_RemoveCoveredIntervals_Approach1.py`](./Solution1288_RemoveCoveredIntervals_Approach1.py)

#### 📝 Explanation

**Intuition**

Similar to any $interval~problems$, we want to read the events in a $timeline$, so we first arrange the $intervals$ by their starting position.

<div align=center>

</div>

---

However, we have one additional objective:
- Every interval that can $cover$ another interval should appear earlier.
- Therefore, when two intervals start at the same position, the $longer$ interval must come first.

In that case, we sort by the ending position in $descending$ order.

<div align=center>

</div>

After this ordering, an interval is covered if its ending position does not extend beyond the largest ending position seen so far.

<div align=center>

</div>

---

**Time Complexity:** $O(n \log~n)$

**PLEASE UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/remove-covered-intervals/solutions/8378466/)_

```python
class Solution1288_RemoveCoveredIntervals_Approach1:
    def removeCoveredIntervals(self, A: List[List[int]]) -> int:
        A.sort(key=lambda x: (x[0], -x[1]))
        res = r = 0

        for st, end in A:
            res += end > r
            r = max(r, end)

        return res
```

### 🐍 Python 2: Why Sorting Works? | 100% Runtime | Easy Explanation + C++, Java & Python — [`Solution1288_RemoveCoveredIntervals_Approach2.py`](./Solution1288_RemoveCoveredIntervals_Approach2.py)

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

```python
class Solution1288_RemoveCoveredIntervals_Approach2:
    def removeCoveredIntervals(self, intervals: List[List[int]]) -> int:

        intervals.sort(key=lambda x: (x[0], -x[1]))

        ans = len(intervals)

        low = intervals[0][0]
        high = intervals[0][1]

        for i in range(1, len(intervals)):

            if intervals[i][0] == low or intervals[i][1] <= high:
                ans -= 1
            else:
                low = intervals[i][0]
                high = intervals[i][1]

        return ans
```

### 🐍 Python 3: (Radix)sort & compare intervals|beats 100% — [`Solution1288_RemoveCoveredIntervals_Approach3.py`](./Solution1288_RemoveCoveredIntervals_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Sort the intervals. Since `std::sort` is fast w.r.t. default ordering for the items with type `pair<int, int>` but slow for the one with `vector<int>`, it converts to `vector<pair<int, int>>` at first.
For comparing 2 different intervals `[a, b) & [c, d)`, there are different cases to consider:

Add a radix sort version which sorts only according the 1st term for each pair.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Pack interval to `vector<int2> I(n)`
2. Use `std::sort` w.r.t. default ordering to sort `I`; of course it can be sortrd in other way!
3. set `[a, b]=I[0]`
4. Set `cnt=1` intially
5. Proceed the loop:

6. Add Python code
7. Add Radix sort version with 512 buckets & processing 2 rounds to finish sorting task.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n\log n)\to O(n\log_{512}n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)$
**Code|C++ Py3 0ms**

**C++ Radix sort|0ms**

_Explanation source: [original post](https://leetcode.com/problems/remove-covered-intervals/solutions/8378563/)_

```python
class Solution1288_RemoveCoveredIntervals_Approach3:
    def removeCoveredIntervals(self, I: List[List[int]]) -> int:
        I.sort()
        a, b, cnt=-1, -1, 0
        for c, d in I:
            if c>a and d>b:
                a=c
                cnt+=1
            b=max(b, d)
        return cnt
```
