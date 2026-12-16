[← Back to Dynamic Programming](../../README.md)

# 🧩 #2900 — Longest Unequal Adjacent Groups Subsequence I (Python)

## 📖 Problem Statement

You are given a string array `words` and a **binary** array `groups` both of length `n`.

A subsequence of `words` is **alternating** if for any two _consecutive_ strings in the sequence, their corresponding elements at the _same_ indices in `groups` are **different** (that is, there _cannot_ be consecutive 0 or 1).

Your task is to select the **longest alternating** subsequence from `words`.

Return _the selected subsequence. If there are multiple answers, return**any** of them._

**Note:** The elements in `words` are distinct.

**Example 1:**

**Input:** words = ["e","a","b"], groups = [0,0,1]

**Output:** ["e","b"]

**Explanation:** A subsequence that can be selected is `["e","b"]` because `groups[0] != groups[2]`. Another subsequence that can be selected is `["a","b"]` because `groups[1] != groups[2]`. It can be demonstrated that the length of the longest subsequence of indices that satisfies the condition is `2`.

**Example 2:**

**Input:** words = ["a","b","c","d"], groups = [1,0,1,1]

**Output:** ["a","b","c"]

**Explanation:** A subsequence that can be selected is `["a","b","c"]` because `groups[0] != groups[1]` and `groups[1] != groups[2]`. Another subsequence that can be selected is `["a","b","d"]` because `groups[0] != groups[1]` and `groups[1] != groups[3]`. It can be shown that the length of the longest subsequence of indices that satisfies the condition is `3`.

**Constraints:**

  * `1 <= n == words.length == groups.length <= 100`
  * `1 <= words[i].length <= 10`
  * `groups[i]` is either `0` or `1.`
  * `words` consists of **distinct** strings.
  * `words[i]` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach1_test.py`](../../../../../../test/python/dp/lc_2900_longest_unequal_adjacent_groups_subsequence_i/Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach1_test.py) · [`Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach2_test.py`](../../../../../../test/python/dp/lc_2900_longest_unequal_adjacent_groups_subsequence_i/Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach2_test.py) · [`Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach3_test.py`](../../../../../../test/python/dp/lc_2900_longest_unequal_adjacent_groups_subsequence_i/Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach1.py`](./Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach1.py)

```python
class Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach1:
    def getLongestSubsequence(
        self, words: List[str], groups: List[int]
    ) -> List[str]:
        n = len(words)
        dp = [1] * n
        prev = [-1] * n
        max_len, end_index = 1, 0

        for i in range(1, n):
            best_len, best_prev = 1, -1
            for j in range(i - 1, -1, -1):
                if groups[i] != groups[j] and dp[j] + 1 > best_len:
                    best_len, best_prev = dp[j] + 1, j
            dp[i] = best_len
            prev[i] = best_prev
            if dp[i] > max_len:
                max_len, end_index = dp[i], i

        res = []
        i = end_index
        while i != -1:
            res.append(words[i])
            i = prev[i]
        return res[::-1]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach2.py`](./Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach2.py)

```python
class Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach2:
    def getLongestSubsequence(self, words: List[str], groups: List[int]) -> List[str]:
        return [words[0]] + [words[i] for i in range(1, len(groups)) if groups[i] != groups[i - 1]]
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach3.py`](./Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach3.py)

#### 📝 Explanation

---
---

**💡 Intuition**

We want to build the **longest subsequence** from the `words` list such that **no two consecutive words** in the result belong to the **same group**.

---

**🧠 Approach**

1. Initialize an empty list `ans` to store the final result.
2. Iterate over the `words` and their corresponding `groups`.
3. Track the `last` group added to `ans`.
4. If the current group is different from `last`, add the word to `ans` and update `last`.
5. Return the result list.

This is a simple greedy algorithm — always include a word if it belongs to a different group than the previous one in the result.

---

**📊 Complexity**

* **Time Complexity**: $O(n)$, where *n* is the number of words (one pass through the list).
* **Space Complexity**: $O(n)$ in the worst case (if all groups are different).

----

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/longest-unequal-adjacent-groups-subsequence-i/solutions/6745784/)_

```python
class Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach3:
    def getLongestSubsequence(self, words, groups):
        result = []
        last = -1
        for i in range(len(words)):
            if groups[i] != last:
                result.append(words[i])
                last = groups[i]
        return result
```
