[← Back to Dynamic Programming](../../README.md)

# 🧩 #691 — Stickers to Spell Word (Python)

## 📖 Problem Statement

We are given `n` different types of `stickers`. Each sticker has a lowercase English word on it.

You would like to spell out the given string `target` by cutting individual letters from your collection of stickers and rearranging them. You can use each sticker more than once if you want, and you have infinite quantities of each sticker.

Return _the minimum number of stickers that you need to spell out_`target`. If the task is impossible, return `-1`.

**Note:** In all test cases, all words were chosen randomly from the `1000` most common US English words, and `target` was chosen as a concatenation of two random words.

**Example 1:**
    
    
    **Input:** stickers = ["with","example","science"], target = "thehat"
    **Output:** 3
    **Explanation:**
    We can use 2 "with" stickers, and 1 "example" sticker.
    After cutting and rearrange the letters of those stickers, we can form the target "thehat".
    Also, this is the minimum number of stickers necessary to form the target string.
    

**Example 2:**
    
    
    **Input:** stickers = ["notice","possible"], target = "basicbasic"
    **Output:** -1
    Explanation:
    We cannot form the target "basicbasic" from cutting letters from the given stickers.
    

**Constraints:**

  * `n == stickers.length`
  * `1 <= n <= 50`
  * `1 <= stickers[i].length <= 10`
  * `1 <= target.length <= 15`
  * `stickers[i]` and `target` consist of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0691_StickersToSpellWord_Approach1_test.py`](../../../../../../test/python/dp/lc_0691_stickers_to_spell_word/Solution0691_StickersToSpellWord_Approach1_test.py) · [`Solution0691_StickersToSpellWord_Approach2_test.py`](../../../../../../test/python/dp/lc_0691_stickers_to_spell_word/Solution0691_StickersToSpellWord_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0691_StickersToSpellWord_Approach1.py`](./Solution0691_StickersToSpellWord_Approach1.py)

```python
class Solution0691_StickersToSpellWord_Approach1(object):
    def minStickers(self, stickers, target):
        t_count = collections.Counter(target)
        A = [collections.Counter(sticker) & t_count
             for sticker in stickers]

        for i in range(len(A) - 1, -1, -1):
            if any(A[i] == A[i] & A[j] for j in range(len(A)) if i != j):
                A.pop(i)

        self.best = len(target) + 1
        def search(ans = 0):
            if ans >= self.best: return
            if not A:
                if all(t_count[letter] <= 0 for letter in t_count):
                    self.best = ans
                return

            sticker = A.pop()
            used = max((t_count[letter] - 1) // sticker[letter] + 1
                        for letter in sticker)
            used = max(used, 0)

            for c in sticker:
                t_count[c] -= used * sticker[c]

            search(ans + used)
            for i in range(used - 1, -1, -1):
                for letter in sticker:
                    t_count[letter] += sticker[letter]
                search(ans + i)

            A.append(sticker)

        search()
        return self.best if self.best <= len(target) else -1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0691_StickersToSpellWord_Approach2.py`](./Solution0691_StickersToSpellWord_Approach2.py)

```python
class Solution0691_StickersToSpellWord_Approach2(object):
    def minStickers(self, stickers, target):
        t_count = collections.Counter(target)
        A = [collections.Counter(sticker) & t_count
             for sticker in stickers]

        for i in range(len(A) - 1, -1, -1):
            if any(A[i] == A[i] & A[j] for j in range(len(A)) if i != j):
                A.pop(i)

        stickers = ["".join(s_count.elements()) for s_count in A]
        dp = [-1] * (1 << len(target))
        dp[0] = 0
        for state in xrange(1 << len(target)):
            if dp[state] == -1: continue
            for sticker in stickers:
                now = state
                for letter in sticker:
                    for i, c in enumerate(target):
                        if (now >> i) & 1: continue
                        if c == letter:
                            now |= 1 << i
                            break
                if dp[now] == -1 or dp[now] > dp[state] + 1:
                    dp[now] = dp[state] + 1

        return dp[-1]
```
