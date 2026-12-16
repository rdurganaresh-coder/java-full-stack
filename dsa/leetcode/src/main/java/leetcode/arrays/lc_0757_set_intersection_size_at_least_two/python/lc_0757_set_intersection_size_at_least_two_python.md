[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #757 — Set Intersection Size At Least Two (Python)

## 📖 Problem Statement

You are given a 2D integer array `intervals` where `intervals[i] = [start_i, end_i]` represents all the integers from `start_i` to `end_i` inclusively.

A **containing set** is an array `nums` where each interval from `intervals` has **at least two** integers in `nums`.

  * For example, if `intervals = [[1,3], [3,7], [8,9]]`, then `[1,2,4,7,8,9]` and `[2,3,4,8,9]` are **containing sets**.



Return _the minimum possible size of a containing set_.

**Example 1:**
    
    
    **Input:** intervals = [[1,3],[3,7],[8,9]]
    **Output:** 5
    **Explanation:** let nums = [2, 3, 4, 8, 9].
    It can be shown that there cannot be any containing array of size 4.
    

**Example 2:**
    
    
    **Input:** intervals = [[1,3],[1,4],[2,5],[3,5]]
    **Output:** 3
    **Explanation:** let nums = [2, 3, 4].
    It can be shown that there cannot be any containing array of size 2.
    

**Example 3:**
    
    
    **Input:** intervals = [[1,2],[2,3],[2,4],[4,5]]
    **Output:** 5
    **Explanation:** let nums = [1, 2, 3, 4, 5].
    It can be shown that there cannot be any containing array of size 4.
    

**Constraints:**

  * `1 <= intervals.length <= 3000`
  * `intervals[i].length == 2`
  * `0 <= start_i < end_i <= 10^8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0757_SetIntersectionSizeAtLeastTwo_Approach1_test.py`](../../../../../../test/python/arrays/lc_0757_set_intersection_size_at_least_two/Solution0757_SetIntersectionSizeAtLeastTwo_Approach1_test.py) · [`Solution0757_SetIntersectionSizeAtLeastTwo_Approach2_test.py`](../../../../../../test/python/arrays/lc_0757_set_intersection_size_at_least_two/Solution0757_SetIntersectionSizeAtLeastTwo_Approach2_test.py) · [`Solution0757_SetIntersectionSizeAtLeastTwo_Approach3_test.py`](../../../../../../test/python/arrays/lc_0757_set_intersection_size_at_least_two/Solution0757_SetIntersectionSizeAtLeastTwo_Approach3_test.py)

### 🐍 Python 1: ⚡BEATS 💯%⚡ ALL LANGUAGES C, C++, JAVA, PYTHON — [`Solution0757_SetIntersectionSizeAtLeastTwo_Approach1.py`](./Solution0757_SetIntersectionSizeAtLeastTwo_Approach1.py)

```python
class Solution0757_SetIntersectionSizeAtLeastTwo_Approach1(object):
    def intersectionSizeTwo(self, intervals):
        intervals.sort(key=lambda x: (x[1], -x[0]))

        ans = 0
        a, b = -1, -1

        for l, r in intervals:
            if l > b:
                a = r - 1
                b = r
                ans += 2
            elif l > a:
                a = b
                b = r
                ans += 1

        return ans
```

### 🐍 Python 2: || ALL LANGUAGE SOLUTION || C++ / Java / Python / Rust / Go / JS / TS / C / C# || — [`Solution0757_SetIntersectionSizeAtLeastTwo_Approach2.py`](./Solution0757_SetIntersectionSizeAtLeastTwo_Approach2.py)

#### 📝 Explanation

**If this solution helped you, please consider upvoting.**

**Have a nice day.**

_Explanation source: [original post](https://leetcode.com/problems/set-intersection-size-at-least-two/solutions/7361588/)_

```python
class Solution0757_SetIntersectionSizeAtLeastTwo_Approach2(object):
    def intersectionSizeTwo(self, intervals):
        """
        :type intervals: List[List[int]]
        :rtype: int
        """
        intervals.sort(key=lambda x: x[1])
        ans = 0
        cur = []
        for s, e in intervals:
            if not cur or s > cur[1]:
                ans += 2
                cur = [e - 1, e]
            elif s > cur[0]:
                ans += 1
                if cur[1] == e:
                    cur = [e - 1, e]
                else:
                    cur = [cur[1], e]
        return ans
```

### 🐍 Python 3: 13 Lines With Comments | Sorting TC: O(nlogn) SC: O(n)/O(1) | Tie-Break Trap | Java Python C++ JS Kt — [`Solution0757_SetIntersectionSizeAtLeastTwo_Approach3.py`](./Solution0757_SetIntersectionSizeAtLeastTwo_Approach3.py)

#### 📝 Explanation

**TL;DR**

Sort the intervals by **end ascending**, then walk them once and greedily pick the **two largest** points each interval still needs. Every interval falls into one of three cases: it already contains **2**, **1** or **0** of the chosen points, so we add 0, 1 or 2 points.

| Approach | Time | Space | Tie-break on equal ends | Measured (Java) |
|---|---|---|---|---|
| **1. My original 13 lines: list of chosen points** | **O(n log n)** | O(n) list | **either order works** (explicit `start == last` branch) | 11 ms |
| 2. Two variables `a < b` (O(1) extra space) | O(n log n) | **O(1)** (+ sort) | **start DESCENDING is required** | 9 ms |

I first posted this 13-line Java solution in 2021, and in 2025 I added Python and a line-by-line "Code with comments" version. This is a full rewrite: the same algorithm (now in 5 languages), the case analysis from my commented version as a table, a proof of why it works, a trace, and the one trap that breaks the popular O(1)-space version: **the tie-break order when two intervals share the same end**.

---

**Intuition**

Each interval `[start, end]` must contain **at least two** chosen integers, and we want as few integers as possible.

**1. Sort by end ascending.** Process intervals in the order they "close". When we reach an interval, every interval that ends earlier is already satisfied, and everything still to come ends **at or after** this one.

**2. If we must add a point, add the largest one possible.** If the current interval needs a new point, any point inside `[start, end]` satisfies it, but a point closer to `end` is more likely to also sit inside later intervals (they end at or after `end`). So the best choices are always `end` and, if we need two, `end - 1`. LeetCode guarantees `start < end`, so `end - 1` is always inside the interval and different from `end`.

**3. Only the two largest chosen points matter.** Chosen points only grow (we always add at the current `end`, which never decreases). An interval that does not contain the second-largest chosen point cannot contain any smaller one either. So it is enough to compare `start` with `last` (largest) and `secondLast` (second largest):

| Case | Condition | Points inside | Action |
|---|---|---|---|
| 0 overlap | `start > last` | none | add `end - 1` and `end` |
| 1 overlap | `secondLast < start <= last` | only `last` | add `end` |
| 2 overlap | `start <= secondLast` | `secondLast` and `last` | nothing |

**4. Why the tie-break on equal ends matters.** Take two intervals with the same end, a wide one `[2, 5]` and a narrow one `[3, 5]`. Whatever we pick for the narrow one (the points closest to 5) also lies in the wide one, but not the other way around. So the textbook rule is: **ties by start DESCENDING** (narrow first). Then the wide one is always "2 overlap" and adds nothing.

My original code sorts ties by start **ascending** and is still correct, and the reason is the `start == last` branch: see "Why my original survives ascending ties" below.

---

**Approach 1: my original 13 lines (list of chosen points)**

Keep the chosen points in a list. Seed it with `end - 1, end` of the first interval, then apply the 3 cases. The answer is the size of the list. The Java tab is my original 13-line code, the same lines as before (now wrapped in `class Solution`); the other languages are faithful ports. The case comments are condensed from my earlier "Code with comments" section.

**Why my original survives ascending ties**

There is one subtle case. With ties sorted by start ascending, the wide interval comes first, and the "1 overlap" branch can add `end` when `end` is **already** the last point (same end as before). The list then holds `..., 5, 5`.

That duplicate is harmless: it simply stands for the point `end - 1`. It was added only because `secondLast < start <= end - 1`, so `end - 1` is inside the interval and not chosen yet. For every later interval the checks give the same answer as if the list held `end - 1, end`:

- `start > 5`: both missing, same result.
- `start == 5`: only `5` is inside, and the explicit `start == last` branch adds one point. Correct.
- `start <= 4`: both `4` and `5` are inside, and `start > secondLast` (= 5) is false, so nothing is added. Correct.

The explicit `start == last` branch is what makes this work. The compact two-variable version below has no such branch, so it **needs** descending ties.

---

**Approach 2: two variables, O(1) extra space**

Only `last` and `secondLast` are ever read, so keep just two integers `a < b` and a counter. Here **ties by start descending are required**.

---

**Trace: intervals = [[1,3],[1,4],[2,5],[3,5]] (expected 3)**

Sorted by end (Approach 1, ties by start ascending): `[1,3], [1,4], [2,5], [3,5]`.

| Interval | last two points | Case | Added | Chosen points |
|---|---|---|---|---|
| `[1,3]` | (seed) | first interval | `2, 3` | `{2, 3}` |
| `[1,4]` | `2, 3` | `1 <= 2`: 2 overlap | nothing | `{2, 3}` |
| `[2,5]` | `2, 3` | `2 <= 2`: 2 overlap | nothing | `{2, 3}` |
| `[3,5]` | `2, 3` | `3 == last`: 1 overlap | `5` | `{2, 3, 5}` |

Answer: **3**. Check: `[1,3]` has 2 and 3, `[1,4]` has 2 and 3, `[2,5]` has 2, 3, 5, `[3,5]` has 3 and 5.

**The tie-break trap: intervals = [[1,2],[2,5],[3,5],[5,7]] (expected 5)**

| Version | Sorted order | Chosen points | Result |
|---|---|---|---|
| Approach 2, ties start **ascending** (bug) | `[1,2] [2,5] [3,5] [5,7]` | `1, 2`, then `5`, then `5` again (duplicate), then `[5,7]` looks covered | **4** (wrong) |
| Approach 2, ties start **descending** | `[1,2] [3,5] [2,5] [5,7]` | `1, 2`, then `4, 5`, `[2,5]` covered, then `7` | **5** |
| Approach 1 (my original), ties ascending | `[1,2] [2,5] [3,5] [5,7]` | `1, 2`, `5`, `5` (stands for 4), then `start == last` adds `7` | **5** |

The wrong run: after `[2,5]` we have `a = 2, b = 5`. For `[3,5]`, `3 > a`, so it sets `a = 5, b = 5`: two variables, one real point. Then `[5,7]` sees `5 <= a` and adds nothing, but `[5,7]` really contains only one chosen point.

---

**Complexity**

| | Time | Extra space |
|---|---|---|
| Approach 1 | O(n log n) sort + O(n) scan | O(n) for the list (plus sort) |
| Approach 2 | O(n log n) sort + O(n) scan | O(1) (plus sort) |

The sort dominates. Approach 1 could also drop the list and keep only its size and last two values, which is exactly Approach 2 plus the `start == last` branch.

---

**Measured runtimes (all 10 versions Accepted, 118/118)**

| Language | Approach 1 (list) | Approach 2 (two variables) |
|---|---|---|
| Java | 11 ms | 9 ms |
| Python3 | 10 ms | 8 ms |
| C++ | 2 ms | 7 ms |
| JavaScript | 12 ms | 11 ms |
| Kotlin | 39 ms (beats 100%) | 34 ms (beats 100%) |

Numbers are from one run each on the same day. With n <= 3000, differences of a few ms are mostly judge noise; both approaches do the same O(n log n) sort.

---

**Common bugs**

- **Tie-break order.** In the two-variable version, sorting equal ends by start ascending creates a duplicate point (`a == b`) and undercounts: `[[1,2],[2,5],[3,5],[5,7]]` returns 4 instead of 5. Sort ties by start **descending**, or keep an explicit `start == b` check.
- **Mixing up the 0 / 1 / 2 overlap cases.** 0 overlap adds `end - 1, end`; 1 overlap adds only `end` and shifts (`a = b, b = end`); 2 overlap adds nothing. Adding `end - 1` in the 1-overlap case can pick a point that is already chosen.
- **Strict vs non-strict comparison.** Intervals are **closed**, so a point equal to `start` is inside. The tests are `start > b` (strict) for "0 overlap" and `start > a` (strict) for "1 overlap". Using `>=` treats a point sitting exactly on `start` as outside and overcounts (for example `[[1,3],[3,7]]`).
- **Picking the smallest points.** Choosing `start, start + 1` looks natural but wastes points: later intervals end at or after this one, so the largest points are the ones most likely to be shared.
- **Sorting by start instead of end.** Sorting by start does not tell you which interval closes first, and the greedy proof breaks.
- **Comparator overflow.** `a[1] - b[1]` is safe here (0 <= values <= 10^8), but `Integer.compare` is the habit to keep for general inputs.

---

**Follow-ups**

- **LC 452 Minimum Number of Arrows to Burst Balloons**: the same problem with "at least **one**" point per interval. Sort by end, keep only the last arrow.
- **LC 435 Non-overlapping Intervals**: sort by end, greedily keep the interval that ends first, count the removals.
- **LC 56 Merge Intervals**: the classic sort-then-scan interval pattern (sort by start there).
- **LC 2589 Minimum Time to Complete All Tasks**: the generalization where each interval needs its own count of points. Same idea: sort by end and fill from the right.
- **At least k points**: the same greedy works (add the largest missing points `end, end - 1, ...`), but you have to know how many chosen points are `>= start`. Two variables are no longer enough; keep the chosen points in a sorted structure.

_Explanation source: [original post](https://leetcode.com/problems/set-intersection-size-at-least-two/solutions/1050159/)_

```python
class Solution0757_SetIntersectionSizeAtLeastTwo_Approach3:
    def intersectionSizeTwo(self, intervals: List[List[int]]) -> int:
        intervals.sort(key=lambda x: (x[1], x[0]))         # end asc, then start asc
        res = [intervals[0][1] - 1, intervals[0][1]]       # two largest points of the first interval
        for start, end in intervals[1:]:
            last, second_last = res[-1], res[-2]
            if start > last:                               # 0 points inside: add two fresh points
                res.append(end - 1)
                res.append(end)
            elif start == last:                            # only `last` is inside: add end
                res.append(end)
            elif start > second_last:                      # only `last` is inside: add end
                res.append(end)
        return len(res)
```
