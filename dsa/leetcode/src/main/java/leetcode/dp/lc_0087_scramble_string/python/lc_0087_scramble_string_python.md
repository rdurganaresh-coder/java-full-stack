[← Back to Dynamic Programming](../../README.md)

# 🧩 #87 — Scramble String (Python)

## 📖 Problem Statement

We can scramble a string s to get a string t using the following algorithm:

  1. If the length of the string is 1, stop.
  2. If the length of the string is > 1, do the following: 
     * Split the string into two non-empty substrings at a random index, i.e., if the string is `s`, divide it to `x` and `y` where `s = x + y`.
     * **Randomly** decide to swap the two substrings or to keep them in the same order. i.e., after this step, `s` may become `s = x + y` or `s = y + x`.
     * Apply step 1 recursively on each of the two substrings `x` and `y`.



Given two strings `s1` and `s2` of **the same length** , return `true` if `s2` is a scrambled string of `s1`, otherwise, return `false`.

**Example 1:**
    
    
    **Input:** s1 = "great", s2 = "rgeat"
    **Output:** true
    **Explanation:** One possible scenario applied on s1 is:
    "great" --> "gr/eat" // divide at random index.
    "gr/eat" --> "gr/eat" // random decision is not to swap the two substrings and keep them in order.
    "gr/eat" --> "g/r / e/at" // apply the same algorithm recursively on both substrings. divide at random index each of them.
    "g/r / e/at" --> "r/g / e/at" // random decision was to swap the first substring and to keep the second substring in the same order.
    "r/g / e/at" --> "r/g / e/ a/t" // again apply the algorithm recursively, divide "at" to "a/t".
    "r/g / e/ a/t" --> "r/g / e/ a/t" // random decision is to keep both substrings in the same order.
    The algorithm stops now, and the result string is "rgeat" which is s2.
    As one possible scenario led s1 to be scrambled to s2, we return true.
    

**Example 2:**
    
    
    **Input:** s1 = "abcde", s2 = "caebd"
    **Output:** false
    

**Example 3:**
    
    
    **Input:** s1 = "a", s2 = "a"
    **Output:** true
    

**Constraints:**

  * `s1.length == s2.length`
  * `1 <= s1.length <= 30`
  * `s1` and `s2` consist of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0087_ScrambleString_Approach1_test.py`](../../../../../../test/python/dp/lc_0087_scramble_string/Solution0087_ScrambleString_Approach1_test.py) · [`Solution0087_ScrambleString_Approach2_test.py`](../../../../../../test/python/dp/lc_0087_scramble_string/Solution0087_ScrambleString_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0087_ScrambleString_Approach1.py`](./Solution0087_ScrambleString_Approach1.py)

```python
class Solution0087_ScrambleString_Approach1:
    def isScramble(self, s1: str, s2: str) -> bool:
        n = len(s1)
        dp = [
            [[False for j in range(n)] for i in range(n)] for l in range(n + 1)
        ]
        for i in range(n):
            for j in range(n):
                dp[1][i][j] = s1[i] == s2[j]
        for length in range(2, n + 1):
            for i in range(n + 1 - length):
                for j in range(n + 1 - length):
                    for new_length in range(1, length):
                        dp1 = dp[new_length][i]
                        dp2 = dp[length - new_length][i + new_length]
                        dp[length][i][j] |= dp1[j] and dp2[j + new_length]
                        dp[length][i][j] |= (
                            dp1[j + length - new_length] and dp2[j]
                        )
        return dp[n][0][0]
```

### 🐍 Python 2: [Hard -> Easy🔥] | Easy DP Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0087_ScrambleString_Approach2.py`](./Solution0087_ScrambleString_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

The **Scramble String** problem asks if one string can be transformed into another by recursively splitting it into two non-empty substrings and optionally swapping them. This structure naturally forms a binary tree where each node represents a split.

The core idea is that for two strings to be scrambled versions of each other, there must exist some split point $k$ such that either:

1. The left parts match AND the right parts match (**No Swap**).
2. The left part of $s1$ matches the right part of $s2$ AND the right part of $s1$ matches the left part of $s2$ (**Swap**).

---

**🚀 Approach**

1. **Base Case:** If `s1` equals `s2`, they are scrambled versions. Return `true`.
2. **Memoization:** Check a `HashMap` (`dp`) using the key `s1#s2`. If the result is already computed, return it to avoid redundant calculations.
3. **Frequency Pruning:** Before diving into recursion, check if both strings have the exact same characters. If their character counts don't match, they can *never* be scrambled versions. This drastically reduces the search space.
4. **Recursive Splitting:** Iterate through all possible split points $k$ from $1$ to $L-1$:
* **No Swap:** Compare `s1[0...k]` with `s2[0...k]` and `s1[k...L]` with `s2[k...L]`.
* **With Swap:** Compare `s1[0...k]` with `s2[L-k...L]` and `s1[k...L]` with `s2[0...L-k]`.

5. **Caching:** Store the result (either `true` or `false`) in the map before returning.

**⚙️ Dry Run Analogy**

Imagine a wooden block with a word painted on it. You can saw the block into two pieces at any point. Once cut, you can either keep them in order or flip their positions. Then, you can repeat this for each smaller block. The question is: can you reach the target word by only using these "cut and flip" operations?

---

**📈 Complexity**

* **Time complexity:** $O(N^4)$ — Although technically exponential, the combination of memoization and character frequency pruning makes it run efficiently for LeetCode constraints.
* **Space complexity:** $O(N^4)$ — To store the states in the `HashMap`.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/scramble-string/solutions/7608077/)_

```python
class Solution0087_ScrambleString_Approach2:
    def __init__(self):
        self.memo = {}

    def isScramble(self, s1: str, s2: str) -> bool:
        if s1 == s2: return True
        key = s1 + "#" + s2
        if key in self.memo: return self.memo[key]

        if sorted(s1) != sorted(s2):
            self.memo[key] = False
            return False

        n = len(s1)
        for i in range(1, n):
            # No swap
            if self.isScramble(s1[:i], s2[:i]) and self.isScramble(s1[i:], s2[i:]):
                self.memo[key] = True
                return True
            # Swap
            if self.isScramble(s1[:i], s2[n-i:]) and self.isScramble(s1[i:], s2[:n-i]):
                self.memo[key] = True
                return True

        self.memo[key] = False
        return False
```
