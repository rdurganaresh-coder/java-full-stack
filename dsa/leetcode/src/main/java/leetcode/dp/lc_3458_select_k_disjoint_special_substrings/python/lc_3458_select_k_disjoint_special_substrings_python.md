[← Back to Dynamic Programming](../../README.md)

# 🧩 #3458 — Select K Disjoint Special Substrings (Python)

## 📖 Problem Statement

Given a string `s` of length `n` and an integer `k`, determine whether it is possible to select `k` disjoint **special substrings**.

A **special substring** is a substring where:

  * Any character present inside the substring should not appear outside it in the string.
  * The substring is not the entire string `s`.



**Note** that all `k` substrings must be disjoint, meaning they cannot overlap.

Return `true` if it is possible to select `k` such disjoint special substrings; otherwise, return `false`.

**Example 1:**

**Input:** s = "abcdbaefab", k = 2

**Output:** true

**Explanation:**

  * We can select two disjoint special substrings: `"cd"` and `"ef"`.
  * `"cd"` contains the characters `'c'` and `'d'`, which do not appear elsewhere in `s`.
  * `"ef"` contains the characters `'e'` and `'f'`, which do not appear elsewhere in `s`.



**Example 2:**

**Input:** s = "cdefdc", k = 3

**Output:** false

**Explanation:**

There can be at most 2 disjoint special substrings: `"e"` and `"f"`. Since `k = 3`, the output is `false`.

**Example 3:**

**Input:** s = "abeabe", k = 0

**Output:** true

**Constraints:**

  * `2 <= n == s.length <= 5 * 10^4`
  * `0 <= k <= 26`
  * `s` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3458_SelectKDisjointSpecialSubstrings_Approach1_test.py`](../../../../../../test/python/dp/lc_3458_select_k_disjoint_special_substrings/Solution3458_SelectKDisjointSpecialSubstrings_Approach1_test.py) · [`Solution3458_SelectKDisjointSpecialSubstrings_Approach2_test.py`](../../../../../../test/python/dp/lc_3458_select_k_disjoint_special_substrings/Solution3458_SelectKDisjointSpecialSubstrings_Approach2_test.py) · [`Solution3458_SelectKDisjointSpecialSubstrings_Approach3_test.py`](../../../../../../test/python/dp/lc_3458_select_k_disjoint_special_substrings/Solution3458_SelectKDisjointSpecialSubstrings_Approach3_test.py)

### 🐍 Python 1: Simple DP, Python, O(N) — [`Solution3458_SelectKDisjointSpecialSubstrings_Approach1.py`](./Solution3458_SelectKDisjointSpecialSubstrings_Approach1.py)

#### 📝 Explanation

**Intuition**

Hash + DP

**Approach**

1. Find the first and last occurence of each character.
2. For each character c, for each other character in between [first[c], last[c]], use its first and last occurence to expand the first and last occurence of c.
3. Use dynamic programming to find the the maximum disjoint substring you can form using s[:i], denoted as dp[i].

**Complexity**

- Time complexity:
O(N)

- Space complexity:
O(N)

_Explanation source: [original post](https://leetcode.com/problems/select-k-disjoint-special-substrings/solutions/6427928/)_

```python
class Solution3458_SelectKDisjointSpecialSubstrings_Approach1:
    def maxSubstringLength(self, s: str, k: int) -> bool:
        # get first and last position
        first, end = {}, {}
        for i, c in enumerate(s):
            if c not in first:
                first[c] = i
            end[c] = i


        # expand first and end interval for each character, O(26*N)
        for c in first:
            for i in range(first[c], end[c]):
                m = s[i]
                first[c] = min(first[c], first[m])
                end[c] = max(end[c], end[m])

        # dp[i] means maximal disjoint substrings we can form using s[:i]
        n = len(s)
        dp = [0 for _ in range(n + 1)]
        for i, c in enumerate(s):
            dp[i + 1] = dp[i]
            if end[c] == i and (first[c] != 0 or i != n - 1):
                dp[i + 1] = max(dp[i + 1], 1 + dp[first[c]])
        return dp[-1] >= k
```

### 🐍 Python 2: [Python] Only 26 Starts — [`Solution3458_SelectKDisjointSpecialSubstrings_Approach2.py`](./Solution3458_SelectKDisjointSpecialSubstrings_Approach2.py)

#### 📝 Explanation

Each character `c` has an interval `info[c] = [start, end]` denoting the first and last occurrence of `c` in `S`.

Consider a special substring that starts with character `c`.  It must start at `info[c][0]`.  We can then greedily find the smallest substring starting from this point that is special.

Now we want the largest set of these substrings that are not overlapping.  This is a known problem with a solution of greedily taking the interval with the smallest endpoint that works.

_Explanation source: [original post](https://leetcode.com/problems/select-k-disjoint-special-substrings/solutions/6429244/)_

```python
class Solution3458_SelectKDisjointSpecialSubstrings_Approach2:
    def maxSubstringLength(self, S: str, K: int) -> bool:
        N = len(S)
        info = {}  # start end
        for i, c in enumerate(S):
            info.setdefault(c, [i, i])
            info[c][1] = i

        intervals = []
        for start, end in info.values():
            i = start
            while i <= end:
                s, e = info[S[i]]
                if e > end:
                    end = e
                if s < start:
                    break
                i += 1
            else:
                if start != 0 or end != N - 1:
                    intervals.append([start, end])

        ans = 0
        floor = -1
        intervals.sort(key=lambda e: e[1])
        for start, end in intervals:
            if start > floor:
                floor = end
                ans += 1
        return ans >= K
```

### 🐍 Python 3: 🔥 [Greedy + Interval Merging] Find k Disjoint Special Substrings — [`Solution3458_SelectKDisjointSpecialSubstrings_Approach3.py`](./Solution3458_SelectKDisjointSpecialSubstrings_Approach3.py)

#### 📝 Explanation

**✨ Problem Restatement**

We’re given a string s and an integer k.
We need to determine if we can select k disjoint substrings such that:

- Every character in the substring appears only inside it (not outside).
- The substring is not equal to the entire string.
- Substrings must be disjoint.

Return `true` if possible, otherwise `false`.
**Intuition**

Think of each character as defining an interval from its first occurrence to its last occurrence.
A substring can only be “special” if it completely contains all occurrences of every character inside it.

Example:

- `"aa"` in `"aabb"` is valid (all `a`s are inside).

- `"aba"` in `"abac"` is not valid (because the last `c` lies outside).

👉 This is very similar to partition labels.

So the problem reduces to:

1. Find all “closed intervals” in the string where all chars inside are fully contained.

2. Count how many disjoint intervals we can take.

3. Return `true` if `count ≥ k`.

**Approach**

1. Record `first[c]` and `last[c]` for every character.

2. For each char, build its minimal valid substring `[first[c], last[c]]`.

    - While scanning inside `[start, end]`, extend `end` if another char’s last index is outside.

    - If any char starts before `start`, discard (not closed).

3. Keep substrings that are valid and not equal to the entire string.

4. Sort intervals by their `end`.

5. Greedily select the maximum number of disjoint substrings (classic interval scheduling).

6. Check if the `count ≥ k`.

**Complexity**

- Time complexity:
Sorting intervals: $$O(n log n)$$

- Space complexity:
Extra space: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/select-k-disjoint-special-substrings/solutions/7087228/)_

```python
class Solution3458_SelectKDisjointSpecialSubstrings_Approach3:
    def maxSubstringLength(self, s: str, k: int) -> bool:
        n = len(s)
        first = {}
        last = {}

        # Step 1: record first and last occurrence
        for i, ch in enumerate(s):
            if ch not in first:
                first[ch] = i
            last[ch] = i

        intervals = []

        # Step 2: find closed intervals
        for ch in first:
            start, end = first[ch], last[ch]
            valid = True
            i = start
            while i <= end:
                d = s[i]
                if first[d] < start:
                    valid = False
                    break
                end = max(end, last[d])
                i += 1

            if valid and (start > 0 or end < n - 1):
                intervals.append((start, end))

        # Step 3: interval scheduling
        intervals.sort(key=lambda x: x[1])
        count, prev_end = 0, -1
        for start, end in intervals:
            if start > prev_end:
                count += 1
                prev_end = end
                if count >= k:
                    return True

        return False
```
