[← Back to Dynamic Programming](../../README.md)

# 🧩 #583 — Delete Operation for Two Strings (Python)

## 📖 Problem Statement

Given two strings `word1` and `word2`, return _the minimum number of**steps** required to make_ `word1` _and_ `word2` _the same_.

In one **step** , you can delete exactly one character in either string.

**Example 1:**
    
    
    **Input:** word1 = "sea", word2 = "eat"
    **Output:** 2
    **Explanation:** You need one step to make "sea" to "ea" and another step to make "eat" to "ea".
    

**Example 2:**
    
    
    **Input:** word1 = "leetcode", word2 = "etco"
    **Output:** 4
    

**Constraints:**

  * `1 <= word1.length, word2.length <= 500`
  * `word1` and `word2` consist of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0583_DeleteOperationForTwoStrings_Approach1_test.py`](../../../../../../test/python/dp/lc_0583_delete_operation_for_two_strings/Solution0583_DeleteOperationForTwoStrings_Approach1_test.py) · [`Solution0583_DeleteOperationForTwoStrings_Approach2_test.py`](../../../../../../test/python/dp/lc_0583_delete_operation_for_two_strings/Solution0583_DeleteOperationForTwoStrings_Approach2_test.py)

### 🐍 Python 1: [Beats 98.39%🔥] | Beginner Friendly Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0583_DeleteOperationForTwoStrings_Approach1.py`](./Solution0583_DeleteOperationForTwoStrings_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

The problem asks for the minimum number of steps to make two strings identical, where each step consists of deleting a character from either string.

The most efficient way to achieve this is to keep the **Longest Common Subsequence (LCS)** of both strings untouched and delete everything else. If the LCS has a length , then:

* We delete `word1.length - L` characters from the first string.
* We delete `word2.length - L` characters from the second string.

Total deletions = `(n - L) + (m - L)` = `n + m - 2L`.

---

**🚀 Approach**

1. **LCS Calculation:** Use a 2D DP table `dp[n+1][m+1]` where `dp[i][j]` stores the length of the LCS of `word1[0...i-1]` and `word2[0...j-1]`.
2. **Transitions:**
* If `str1[i-1] == str2[j-1]`, the characters match: `dp[i][j] = 1 + dp[i-1][j-1]`.
* Otherwise, take the maximum of excluding a character from either string: `dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1])`.

3. **Result Derivation:** Apply the formula `total_length - 2 * LCS_length` to get the minimum deletions.

---

**📈 Complexity**

* **Time complexity:**  — We fill every cell of the  DP matrix once.
* **Space complexity:**  — To store the 2D DP table.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/delete-operation-for-two-strings/solutions/7565184/)_

```python
class Solution0583_DeleteOperationForTwoStrings_Approach1:
    def minDistance(self, word1: str, word2: str) -> int:
        n, m = len(word1), len(word2)
        dp = [[0] * (m + 1) for _ in range(n + 1)]

        for i in range(1, n + 1):
            for j in range(1, m + 1):
                if word1[i-1] == word2[j-1]:
                    dp[i][j] = 1 + dp[i-1][j-1]
                else:
                    dp[i][j] = max(dp[i-1][j], dp[i][j-1])

        return n + m - 2 * dp[n][m]
```

### 🐍 Python 2: Recursive DP🔥|| Beginner Friendly 😊 Code with Explanation🔥 — [`Solution0583_DeleteOperationForTwoStrings_Approach2.py`](./Solution0583_DeleteOperationForTwoStrings_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time complexity:$O(n*m)$
- Space complexity: $O(n*m)$
n = len(word1)
m = len(word2)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/delete-operation-for-two-strings/solutions/4605263/)_

```python
class Solution0583_DeleteOperationForTwoStrings_Approach2:
    def minDistance(self, word1: str, word2: str) -> int:
        @lru_cache(None)
        def rec(i, j):
            # reached end of both words, nothing to compare or delete
            if i == len(word1) and j == len(word2):
                return 0
            # word1 ends, word2 doesn't. So, delete all remaining chars from word2
            if i == len(word1):
                return len(word2) - j

            # word2 ends, word1 doesn't. So, delete all remaining chars from word1
            if j == len(word2):
                return len(word1) - i

            # word1[i] and word2[j] matches, check from the next index of both words
            if word1[i] == word2[j]:
                res = rec(i + 1, j + 1)

            # word1[i] and word2[j] don't match, delete and move next
            else:
                res = 1 + min(     # 1 because of deleting
                    rec(i + 1, j), # delete word1[i], check from next index of word1   
                    rec(i, j + 1)  # delete word2[j], check from next index of word2
                )
            return res
        return rec(0, 0)
```
