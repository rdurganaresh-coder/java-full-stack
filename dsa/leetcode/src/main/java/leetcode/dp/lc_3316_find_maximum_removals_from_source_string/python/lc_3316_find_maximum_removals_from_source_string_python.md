[← Back to Dynamic Programming](../../README.md)

# 🧩 #3316 — Find Maximum Removals From Source String (Python)

## 📖 Problem Statement

You are given a string `source` of size `n`, a string `pattern` that is a subsequence of `source`, and a **sorted** integer array `targetIndices` that contains **distinct** numbers in the range `[0, n - 1]`.

We define an **operation** as removing a character at an index `idx` from `source` such that:

  * `idx` is an element of `targetIndices`.
  * `pattern` remains a subsequence of `source` after removing the character.



Performing an operation **does not** change the indices of the other characters in `source`. For example, if you remove `'c'` from `"acb"`, the character at index 2 would still be `'b'`.

Return the **maximum** number of _operations_ that can be performed.

**Example 1:**

**Input:** source = "abbaa", pattern = "aba", targetIndices = [0,1,2]

**Output:** 1

**Explanation:**

We can't remove `source[0]` but we can do either of these two operations:

  * Remove `source[1]`, so that `source` becomes `"a_baa"`.
  * Remove `source[2]`, so that `source` becomes `"ab_aa"`.



**Example 2:**

**Input:** source = "bcda", pattern = "d", targetIndices = [0,3]

**Output:** 2

**Explanation:**

We can remove `source[0]` and `source[3]` in two operations.

**Example 3:**

**Input:** source = "dda", pattern = "dda", targetIndices = [0,1,2]

**Output:** 0

**Explanation:**

We can't remove any character from `source`.

**Example 4:**

**Input:** source = "yeyeykyded", pattern = "yeyyd", targetIndices = [0,2,3,4]

**Output:** 2

**Explanation:**

We can remove `source[2]` and `source[3]` in two operations.

**Constraints:**

  * `1 <= n == source.length <= 3 * 10^3`
  * `1 <= pattern.length <= n`
  * `1 <= targetIndices.length <= n`
  * `targetIndices` is sorted in ascending order.
  * The input is generated such that `targetIndices` contains distinct elements in the range `[0, n - 1]`.
  * `source` and `pattern` consist only of lowercase English letters.
  * The input is generated such that `pattern` appears as a subsequence in `source`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3316_FindMaximumRemovalsFromSourceString_test.py`](../../../../../../test/python/dp/lc_3316_find_maximum_removals_from_source_string/Solution3316_FindMaximumRemovalsFromSourceString_test.py)

### 🐍 Python 1: Transitions in Optimisation | Concise and Readable Code  | From Recursion | Dynamic Programming — [`Solution3316_FindMaximumRemovalsFromSourceString.py`](./Solution3316_FindMaximumRemovalsFromSourceString.py)

#### 📝 Explanation

In this post, we’ll walk through how to solve a problem using a recursive approach and then gradually optimize it step-by-step until we reach a highly efficient bottom-up dynamic programming solution. The problem we’re solving is to **maximize removals** from a source string based on a pattern and target indices.

We’ll explore five transitions:
1. Recursive approach (Top-down).
2. Recursive approach with memoization (Top-down DP).
3. Basic bottom-up DP.
4. Optimized bottom-up DP with early base cases.
5. Final streamlined bottom-up DP.

**Problem Statement**

You are given a `source` string, a `pattern`, and a list of `targetIndices`. The goal is to remove characters from `source` such that `pattern` remains a subsequence of `source`, while maximizing the number of removals from `targetIndices`.

---

**1. Recursive Approach (Top-Down)**

We start with a recursive solution where the function `solve()` recursively explores all possibilities: either matching the current character of `source` with `pattern` or skipping to the next character in `source`.

- Time complexity: $$O(2^n)$$ due to exploring all possible combinations of matching or skipping characters.
- Space complexity: $$O(n + m)$$ for recursion depth, where n is the length of the source and m is the length of the pattern.

**Challenges:**
- The recursive approach repeatedly solves the same subproblems, leading to redundant calculations.

---

**2. Recursive Approach with Memoization (Top-Down DP)**

Next, we add memoization to avoid recomputation of overlapping subproblems. By storing previously computed results, we significantly reduce the number of recursive calls.

- Time complexity: $$O(n \cdot m)$$ because each subproblem `(s_ind, p_ind)` is computed at most once.
- Space complexity: $$O(n \cdot m)$$ for storing the `dp` table, where `n` is the length of the `source` and `m` is the length of the `pattern`.

**Improvements:**
- Storing results in the `dp` table to prevent redundant calculations reduces time complexity.
- While this is efficient, it still uses recursion, which can lead to stack overflow for large inputs.

---

**3. Basic Bottom-Up DP**

In the third version, we eliminate recursion and solve the problem iteratively using a bottom-up DP approach. This allows us to avoid stack overflow and directly build up the solution from the base cases.

- Time complexity: $$O(n \cdot m)$$ because each state `(s_ind, p_ind)` is computed once.
- Space complexity: $$O(n \cdot m)$$ for the DP table.

**Improvements:**
- Transitioning from recursion to iteration improves efficiency and avoids depth limit issues.
- The code now works directly with a DP table from the base cases upward.

---

**4. Optimized Bottom-Up DP with Early Base Cases**

We further optimize the DP solution by handling some base cases earlier. This makes the inner loops simpler and more efficient.

- Time complexity: $$O(n \cdot m)$$ because we still need to process each combination of `source` and `pattern` indices.
- Space complexity: $$O(n \cdot m)$$ for the DP table.

**Improvements:**
- We handle the case where `p_ind == P` outside the main loop, which simplifies the nested loops and improves clarity.

---

**5. Final Streamlined Bottom-Up DP**

In this final version, we streamline the logic even further by removing unnecessary variables. Thus, making the code more concise and easier to read.

- Time complexity: $$O(n \cdot m)$$ for filling the DP table.
- Space complexity: $$O(n \cdot m)$$ for the DP table.

---

**Conclusion**

We started with a recursive approach and gradually transformed it into a highly optimized bottom-up dynamic programming solution. Along the way, we reduced redundant calculations, simplified decision-making, and streamlined the code for clarity and efficiency.

**Key Takeaways:**
- Transitioning from recursion to iterative DP can eliminate depth-limit issues and make the solution more efficient.
- Memoization helps reduce redundant calculations but can still be improved by fully adopting a bottom-up approach.
- Simplifying base cases and consolidating decision logic makes the final solution both efficient and easy to understand.

_Explanation source: [original post](https://leetcode.com/problems/find-maximum-removals-from-source-string/solutions/5930728/)_

```python
class Solution3316_FindMaximumRemovalsFromSourceString:
    def maxRemovals(self, source: str, pattern: str, targetIndices: List[int]) -> int:
        INF = 1e4
        S = len(source)
        P = len(pattern)
        indices = set(targetIndices)
        dp = [[-1] * (P + 1) for _ in range(S + 1)]

        def solve(s_ind, p_ind):
            if dp[s_ind][p_ind] != -1:
                return dp[s_ind][p_ind]

            if s_ind == S:
                if p_ind == P:
                    dp[s_ind][p_ind] = 0
                    return 0
                dp[s_ind][p_ind] = -INF
                return -INF

            isTargetIndex = s_ind in indices
            if p_ind == P:
                dp[s_ind][p_ind] = solve(s_ind + 1, p_ind) + isTargetIndex
                return dp[s_ind][p_ind]

            maxi = -INF
            if source[s_ind] == pattern[p_ind]:
                maxi = max(maxi, solve(s_ind + 1, p_ind + 1))

            maxi = max(maxi, solve(s_ind + 1, p_ind) + isTargetIndex)

            dp[s_ind][p_ind] = maxi
            return maxi

        res = solve(0, 0)
        return res
```
