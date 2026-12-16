[← Back to Dynamic Programming](../../README.md)

# 🧩 #2901 — Longest Unequal Adjacent Groups Subsequence II (Python)

## 📖 Problem Statement

You are given a string array `words`, and an array `groups`, both arrays having length `n`.

The **hamming distance** between two strings of equal length is the number of positions at which the corresponding characters are **different**.

You need to select the **longest** subsequence from an array of indices `[0, 1, ..., n - 1]`, such that for the subsequence denoted as `[i_0, i_1, ..., i_k-1]` having length `k`, the following holds:

  * For **adjacent** indices in the subsequence, their corresponding groups are **unequal** , i.e., `groups[i_j] != groups[i_j+1]`, for each `j` where `0 < j + 1 < k`.
  * `words[i_j]` and `words[i_j+1]` are **equal** in length, and the **hamming distance** between them is `1`, where `0 < j + 1 < k`, for all indices in the subsequence.



Return _a string array containing the words corresponding to the indices**(in order)** in the selected subsequence_. If there are multiple answers, return _any of them_.

**Note:** strings in `words` may be **unequal** in length.

**Example 1:**

**Input:** words = ["bab","dab","cab"], groups = [1,2,2]

**Output:**["bab","cab"]

**Explanation:** A subsequence that can be selected is `[0,2]`.

  * `groups[0] != groups[2]`
  * `words[0].length == words[2].length`, and the hamming distance between them is 1.



So, a valid answer is `[words[0],words[2]] = ["bab","cab"]`.

Another subsequence that can be selected is `[0,1]`.

  * `groups[0] != groups[1]`
  * `words[0].length == words[1].length`, and the hamming distance between them is `1`.



So, another valid answer is `[words[0],words[1]] = ["bab","dab"]`.

It can be shown that the length of the longest subsequence of indices that satisfies the conditions is `2`.

**Example 2:**

**Input:** words = ["a","b","c","d"], groups = [1,2,3,4]

**Output:**["a","b","c","d"]

**Explanation:** We can select the subsequence `[0,1,2,3]`.

It satisfies both conditions.

Hence, the answer is `[words[0],words[1],words[2],words[3]] = ["a","b","c","d"]`.

It has the longest length among all subsequences of indices that satisfy the conditions.

Hence, it is the only answer.

**Constraints:**

  * `1 <= n == words.length == groups.length <= 1000`
  * `1 <= words[i].length <= 10`
  * `1 <= groups[i] <= n`
  * `words` consists of **distinct** strings.
  * `words[i]` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach1_test.py`](../../../../../../test/python/dp/lc_2901_longest_unequal_adjacent_groups_subsequence_ii/Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach1_test.py) · [`Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2_test.py`](../../../../../../test/python/dp/lc_2901_longest_unequal_adjacent_groups_subsequence_ii/Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2_test.py) · [`Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach3_test.py`](../../../../../../test/python/dp/lc_2901_longest_unequal_adjacent_groups_subsequence_ii/Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach1.py`](./Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach1.py)

```python
class Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach1:
    def getWordsInLongestSubsequence(
        self, words: List[str], groups: List[int]
    ) -> List[str]:
        n = len(groups)
        dp = [1] * n
        prev_ = [-1] * n
        max_index = 0

        for i in range(1, n):
            for j in range(i):
                if (
                    self.check(words[i], words[j])
                    and dp[j] + 1 > dp[i]
                    and groups[i] != groups[j]
                ):
                    dp[i] = dp[j] + 1
                    prev_[i] = j
            if dp[i] > dp[max_index]:
                max_index = i

        ans = []
        i = max_index
        while i >= 0:
            ans.append(words[i])
            i = prev_[i]
        ans.reverse()
        return ans

    def check(self, s1: str, s2: str) -> bool:
        if len(s1) != len(s2):
            return False
        diff = 0
        for c1, c2 in zip(s1, s2):
            if c1 != c2:
                diff += 1
                if diff > 1:
                    return False
        return diff == 1
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2.py`](./Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2.py)

#### 📝 Explanation

----
----

---

**🧠 Intuition**

We want the longest subsequence of words where:

1. Each word differs from the previous by exactly one character (Hamming distance = 1).
2. The group ID of each word in the subsequence must differ from the previous word's group ID.

---

**⚙️ Approach**

1. Iterate through each word as a starting point.
2. Use recursion with memoization to:

   * Track the current index, last group, and last word.
   * Try both "taking" and "skipping" the current word.
3. For the "take" condition:

   * Ensure the current word has the same length as the previous.
   * Hamming distance is exactly 1.
   * Group is different from the previous.
4. Return the longest valid subsequence found.

---

**⏱ Complexity**

* **Time complexity:**
  $O(n^2 \cdot m)$ where $n$ is the number of words and $m$ is the word length (for Hamming distance comparison).

* **Space complexity:**
  $O(n^2)$ due to memoization cache storing combinations of indices, group IDs, and words.

---

**Code Implementations**

_Explanation source: [original post](https://leetcode.com/problems/longest-unequal-adjacent-groups-subsequence-ii/solutions/6749423/)_

```python
class Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2:
    def getWordsInLongestSubsequence(self, words, groups):
        from functools import lru_cache

        def hamming_dist(w1, w2):
            return sum(a != b for a, b in zip(w1, w2)) == 1

        n = len(words)
        @lru_cache(None)
        def dfs(i, last_group, last_word):
            if i == n:
                return []
            take = []
            if len(words[i]) == len(last_word) and hamming_dist(last_word, words[i]) and groups[i] != last_group:
                take = [words[i]] + dfs(i + 1, groups[i], words[i])
            skip = dfs(i + 1, last_group, last_word)
            return take if len(take) > len(skip) else skip

        res = []
        for i in range(n):
            curr = [words[i]] + dfs(i + 1, groups[i], words[i])
            if len(curr) > len(res):
                res = curr
        return res
```

### 🐍 Python 3: ✅ Six Simple Lines of Code — [`Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach3.py`](./Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach3.py)

```python
class Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach3:
    def getWordsInLongestSubsequence(self, w: List[str], g: List[int]) -> List[str]:
        dp = []
        for s,g1 in zip(w,g):
            dp.append(max((q for t,g2,q in zip(w,g,dp) 
                    if g1!=g2 and len(s)==len(t) and sum(map(ne,s,t))<2),
                key=len,default=[]) + [s])

        return max(dp,key=len)
```
