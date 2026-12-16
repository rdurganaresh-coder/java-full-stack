[← Back to Dynamic Programming](../../README.md)

# 🧩 #3333 — Find the Original Typed String II (Python)

## 📖 Problem Statement

Alice is attempting to type a specific string on her computer. However, she tends to be clumsy and **may** press a key for too long, resulting in a character being typed **multiple** times.

You are given a string `word`, which represents the **final** output displayed on Alice's screen. You are also given a **positive** integer `k`.

Return the total number of _possible_ original strings that Alice _might_ have intended to type, if she was trying to type a string of size **at least** `k`.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** word = "aabbccdd", k = 7

**Output:** 5

**Explanation:**

The possible strings are: `"aabbccdd"`, `"aabbccd"`, `"aabbcdd"`, `"aabccdd"`, and `"abbccdd"`.

**Example 2:**

**Input:** word = "aabbccdd", k = 8

**Output:** 1

**Explanation:**

The only possible string is `"aabbccdd"`.

**Example 3:**

**Input:** word = "aaabbb", k = 3

**Output:** 8

**Constraints:**

  * `1 <= word.length <= 5 * 10^5`
  * `word` consists only of lowercase English letters.
  * `1 <= k <= 2000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3333_FindTheOriginalTypedStringIi_Approach1_test.py`](../../../../../../test/python/dp/lc_3333_find_the_original_typed_string_ii/Solution3333_FindTheOriginalTypedStringIi_Approach1_test.py) · [`Solution3333_FindTheOriginalTypedStringIi_Approach2_test.py`](../../../../../../test/python/dp/lc_3333_find_the_original_typed_string_ii/Solution3333_FindTheOriginalTypedStringIi_Approach2_test.py) · [`Solution3333_FindTheOriginalTypedStringIi_Approach3_test.py`](../../../../../../test/python/dp/lc_3333_find_the_original_typed_string_ii/Solution3333_FindTheOriginalTypedStringIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3333_FindTheOriginalTypedStringIi_Approach1.py`](./Solution3333_FindTheOriginalTypedStringIi_Approach1.py)

```python
class Solution3333_FindTheOriginalTypedStringIi_Approach1:
    def possibleStringCount(self, word: str, k: int) -> int:
        mod = 10**9 + 7
        n, cnt = len(word), 1
        freq = list()

        for i in range(1, n):
            if word[i] == word[i - 1]:
                cnt += 1
            else:
                freq.append(cnt)
                cnt = 1
        freq.append(cnt)

        ans = 1
        for o in freq:
            ans = ans * o % mod

        if len(freq) >= k:
            return ans

        f, g = [1] + [0] * (k - 1), [1] * k
        for i in range(len(freq)):
            f_new = [0] * k
            for j in range(1, k):
                f_new[j] = g[j - 1]
                if j - freq[i] - 1 >= 0:
                    f_new[j] = (f_new[j] - g[j - freq[i] - 1]) % mod
            g_new = [f_new[0]] + [0] * (k - 1)
            for j in range(1, k):
                g_new[j] = (g_new[j - 1] + f_new[j]) % mod
            f, g = f_new, g_new
        return (ans - g[k - 1]) % mod
```

### 🐍 Python 2: O(k^2) DP with Prefix Sum — [`Solution3333_FindTheOriginalTypedStringIi_Approach2.py`](./Solution3333_FindTheOriginalTypedStringIi_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We can split `word` into $m$ segments, each of which is formed by a single character $w_i$ that appears $s_i$ times. For example, `aabbbc` will be split into $3$ segments as $(w_1, w_2, w_3) = (a, b, c), (s_1, s_2, s_3) = (2, 3, 1)$.
Therefore, the total number of possible original strings that Alice might have intended to type can be obtained by the product of $\prod_{i=1}^{m}s_i = s_1 \times s_2 \times ... \times s_m$.

However, we need to further exclude the cases where the original string is shorter than $k$ characters. To do that, we can compute the ways to form the original string with less than $k$ characters, and substract them from $\prod_{i=1}^{m}s_i$.

**Approach**

<!-- Describe your approach to solving the problem. -->

The typical $O(mk^2)$ DP algorithm, as the recursion given as follows, can be applied to compute $S_{i,j}$, which is the number of the ways to form a string with a length of $j$ by the first $i$ segments.

$S_{i,j} = \sum_{c=1}^{\min(s_i, j)} S_{i-1,j-c}$

The recursion is intuitive that a $j$-length string with $i$ segments can be composed by the following ways:

Appending 1 $w_i$ to a $(j-1)$-length string with $i-1$ segments
Appending 2 $w_i$ to a $(j-2)$-length string with $i-1$ segments
Appending 3 $w_i$ to a $(j-3)$-length string with $i-1$ segments
...
Appending $c$ $w_i$ to a $(j-c)$-length string with $i-1$ segments

Up to $c = \min(s_i, j-(i-1))$ of $w_i$ to be appended, where $w_i$ is the letter of the $i$-th segments.

The straightforward DP can be implemented as follows.

However, the above $O(mk^2)$ implementation may not pass the time limitation. So, I remove the inner summation loop by using prefix sums. Specifically, we rewrite the recursion as follows.

$S_{i,j} = \sum_{c=1}^{\min(s_i, j-(i-1))} S_{i-1,j-c} \\ = S_{i-1, j-\min(s_i, j-(i-1))} + S_{i-1, j-\min(s_i, j-(i-1))+1} + ... + S_{i-1,j-1}
\\ = \sum_{t=j-\min(s_i, j-(i-1))}^{j-1} S_{i-1,t}
\\ = \sum_{t=0}^{j-1} S_{i-1,t} - \sum_{t=0}^{j-\min(s_i, j-(i-1))} S_{i-1,t} $

The last row shows that $S_{i,j}$ can be obtained by doing substraction on two prefix sums of $S$. In this way, the summation (actually performed by using a loop in $O(k)$) can be replaced by a substraction in $O(1)$. As a result, the complexity of the DP speeds up to $O(mk)$.

Note that we don't need to do the DP when $m \ge k$ because it is impossible to form a string with $m$ groups by using less than $m$ characters. In other words, $S_{i,j} = 0$ for $j > i$. As a result, the complexity of the DP is $O(k^2)$ strictly, and the overall complexity is $O(n) + O(k^2)$.

**Complexity**

- Time complexity: $O(n) + O(k^2)$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-original-typed-string-ii/solutions/5971691/)_

```python
mod_mul = lambda a, b: (a * b) % 1_000_000_007
mod_add = lambda a, b: (a + b) % 1_000_000_007
mod_sub = lambda a, b: (a - b) % 1_000_000_007

class Solution3333_FindTheOriginalTypedStringIi_Approach2:
    def possibleStringCount(self, word: str, k: int) -> int: 
        segs = [1]
        for i in range(1, len(word)):
            if word[i] != word[i-1]:
                segs.append(1)
            else:
                segs[-1] += 1
        total = reduce(mod_mul, segs)
        if k <= len(segs):
            return total

        dp = [1] + ([0] * (k-1))
        for i in range(1, len(segs)+1):
            prefix = list(accumulate(dp, mod_add, initial=0))
            dp = [0] * k
            for j in range(i, k):
                dp[j] = mod_sub(prefix[j], prefix[j - min(segs[i-1], j-i+1)])
        less_than_k = reduce(mod_add, dp)
        return mod_sub(total, less_than_k)
```

### 🐍 Python 3: Easy Python Explanation + Video 🔥🔥🔥🔥🔥🔥🔥 — [`Solution3333_FindTheOriginalTypedStringIi_Approach3.py`](./Solution3333_FindTheOriginalTypedStringIi_Approach3.py)

```python
class Solution3333_FindTheOriginalTypedStringIi_Approach3:
    def possibleStringCount(self, word: str, k: int) -> int:
        mod: int = 10**9 + 7

        island_sizes: list[int] = []
        tmp_count: int = 1
        for i in range(len(word) - 1):
            if word[i] == word[i+1]:
                tmp_count += 1
            else:
                island_sizes.append(tmp_count)
                tmp_count = 1
        island_sizes.append(tmp_count)

        total_number_of_words: int = 1
        for island_size in island_sizes:
            total_number_of_words *= island_size
            total_number_of_words %= mod

        if len(island_sizes) >= k:
            # k = 5, word = aabbccaabbcc. The smallest word we can make is abcabc which is length 6.
            return total_number_of_words

        # dp[i][j] => represents the number of words of length exactly j using island_sizes[:i]
        dp: list[list[int]] = [[0 for _ in range(k)] for _ in range(len(island_sizes) + 1)]  # k^2 size

        # Initialization
        dp[0][0] = 1  # there is one way of making a word of size 0 with 0 islands
        # dp[i][0] = 0 when i > 0 because there is no way of making a word of size 0 with i > 0 islands

        # Transition
        for i in range(1, len(island_sizes) + 1):
            prefix_sum_dp_i_minus_1: list[int] = [
                0
            ] * (k + 1)  # prefix_sum_dp_i_minus_1[j] = sum(everything up to j, j excluded)
            for j in range(k):
                prefix_sum_dp_i_minus_1[j+1] = (prefix_sum_dp_i_minus_1[j] + dp[i-1][j]) % mod

            for j in range(k):
                dp[i][j] = (prefix_sum_dp_i_minus_1[j] - prefix_sum_dp_i_minus_1[j - min(j, island_sizes[i-1])]) % mod


        return (total_number_of_words - sum(dp[len(island_sizes)][j] for j in range(k))) % mod
```
