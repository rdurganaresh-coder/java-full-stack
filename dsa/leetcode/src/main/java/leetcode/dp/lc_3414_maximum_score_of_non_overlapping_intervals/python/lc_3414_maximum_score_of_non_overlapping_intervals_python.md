[← Back to Dynamic Programming](../../README.md)

# 🧩 #3414 — Maximum Score of Non-overlapping Intervals (Python)

## 📖 Problem Statement

You are given a 2D integer array `intervals`, where `intervals[i] = [l_i, r_i, weight_i]`. Interval `i` starts at position `l_i` and ends at `r_i`, and has a weight of `weight_i`. You can choose _up to_ 4 **non-overlapping** intervals. The **score** of the chosen intervals is defined as the total sum of their weights.

Return the lexicographically smallest array of at most 4 indices from `intervals` with **maximum** score, representing your choice of non-overlapping intervals.

Two intervals are said to be **non-overlapping** if they do not share any points. In particular, intervals sharing a left or right boundary are considered overlapping.

**Example 1:**

**Input:** intervals = [[1,3,2],[4,5,2],[1,5,5],[6,9,3],[6,7,1],[8,9,1]]

**Output:** [2,3]

**Explanation:**

You can choose the intervals with indices 2, and 3 with respective weights of 5, and 3.

**Example 2:**

**Input:** intervals = [[5,8,1],[6,7,7],[4,7,3],[9,10,6],[7,8,2],[11,14,3],[3,5,5]]

**Output:** [1,3,5,6]

**Explanation:**

You can choose the intervals with indices 1, 3, 5, and 6 with respective weights of 7, 6, 3, and 5.

**Constraints:**

  * `1 <= intevals.length <= 5 * 10^4`
  * `intervals[i].length == 3`
  * `intervals[i] = [l_i, r_i, weight_i]`
  * `1 <= l_i <= r_i <= 10^9`
  * `1 <= weight_i <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach1_test.py`](../../../../../../test/python/dp/lc_3414_maximum_score_of_non_overlapping_intervals/Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach1_test.py) · [`Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach2_test.py`](../../../../../../test/python/dp/lc_3414_maximum_score_of_non_overlapping_intervals/Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach2_test.py) · [`Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach3_test.py`](../../../../../../test/python/dp/lc_3414_maximum_score_of_non_overlapping_intervals/Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach1.py`](./Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach1.py)

```python
class Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach1:
    def maximumWeight(self, intervals: List[List[int]]) -> List[int]:
        n = len(intervals)
        arr = [
            (intervals[i][1], intervals[i][0], intervals[i][2], i)
            for i in range(n)
        ]
        # Sort by right endpoint.
        arr.sort(key=lambda x: x[0])

        dp = [[0] * 5 for _ in range(n + 1)]
        indices = [[[] for _ in range(5)] for _ in range(n + 1)]

        for i in range(n):
            r, l, weight, idx = arr[i]
            # Use binary search to find intervals whose right endpoints are smaller than l.
            k = bisect_left(arr, (l,), hi=i)

            for j in range(1, 5):
                s1 = dp[i][j]
                s2 = dp[k][j - 1] + weight
                if s1 > s2:
                    dp[i + 1][j] = dp[i][j]
                    indices[i + 1][j] = indices[i][j].copy()
                    continue

                new_index = indices[k][j - 1].copy()
                new_index.append(idx)
                new_index.sort()
                if s1 == s2 and indices[i][j] < new_index:
                    new_index = indices[i][j].copy()
                dp[i + 1][j] = s2
                indices[i + 1][j] = new_index

        return indices[n][4]
```

### 🐍 Python 2: ✅ Interval DP + min for the Tiebreak Explained — [`Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach2.py`](./Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach2.py)

#### 📝 Explanation

**Intuition**

Two intervals don't overlap when one ends **strictly** before the other starts - touching at a point counts as overlapping.

The obvious idea is greedy: take the heaviest, then the heaviest that doesn't overlap it. It fails:

One heavy interval can cost two lighter ones worth more together. So an interval can't be decided on its own - but it can be decided if we know what's still reachable after it. And it only has two fates:
- **out** -> the best over everything else
- **in** -> its weight, plus the best over everything that doesn't overlap it, with one less pick left

Both branches ask the same question about a smaller piece of the input. To look those answers up, that piece has to be named by a number - and *"everything that doesn't overlap interval "* is a scattered set, not a number.

That's what sorting by right endpoint buys. Everything ending before your left edge lands at the **front** of the list, so the compatible set is always the first :

It's the *only* reason the sort exists.

Now every sub-question is pinned by two numbers: how many intervals we may still use and how many picks are left. So we can put the answers in a table indexed by them and fill it using DP.

**Approach | DP**

Let's define  as the best result if you may only use the first  intervals and may pick at most .
To fill it, look at the -th interval, it either in the answer or not:
- **out** -> best without it: the cell to the left
- **in** -> collect its weight; everything else must end before it starts, so it comes from the first  with one less pick:

Example

Cells only look **left** and **up-left**, so only two rows live in memory, and four passes handle "at most 4".  keeps "pick nothing" available, which makes each row at most , not exactly .

**The tiebreak (and why comparing per cell is safe)**

Each cell stores . When two choices tie on score, the smaller index list must win:

One  handles both rules, store the score **negated**:

Negating turns "highest score" into "smallest first element"; on ties,  falls through to the index lists, which python compares lexicographically - exactly the required order, on exactly the array you return.

Comparing per cell is greedy and could fail - inserting the same index can flip the order ( beats , but  loses to ) - except every such flip needs one list to be a prefix of the other, and prefixes can't tie on score when weights are at least .

**Complexity**

- Time complexity:  $$O(nlogn)$$ sort + 4 passes with binsearch
- Space complexity:  $$O(n)$$ 2 rows

_Explanation source: [original post](https://leetcode.com/problems/maximum-score-of-non-overlapping-intervals/solutions/8516767/)_

```python
class Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach2:
    def maximumWeight(self, intervals: List[List[int]]) -> List[int]:
        n = len(intervals)
        order = sorted(range(n), key=lambda i: intervals[i][1])  # by right endpoint
        rights = [intervals[i][1] for i in order]

        prev = [(0, ())] * (n + 1)  # k = 0: nothing picked
        for _ in range(4):
            cur = [(0, ())] * (n + 1)
            for p in range(1, n + 1):
                i = order[p - 1]  # take next interval
                l, r, w = intervals[i]
                j = bisect_left(rights, l)  # intervals ending before l
                score, ids = prev[j]
                cur[p] = min((score - w, tuple(sorted(ids + (i,)))), cur[p - 1])
            prev = cur

        return list(prev[n][1])
```

### 🐍 Python 3: Dynamic Programming + Binary Search + python | c++ — [`Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach3.py`](./Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach3.py)

#### 📝 Explanation

**Intuition**

The problem asks us to find up to $4$ non-overlapping intervals that yield the maximum total weight. If there are multiple combinations with the same maximum weight, we must return the one whose indices are lexicographically smallest.

This problem is a variation of the classic **"Weighted Job Scheduling"** problem, which can be efficiently solved using Dynamic Programming (DP) and Binary Search. The core idea is to process intervals in increasing order of their end times and, for each interval, decide whether to include it or not.

**Algorithm**

1. **Format and Sort the Intervals:**
   First, we append the original `index` to each interval so we don't lose track of it after sorting. We convert each interval to a structure containing `(end, start, weight, originalIndex)` and sort the array based on the `end` boundary in ascending order. Sorting by end time allows us to optimally find the latest interval that ends before the current one starts.

2. **Define the DP State:**
   We use a 2D DP array `dp` of size `(N + 1) x 5`, where `N` is the total number of intervals.
   - `dp[i][j]` stores the optimal configuration considering the first `i` sorted intervals and selecting exactly `j` intervals ($0 \le j \le 4$).
   - To elegantly handle the conditions (maximize weight, then minimize lexicographical indices), we store the state as a tuple: `(-totalWeight, sortedIndices)`. Finding the minimum (`min()`) of these tuples inherently prioritizes the largest total weight (because of the negative sign) and then tie-breaks using the lexicographically smallest list of indices.

3. **DP Transitions:**
   We iterate through each interval at index `i`:
   - To find the optimal previous state if we decide to pick this interval, we need the latest interval that does not overlap. We can use binary search (`bisect_left` in Python, `lower_bound` in C++) to find the index `k` of the first interval whose `end` boundary is strictly greater than or equal to our `start`. Since intervals at index `k` and beyond overlap, the valid non-overlapping intervals are up to index `k`, which maps perfectly to `dp[k]`.
   - For each count $j$ from $1$ to $4$, we consider two choices:
     - **Skip** the current interval: The optimal result is identical to the result without this interval, `dp[i][j]`.
     - **Take** the current interval: We add the current interval's weight to `dp[k][j - 1]`. We append the current `originalIndex` to the chosen indices and sort them.
   - We assign `dp[i + 1][j]` the optimal (minimum) choice between skipping and taking.

4. **Result:**
   After checking all intervals, the overall optimal configuration for at most 4 intervals will be stored at `dp[N][4]`. We extract and return the list of indices from this state.

---

**Implementation (Python)**

**Implementation (C++)**

Because C++ compares `std::pair` and `std::vector` identically to Python (element by element), this exact trick ports over perfectly using `pair<long long, vector<int>>`.

---

**Complexity**

- **Time Complexity:** $\mathcal{O}(N \log N)$
  - Formatting and sorting the intervals takes $\mathcal{O}(N \log N)$ time.
  - For each of the $N$ intervals, we execute a binary search which takes $\mathcal{O}(\log N)$ time.
  - The inner loop always runs $4$ times. Inside it, sorting a list of maximum size 4 takes $\mathcal{O}(1)$ time. Thus, filling the DP array is $\mathcal{O}(N \log N)$.
- **Space Complexity:** $\mathcal{O}(N)$
  - The formatted array requires $\mathcal{O}(N)$ space.
  - The `dp` array has dimensions $(N + 1) \times 5$, where each cell stores a numeric value and an array of at most $4$ integers, consuming $\mathcal{O}(N)$ overall memory.

_Explanation source: [original post](https://leetcode.com/problems/maximum-score-of-non-overlapping-intervals/solutions/8516635/)_

```python
class Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach3:
    def maximumWeight(self, intervals: List[List[int]]) -> List[int]:
        # Store as (end, start, weight, originalIndex) and sort by end boundary
        sortedIntervals = [(r, l, weight, i) for i, (l, r, weight) in enumerate(intervals)]
        sortedIntervals.sort(key=lambda x: x[0])

        # dp[i][j] stores a tuple: (-max_weight, lexicographically_smallest_indices)
        dp = [[(0, []) for _ in range(5)] for _ in range(len(intervals) + 1)]

        for i, (end, start, weight, originalIndex) in enumerate(sortedIntervals):
            # Binary search to find the latest non-overlapping interval
            # bisect_left finds the first interval whose end >= current start
            k = bisect_left(sortedIntervals, (start,), hi=i)

            for j in range(1, 5):
                prevWeight, prevIndices = dp[k][j - 1]

                skip = dp[i][j]

                # min() naturally prioritizes the lowest (most negative) weight sum, 
                # then lexicographically smallest sorted indices
                takeWeight = prevWeight - weight
                takeIndices = sorted(prevIndices + [originalIndex])
                take = (takeWeight, takeIndices)

                dp[i + 1][j] = min(skip, take)

        return dp[-1][4][1]
```
