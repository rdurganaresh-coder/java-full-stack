[← Back to Binary Search](../../README.md)

# 🧩 #3261 — Count Substrings That Satisfy K-Constraint II (Python)

## 📖 Problem Statement

You are given a **binary** string `s` and an integer `k`.

You are also given a 2D integer array `queries`, where `queries[i] = [l_i, r_i]`.

A **binary string** satisfies the **k-constraint** if **either** of the following conditions holds:

  * The number of `0`'s in the string is at most `k`.
  * The number of `1`'s in the string is at most `k`.



Return an integer array `answer`, where `answer[i]` is the number of substrings of `s[l_i..r_i]` that satisfy the **k-constraint**.

**Example 1:**

**Input:** s = "0001111", k = 2, queries = [[0,6]]

**Output:** [26]

**Explanation:**

For the query `[0, 6]`, all substrings of `s[0..6] = "0001111"` satisfy the k-constraint except for the substrings `s[0..5] = "000111"` and `s[0..6] = "0001111"`.

**Example 2:**

**Input:** s = "010101", k = 1, queries = [[0,5],[1,4],[2,3]]

**Output:** [15,9,3]

**Explanation:**

The substrings of `s` with a length greater than 3 do not satisfy the k-constraint.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.
  * `1 <= k <= s.length`
  * `1 <= queries.length <= 10^5`
  * `queries[i] == [l_i, r_i]`
  * `0 <= l_i <= r_i < s.length`
  * All queries are distinct.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3261_CountSubstringsThatSatisfyKConstraintIi_test.py`](../../../../../../test/python/binary_search/lc_3261_count_substrings_that_satisfy_k_constraint_ii/Solution3261_CountSubstringsThatSatisfyKConstraintIi_test.py)

### 🐍 Python 1: [Python 3] Explanation with pictures, Sliding Window + Presum + Binary Search — [`Solution3261_CountSubstringsThatSatisfyKConstraintIi.py`](./Solution3261_CountSubstringsThatSatisfyKConstraintIi.py)

#### 📝 Explanation

**Intuition**

We first need to find the distribution of valid strings. For each index, if we treat it as the right boundary, how far can it extend to the left? This is a straightforward sliding window problem. We adjust the left boundary to ensure the number of 0s and 1s in the current window does not exceed $k$. We record the cooresponding `left` of each `right` in array `L`.

For each query, it specifies that the subarray must be within the range $[L_i, R_i]$

In other words, for every index $right$ in the range $[L_i, R_i]$, we need to count how many valid subarrays end at $right$.

There are two possibilities for each right boundary:
- Case1. If its corresponding left is $\ge L_i$, then there are `right - left + 1` valid subarrays.

- Case 2. If its left is $< L_i$, it means some subarrays are out of bounds. The valid ones must start from $L_i$, so there are only `right - Li + 1` valid subarrays.

Do we have to distinguish these two cases for each index? Fortunately no, since the left boundary moves monotonically increases as right increases, there is a split point:
- To the right of this point, the left boundaries are $\ge L_i$ (Case 1)
- To the left, they are $< L_i$ (Case 2).

We can use binary search to find this split point, then calculate the total count for both parts: the left part can be calculated as an arithmetic progression, the right part can be calculated efficiently using a prefix sum.

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-that-satisfy-k-constraint-ii/solutions/7592905/)_

```python
class Solution3261_CountSubstringsThatSatisfyKConstraintIi:
    def countKConstraintSubstrings(self, S: str, k: int, Q: List[List[int]]) -> List[int]:
        l, n = 0, len(S)
        cnt, L, ans = [0, 0], [], []

        for r in range(n):
            cnt[int(S[r])] += 1
            while l < r and min(cnt) > k:
                cnt[int(S[l])] -= 1
                l += 1
            L.append(l)

        V = [r - L[r] + 1 for r in range(n)]
        P = list(accumulate(V, initial=0))
        for li, ri in Q:
            k = bisect_left(L, li, lo=li, hi=ri+1)
            lft = k - li
            c1 = (1 + lft) * lft // 2
            c2 = P[ri + 1] - P[k]
            ans.append(c1 + c2)

        return ans
```
