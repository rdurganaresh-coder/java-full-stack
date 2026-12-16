[← Back to Dynamic Programming](../../README.md)

# 🧩 #3441 — Minimum Cost Good Caption (Python)

## 📖 Problem Statement

You are given a string `caption` of length `n`. A **good** caption is a string where **every** character appears in groups of **at least 3** consecutive occurrences.

For example:

  * `"aaabbb"` and `"aaaaccc"` are **good** captions.
  * `"aabbb"` and `"ccccd"` are **not** good captions.



You can perform the following operation **any** number of times:

Choose an index `i` (where `0 <= i < n`) and change the character at that index to either:

  * The character immediately **before** it in the alphabet (if `caption[i] != 'a'`).
  * The character immediately **after** it in the alphabet (if `caption[i] != 'z'`).



Your task is to convert the given `caption` into a **good** caption using the **minimum** number of operations, and return it. If there are **multiple** possible good captions, return the **lexicographically smallest** one among them. If it is **impossible** to create a good caption, return an empty string `""`.

**Example 1:**

**Input:** caption = "cdcd"

**Output:** "cccc"

**Explanation:**

It can be shown that the given caption cannot be transformed into a good caption with fewer than 2 operations. The possible good captions that can be created using exactly 2 operations are:

  * `"dddd"`: Change `caption[0]` and `caption[2]` to their next character `'d'`.
  * `"cccc"`: Change `caption[1]` and `caption[3]` to their previous character `'c'`.



Since `"cccc"` is lexicographically smaller than `"dddd"`, return `"cccc"`.

**Example 2:**

**Input:** caption = "aca"

**Output:** "aaa"

**Explanation:**

It can be proven that the given caption requires at least 2 operations to be transformed into a good caption. The only good caption that can be obtained with exactly 2 operations is as follows:

  * Operation 1: Change `caption[1]` to `'b'`. `caption = "aba"`.
  * Operation 2: Change `caption[1]` to `'a'`. `caption = "aaa"`.



Thus, return `"aaa"`.

**Example 3:**

**Input:** caption = "bc"

**Output:** ""

**Explanation:**

It can be shown that the given caption cannot be converted to a good caption by using any number of operations.

**Constraints:**

  * `1 <= caption.length <= 5 * 10^4`
  * `caption` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3441_MinimumCostGoodCaption_Approach1_test.py`](../../../../../../test/python/dp/lc_3441_minimum_cost_good_caption/Solution3441_MinimumCostGoodCaption_Approach1_test.py) · [`Solution3441_MinimumCostGoodCaption_Approach2_test.py`](../../../../../../test/python/dp/lc_3441_minimum_cost_good_caption/Solution3441_MinimumCostGoodCaption_Approach2_test.py) · [`Solution3441_MinimumCostGoodCaption_Approach3_test.py`](../../../../../../test/python/dp/lc_3441_minimum_cost_good_caption/Solution3441_MinimumCostGoodCaption_Approach3_test.py)

### 🐍 Python 1: [Python3] dp  — [`Solution3441_MinimumCostGoodCaption_Approach1.py`](./Solution3441_MinimumCostGoodCaption_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-good-caption/solutions/6358081/)_

```python
class Solution3441_MinimumCostGoodCaption_Approach1:
    def minCostGoodCaption(self, caption: str) -> str:
        n = len(caption)
        if n < 3: return ""

        @cache 
        def fn(i): 
            """Return ops, character and repetition at index i."""
            if i == n: return 0, "", 0
            v, c, r = inf, "", 0 
            sub = ""
            for k in range(i+2, min(n, i+5)): 
                mp = {}
                for x in caption[i : k+1]: 
                    mp[x] = sum(abs(ord(x) - ord(v)) for v in caption[i : k+1])
                vv = min(mp.values()) 
                cc = min(c for c, f in mp.items() if f == vv)
                rr = k-i+1
                pv, pc, pr = fn(k+1)
                cand = (cc*rr + pc*pr)[:6]
                if vv+pv < v or vv+pv == v and cand < sub: 
                    v, c, r = vv+pv, cc, rr
                    sub = cand
            return v, c, r

        ans = []
        i = 0
        while i < n: 
            _, c, r = fn(i)
            ans.append(c * r)
            i += r
        return ''.join(ans)
```

### 🐍 Python 2: Recursive DP, Easy To Understand 🚀, Built from Basics, Find minimum cost then generate string. — [`Solution3441_MinimumCostGoodCaption_Approach2.py`](./Solution3441_MinimumCostGoodCaption_Approach2.py)

#### 📝 Explanation

**Intuition**

We can only change the flow of characters only if the count of previous consecutive  characters  is greater than or equal to 3 else we want to continue with the previously chosen character, this was the base intiution

**Approach**

DP - Memoisation as depth can go up till only 5 * 10000 where memoisation works fine
//start with a new charater
i can start with a new character only if the consecutive count of my previously character is 3
or else i will continue with the same character taking up the cost to convert i will move to next index

at the end only if the cnt is 3 i can conclude the arrangement else i cannot end there.

This helps us find the minimum number of moves then we can generate our string from the dp

there are many ways for that but i find this method of generation using another recursive function easy and intuitive

**Complexity**

- Time complexity: $$O(N * 26 * 3) $$
- N -> String length
- 26 -> trying out all possibilities for each and every character
- 3 -> for each and every count
- Space complexity: $$ N * 26 * 3 $$

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-good-caption/solutions/6358189/)_

```python
import sys
from typing import List

class Solution3441_MinimumCostGoodCaption_Approach2:
    def __init__(self):
        self.dp = [[[-1 for _ in range(5)] for _ in range(30)] for _ in range(50001)]

    def f(self, i: int, cnt: int, pre: str, str: str) -> int:
        if i >= len(str):
            return len(str) * 26 if cnt != 3 else 0

        if self.dp[i][ord(pre) - ord('a')][cnt] != -1:
            return self.dp[i][ord(pre) - ord('a')][cnt]

        ans = len(str) * 26
        if cnt == 3 or i == 0:
            for ch in range(ord('a'), ord('z') + 1):
                ans = min(ans, abs(ord(str[i]) - ch) + self.f(i + 1, 3 if ch == ord(pre) else 1, chr(ch), str))
        else:
            ans = min(ans, abs(ord(str[i]) - ord(pre)) + self.f(i + 1, cnt + 1, pre, str))

        self.dp[i][ord(pre) - ord('a')][cnt] = ans
        return ans

    def f1(self, i: int, cnt: int, pre: str, str: str, c: List[str]) -> None:
        if i >= len(str):
            return

        ans = len(str) * 26
        me = ''
        if cnt == 3 or i == 0:
            for ch in range(ord('a'), ord('z') + 1):
                if abs(ord(str[i]) - ch) + self.f(i + 1, 3 if ch == ord(pre) else 1, chr(ch), str) < ans:
                    ans = abs(ord(str[i]) - ch) + self.f(i + 1, 3 if ch == ord(pre) else 1, chr(ch), str)
                    me = chr(ch)
        else:
            me = pre
            ans = min(ans, abs(ord(str[i]) - ord(pre)) + self.f(i + 1, cnt + 1, pre, str))

        c.append(me)
        if pre != me:
            self.f1(i + 1, 1, me, str, c)
        else:
            self.f1(i + 1, min(3, cnt + 1), me, str, c)

    def minCostGoodCaption(self, str: str) -> str:
        n = len(str)
        if n < 3:
            return ""

        self.f(0, 0, '{', str)
        ans = []
        self.f1(0, 0, '{', str, ans)
        return ''.join(ans)
```

### 🐍 Python 3: [Python] Bottom-Up DP | O(n*k*log(k)) ~ O(n²) | 700ms 🚀 — [`Solution3441_MinimumCostGoodCaption_Approach3.py`](./Solution3441_MinimumCostGoodCaption_Approach3.py)

#### 📝 Explanation

**Notation**

- $$n$$ - the length of the `caption`
- $$k$$ - the minimum number of consecutive occurrences required for a good caption.

---

**Intuition**

The first intuition is that the minimum cost for a substring to be good is based on the middle character of the sorted substring.
> So we have the substring sorted. Choosing characters before the middle one will increase the cost after the chosen character but decrease the cost before it. However, since it is before the middle one, that means the number of characters before it is less than after it, making it a suboptimal option.
>
>Choosing characters after the middle one has the same result and is also a suboptimal option.
>
>Thus, choosing the middle one is always the optimal option.

The second intuition is that the answer is found by partitioning `caption` into some substrings, and each of them only contains one kind of character.
> For example, ***aabbcc*** is partitioned to ***aab*** and ***bcc***, and than convert to ***aaa*** and ***ccc***.

We notice that partitioning a string will never increase the minimum cost compared to not partitioning it.
> Lets say the best character for string $$s$$ to be good is $$c$$, the partitions could also convert to $$c$$, so choosing $$c$$ is always the baseline for any partition of $$s$$.

Therefore, we could construct a **recursive algorithm** based on partitioning and improve it using **dynamic programming**.

---

**Approach**

Since any string longer than $$2k-1$$ can be partitioned, we know the last character of a given string belongs to a partition of length between $$k$$ and $$2k-1$$ (inclusively). Therefore, we have the recursive algorithm based on the previous $$k$$ and $$2k-1$$ results. We also need to compute the cost in the last partition, so we have $$Rec(str) = Rec(str[:-i]) + Cost(str[-i:])$$ for $$i$$ from $$k$$ to $$2k-1$$.

To improve it, we can take the bottom up approach and contruct a list `dp` that `dp[i][0]` is the minimun cost for `caption[:i]`, and `dp[i][1]` is the converted good string. Since string with length less than $$k$$ can't be good, `dp[i][0]` is infinity for $$i$$ less $$k$$. Since string with length between $$k$$ and $$2k-1$$ (inclusively) can't be partitioned, `dp[i]` is constructed by $$Cost$$ function for $$i$$ from $$k$$ to $$2k-1$$.

---

**Complexity**

- Time complexity: $$O(n*k * log(k))$$ ~ $$O(n^2)$$
Since the `compute` function call takes $$O(k * log(k))$$, computing the cost for `caption` takes $$O(n*k * log(k))$$.
The problem is comparing two strings of `dp` take $$O(n)$$, which makes the time complexity become $$O(n^2)$$. However, the code didn't take as much time as expected, and I guess it may be due to some optimizations in the interpreter or library.

- Space complexity: $$O(n*k)$$
The `dp` has a length of $$O(n)$$, but only the last $$2k-1$$ of it has data kept. A string stored in `dp` could also be $$O(n)$$, so the last $$2k-1$$ data take $$O(n * k)$$ space.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-good-caption/solutions/6359284/)_

```python
class Solution3441_MinimumCostGoodCaption_Approach3:
    def minCostGoodCaption(self, caption: str) -> str:
        n = len(caption)

        if n < 3:
            return ""

        # Find the median character of substring, and compute the required operation
        @cache
        def get_cost(substring: str):
            substring = sorted(list(substring))
            l = len(substring)
            mc =substring[(l - 1) // 2]
            target = ord(mc)
            cost = 0
            for c in substring:
                if c == mc:
                    continue
                cost += abs(ord(c) - target)
            return cost, mc * l

        # dp[i][0] is the minimun operations for caption[:i]
        # dp[i][1] is the caption after minimun operations
        # NOTE "!" can be any string, since it should not appear in the final answer
        dp = [(float("inf"), "!")] * (n + 1)
        dp[0] = None

        # Initial dp with base cases
        for i in range(3, min(6, n + 1)):
            dp[i] = get_cost(caption[:i])

        # Start Dynamic Programing
        for i in range(6, n + 1):
            dp[i] = (float("inf"), "!")

            # Compare the three possible partitions
            for j in range(3, 6):
                cost, s = get_cost(caption[i - j:i])
                pre_cost, pre_s = dp[i-j]
                compare = cost + pre_cost

                if dp[i][0] > compare:
                    dp[i] = (compare, pre_s + s)
                elif dp[i][0] == compare:
                    dp[i] = (dp[i][0], min(dp[i][1], pre_s + s))

            # For saving memory, otherwise it will MLE
            dp[i-5] = None

        return dp[-1][1]
```
