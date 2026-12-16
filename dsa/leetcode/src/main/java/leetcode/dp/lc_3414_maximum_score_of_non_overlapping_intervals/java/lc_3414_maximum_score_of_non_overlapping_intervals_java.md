<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3414 — Maximum Score of Non-overlapping Intervals

### *Dynamic Programming · Array, Binary Search, Dynamic Programming, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3414** | 🔴 Hard | Array, Binary Search, Dynamic Programming, Sorting | [`Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach1.java`](./Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach1.java) · [`Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach2.java`](./Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach2.java) · [`Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach3.java`](./Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-score-of-non-overlapping-intervals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach1.java`](./Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach1.java)

```java
import java.util.*;

public class Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach1 {

    public int[] maximumWeight(List<List<Integer>> intervals) {
        int n = intervals.size();
        int[][] arr = new int[n][4];
        for (int i = 0; i < n; i++) {
            arr[i][0] = intervals.get(i).get(0);
            arr[i][1] = intervals.get(i).get(1);
            arr[i][2] = intervals.get(i).get(2);
            arr[i][3] = i;
        }
        // Sort by right endpoint.
        Arrays.sort(arr, (a, b) -> Integer.compare(a[1], b[1]));

        long[][] dp = new long[n + 1][5];
        List<Integer>[][] indices = new List[n + 1][5];
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j < 5; j++) {
                indices[i][j] = new ArrayList<>();
            }
        }

        for (int i = 0; i < n; i++) {
            int l = arr[i][0],
                weight = arr[i][2],
                idx = arr[i][3];
            // Use binary search to find intervals whose right endpoints are smaller than l.
            int k = binarySearch(arr, i, l);

            for (int j = 1; j < 5; j++) {
                long s1 = dp[i][j];
                long s2 = dp[k][j - 1] + weight;
                if (s1 > s2) {
                    dp[i + 1][j] = dp[i][j];
                    indices[i + 1][j] = new ArrayList<>(indices[i][j]);
                    continue;
                }

                List<Integer> newIndex = new ArrayList<>(indices[k][j - 1]);
                newIndex.add(idx);
                Collections.sort(newIndex);
                if (s1 == s2 && compareLists(indices[i][j], newIndex) < 0) {
                    newIndex = new ArrayList<>(indices[i][j]);
                }
                dp[i + 1][j] = s2;
                indices[i + 1][j] = newIndex;
            }
        }

        List<Integer> result = indices[n][4];
        int[] ans = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }
        return ans;
    }

    private int binarySearch(int[][] arr, int end, int target) {
        int left = 0,
            right = end;
        while (left < right) {
            int mid = (left + right) / 2;
            if (arr[mid][1] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    private int compareLists(List<Integer> a, List<Integer> b) {
        int minLen = Math.min(a.size(), b.size());
        for (int i = 0; i < minLen; i++) {
            if (!a.get(i).equals(b.get(i))) {
                return Integer.compare(a.get(i), b.get(i));
            }
        }
        return Integer.compare(a.size(), b.size());
    }
}
```

### 💡 Approach 2: ✅ Interval DP + min for the Tiebreak Explained — [`Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach2.java`](./Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach2.java)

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

```java
import java.util.*;

public class Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach2 {
    public int[] maximumWeight(List<List<Integer>> intervals) {
        int n = intervals.size();
        int[][] iv = new int[n][3];
        for (int i = 0; i < n; i++)
            for (int c = 0; c < 3; c++) iv[i][c] = intervals.get(i).get(c);

        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i;
        Arrays.sort(order, (a, b) -> iv[a][1] - iv[b][1]);
        int[] rights = new int[n];
        for (int p = 0; p < n; p++) rights[p] = iv[order[p]][1];

        long[] prevScore = new long[n + 1];
        int[][] prevIds = new int[n + 1][0];
        for (int k = 0; k < 4; k++) {
            long[] curScore = new long[n + 1];
            int[][] curIds = new int[n + 1][0];
            for (int p = 1; p <= n; p++) {
                int i = order[p - 1];  // take next interval
                int l = iv[i][0], w = iv[i][2];
                int lo = 0, hi = n;  // lower_bound: intervals ending before l
                while (lo < hi) { 
                    int mid = (lo + hi) >>> 1; 
                    if (rights[mid] < l) lo = mid + 1; 
                    else hi = mid; 
                }

                long takeScore = prevScore[lo] + w;
                int[] takeIds = insertSorted(prevIds[lo], i);
                if (better(takeScore, takeIds, curScore[p - 1], curIds[p - 1])) {
                    curScore[p] = takeScore; 
                    curIds[p] = takeIds;
                } else {
                    curScore[p] = curScore[p - 1]; 
                    curIds[p] = curIds[p - 1];
                }
            }
            prevScore = curScore; prevIds = curIds;
        }
        return prevIds[n];
    }

    private static boolean better(long s1, int[] a, long s2, int[] b) {
        if (s1 != s2) return s1 > s2;  // higher score wins
        int m = Math.min(a.length, b.length);
        for (int i = 0; i < m; i++)
            if (a[i] != b[i]) return a[i] < b[i];  // then lexicographically smaller
        return a.length < b.length;
    }

    private static int[] insertSorted(int[] ids, int x) {
        int[] out = new int[ids.length + 1];
        int i = 0;
        while (i < ids.length && ids[i] < x) { 
            out[i] = ids[i]; 
            i++; 
        }
        out[i] = x;
        for (; i < ids.length; i++) 
            out[i + 1] = ids[i];
        return out;
    }
}
```

### 💡 Approach 3: ᯓ★ Trust me it's not Hard! • (Take/Skip) DP Rec+Memo → Tab ⚡︎ • Easy Explanation!✈︎ — [`Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach3.java`](./Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach3.java)

#### 📝 Explanation

***Play to Dominate not just win!***

**[ᯓ★ Jump To Code!](#code)**

**⧉ What Do We Need?**

- We can choose **at most 4 intervals**.
- Chosen intervals must be **non-overlapping**.
- We want the **maximum total weight**.
- If multiple choices have the same maximum weight, return the **lexicographically smallest indices**.
- Duplicate intervals can exist, but since identical intervals have the same effect, we only keep the **smallest original index** among duplicates.

**⧉ Intuition**

For every interval, we have two choices:

- **Skip** it → move to the next interval.
- **Take** it → add its weight and jump to the first interval that does not overlap.

- If the weights are equal, `pair` automatically compares the index vectors lexicographically.

**⧉ Approach With Visualization!**

**Step 1 : Remove Duplicate Intervals**

We use:

For every interval, we check whether it already exists:

If it already exists, we skip it. So for:

we keep only:

- smallest index is always the best choice.

**Step 2 : Sort the Intervals**

Because `originalIndex` is a `map`, the intervals are stored in sorted order automatically:

**Step 3 : Find the Next Valid Interval**

For interval `[left, right]`, the next interval must satisfy:

because intervals sharing a boundary are considered overlapping. We use `upper_bound()` to find the first valid interval.

**Step 4 : The DP**

For every interval:

When taking:

and we add the original index. Finally:

chooses the better result.

**Step 5 : Why Store Negative Weight?**

Suppose two possible solutions have the same weight:

We store both as:

Now:

- Since the weights are equal,
moves to the second part of the pair:

For example:

- The weights are equal,
so the vectors are compared lexicographically: `[1, 6] < [2, 5]`

Therefore:

So the logic becomes:

- Different weights
→ choose the larger weight

- Same weight
→ choose the lexicographically smaller index array

**Complete Flow**

---
**Approach 1: Recursion + Memoization**

**Approach 2: Tabulation (Bottom-Up)**

---

**ᯓ★ Complexity**

Let `n` be the number of (duplicate-free) intervals.

**Time complexity:**

- Inserting/checking intervals in `map` → `O(n log n)`
- Finding `nextIndex` using `upper_bound` → `O(n log n)`
- DP → `O(n)`, because `k` is at most `4`
- Sorting selected indices → at most 4 elements, effectively `O(1)`

**Space complexity:**

We store the intervals, next indices, and DP states:

---

***If you found this article helpful!***

***follow for more HighQuality articles!***

_Explanation source: [original post](https://leetcode.com/problems/maximum-score-of-non-overlapping-intervals/solutions/8516664/)_

```java
import java.util.*;

public class Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach3 {
    static class State implements Comparable<State> {
        long score;
        List<Integer> indices;

        State(long score, List<Integer> indices) {
            this.score = score;
            this.indices = indices;
        }

        // Mirrors C++ pair<long long, vector<int>>:
        // compare score first, then compare indices lexicographically
        public int compareTo(State other) {
            if (this.score != other.score)
                return Long.compare(this.score, other.score);
            int len = Math.min(this.indices.size(), other.indices.size());
            for (int i = 0; i < len; i++) {
                int cmp = Integer.compare(this.indices.get(i), other.indices.get(i));
                if (cmp != 0) return cmp;
            }
            return Integer.compare(this.indices.size(), other.indices.size());
        }
    }

    int n;
    int[][] intervals;   // sorted, duplicate-free {left, right, weight}
    int[] origIdx;       // origIdx[i] = original index of intervals[i]
    int[] nextIndex;
    State[][] dp;

    public int[] maximumWeight(List<List<Integer>> a) {
        // Remove duplicates, keeping the smallest original index
        Map<String, Integer> originalIndex = new LinkedHashMap<>();
        for (int i = 0; i < a.size(); i++) {
            List<Integer> iv = a.get(i);
            String key = iv.get(0) + "," + iv.get(1) + "," + iv.get(2);
            if (!originalIndex.containsKey(key)) {
                originalIndex.put(key, i);
            }
        }

        List<int[]> withIndex = new ArrayList<>();
        for (Map.Entry<String, Integer> e : originalIndex.entrySet()) {
            String[] parts = e.getKey().split(",");
            withIndex.add(new int[]{
                Integer.parseInt(parts[0]),
                Integer.parseInt(parts[1]),
                Integer.parseInt(parts[2]),
                e.getValue()
            });
        }

        withIndex.sort((x, y) -> {
            if (x[0] != y[0]) return Integer.compare(x[0], y[0]);
            if (x[1] != y[1]) return Integer.compare(x[1], y[1]);
            return Integer.compare(x[2], y[2]);
        });

        n = withIndex.size();
        intervals = new int[n][3];
        origIdx = new int[n];
        for (int i = 0; i < n; i++) {
            intervals[i][0] = withIndex.get(i)[0];
            intervals[i][1] = withIndex.get(i)[1];
            intervals[i][2] = withIndex.get(i)[2];
            origIdx[i] = withIndex.get(i)[3];
        }

        nextIndex = new int[n];
        for (int i = 0; i < n; i++) {
            int right = intervals[i][1];
            int lo = 0, hi = n;
            while (lo < hi) {
                int mid = (lo + hi) / 2;
                if (intervals[mid][0] > right) hi = mid;
                else lo = mid + 1;
            }
            nextIndex[i] = lo;
        }

        dp = new State[n + 1][5];

        List<Integer> resultList = solve(0, 4).indices;
        int[] result = new int[resultList.size()];
        for (int i = 0; i < result.length; i++) result[i] = resultList.get(i);
        return result;
    }

    private State solve(int i, int k) {
        if (i == n || k == 0) return new State(0, new ArrayList<>());
        if (dp[i][k] != null) return dp[i][k];

        State skip = solve(i + 1, k);

        int weight = intervals[i][2];
        State takeNext = solve(nextIndex[i], k - 1);

        long takeScore = takeNext.score - weight;
        List<Integer> takeIndices = new ArrayList<>(takeNext.indices);
        takeIndices.add(origIdx[i]);
        Collections.sort(takeIndices);
        State take = new State(takeScore, takeIndices);

        State best = (skip.compareTo(take) <= 0) ? skip : take;
        dp[i][k] = best;
        return best;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3414_maximum_score_of_non_overlapping_intervals/java/Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach1Test.java)
- [`Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3414_maximum_score_of_non_overlapping_intervals/java/Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach2Test.java)
- [`Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3414_maximum_score_of_non_overlapping_intervals/java/Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
