[← Back to Backtracking](../../README.md)

# 🧩 #2014 — Longest Subsequence Repeated k Times (Python)

## 📖 Problem Statement

You are given a string `s` of length `n`, and an integer `k`. You are tasked to find the **longest subsequence repeated** `k` times in string `s`.

A **subsequence** is a string that can be derived from another string by deleting some or no characters without changing the order of the remaining characters.

A subsequence `seq` is **repeated** `k` times in the string `s` if `seq * k` is a subsequence of `s`, where `seq * k` represents a string constructed by concatenating `seq` `k` times.

  * For example, `"bba"` is repeated `2` times in the string `"bababcba"`, because the string `"bbabba"`, constructed by concatenating `"bba"` `2` times, is a subsequence of the string `"**_b_** a** _bab_** c** _ba_** "`.



Return _the**longest subsequence repeated** _`k` _times in string_`s` _. If multiple such subsequences are found, return the**lexicographically largest** one. If there is no such subsequence, return an **empty** string_.

**Example 1:**

![example 1](../java/images/lc_2014_longest_subsequence_repeated_k_times_img1.png)
    
    
    **Input:** s = "letsleetcode", k = 2
    **Output:** "let"
    **Explanation:** There are two longest subsequences repeated 2 times: "let" and "ete".
    "let" is the lexicographically largest one.
    

**Example 2:**
    
    
    **Input:** s = "bb", k = 2
    **Output:** "b"
    **Explanation:** The longest subsequence repeated 2 times is "b".
    

**Example 3:**
    
    
    **Input:** s = "ab", k = 2
    **Output:** ""
    **Explanation:** There is no subsequence repeated 2 times. Empty string is returned.
    

**Constraints:**

  * `n == s.length`
  * `2 <= k <= 2000`
  * `2 <= n < min(2001, k * 8)`
  * `s` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2014_LongestSubsequenceRepeatedKTimes_Approach1_test.py`](../../../../../../test/python/backtracking/lc_2014_longest_subsequence_repeated_k_times/Solution2014_LongestSubsequenceRepeatedKTimes_Approach1_test.py) · [`Solution2014_LongestSubsequenceRepeatedKTimes_Approach2_test.py`](../../../../../../test/python/backtracking/lc_2014_longest_subsequence_repeated_k_times/Solution2014_LongestSubsequenceRepeatedKTimes_Approach2_test.py) · [`Solution2014_LongestSubsequenceRepeatedKTimes_Approach3_test.py`](../../../../../../test/python/backtracking/lc_2014_longest_subsequence_repeated_k_times/Solution2014_LongestSubsequenceRepeatedKTimes_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2014_LongestSubsequenceRepeatedKTimes_Approach1.py`](./Solution2014_LongestSubsequenceRepeatedKTimes_Approach1.py)

```python
class Solution2014_LongestSubsequenceRepeatedKTimes_Approach1:
    def longestSubsequenceRepeatedK(self, s: str, k: int) -> str:
        ans = ""
        candidate = sorted(
            [c for c, w in Counter(s).items() if w >= k], reverse=True
        )
        q = deque(candidate)
        while q:
            curr = q.popleft()
            if len(curr) > len(ans):
                ans = curr
            # generate the next candidate string
            for ch in candidate:
                nxt = curr + ch
                it = iter(s)
                if all(ch in it for ch in nxt * k):
                    q.append(nxt)
        return ans
```

### 🐍 Python 2: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥 Beats 100% 🔥 | 🌟 O(Log N * 26) 🌟 | 🔥 DFS + BS 🔥 — [`Solution2014_LongestSubsequenceRepeatedKTimes_Approach2.py`](./Solution2014_LongestSubsequenceRepeatedKTimes_Approach2.py)

#### 📝 Explanation

---

---

---

**😁 ENGLISH 😁**

---

**💡 Intuition**

To find the **longest subsequence that appears** `k` times in a string `s`, we **aim to construct a string** `t` such **that repeating** `t` `k` **times** `t + t + ... + t` is still a **subsequence** of `s`. Since **checking every possible subsequence is too slow**, we use **binary search on the possible length of** `t`, and for **each length**, we try to **build the lexicographically largest candidate using DFS** from `z` to `a`. To **quickly check if a repeated string is a valid subsequence of** `s`, we precompute a `nextPos` table that **tells us where each character appears next** in `s`, allowing **fast jumps through the string**. By combining this **with early pruning, we efficiently narrow down the longest valid** `t`. This **approach avoids brute-force and smartly narrows down the search space to find the optimal solution fast**.

**📜🔢 Approach**

`Step 1` **Preprocessing: Build next occurrence lookup table nextPos**

- Initialize 2D array `nextPos[n + 2][26]`
- For each character `c = 0 to 25`:
    - Set `nextPos[n][c] = nextPos[n+1][c] = n`
- For `i = n - 1 to 0`:
    - For `c = 0 to 25`:
        - Copy future positions:
            -  `nextPos[i][c] = nextPos[i + 1][c]`
    - Update current character: `nextPos[i][s.charAt(i) - 'a'] = i`

`Step 2` **Binary Search on Answer Length**

- Initialize
    - `low = 1`
    - `high = n / K`
    - `res = ""`
- `While low ≤ high`:
    - Compute middle length:
        - `mid = (low + high) / 2`
    -  Build lexicographically  subsequence of length `mid` using `DFS`:
        - `found = dfsTry(mid)`
        - If `found != null`:
            - It's a valid subsequence
            - Save result: `res = found`
            - Try longer: `low = mid + 1`
        - Else:
            - Too long, try shorter: `high = mid - 1`

`Step 3` **DFS: Try to Build Lexicographically Largest Subsequence of Given Length**

- If `idx == len`:
    - check **if it can be repeated** `K` times using `canExtend()`
    - If valid
        -  return built string `new String(path)`
    - Else
        -  return `null`
- For `c = 25 to 0` (from `'z'` to `'a'`):
    - Place current letter: `path[idx] = (char)('a' + c)`
    - If prefix of `path` up to `idx + 1` is valid for repetition `K`
        - Recurse
            -  `dfsTry(len, K, idx + 1, path)`
    - If **recursive result is valid**
        -  **return it**
- If **no character works**
    -  return `null`

`Step 4` **canExtend(): Check if path[0..d-1] * K is a Subsequence of s**

- Set `pos = 0`
- Repeat `K` times:
    - For `i = 0 to d - 1`:
        - Character `c = path[i] - 'a'`
        - If `pos > n`:
            - return `false`
        - Move to next occurrence: `pos = nextPos[pos][c]`
        - If `pos == n`:
            -  return `false`
        - Step forward:
            - `pos++`
- If all `K` **repetitions** matched:
    -  return `true`

`Step 5` **checkKtimes(): Fully Check if Final Built Sequence \* K is Valid**

- `return canExtend(path, path.length, s, nextPos, K)`

---

**🌝 HINGLISH 🌝**

---

**🤔 💭 Pehla Khayal**

To find the **longest subsequence jo appear hoti hai** `k` times in a string `s`, hum **aim karte hain ek string banane ka** `t` jo **agar repeat karein** `k` **times** `t + t + ... + t`, toh woh still ek **valid subsequence ho** `s` ke andar. Kyunki **har possible subsequence check karna bahut slow hoga**, hum use karte hain **binary search on possible length of** `t`, aur har length ke liye hum try karte hain **lexicographically largest candidate banane ka using DFS**, starting from `z` to `a`. Jaldi se check karne ke liye ki ek repeated string **valid subsequence hai ya nahi** `s` ke andar, hum precompute karte hain ek `nextPos` table jo **batata hai har character next kahan milta hai** `s` mein — isse hum **fast jump kar sakte hain** string ke through. Yeh sab combine karke, aur **early pruning ke saath**, hum efficiently narrow down kar lete hain longest valid `t`. Yeh approach **brute-force avoid karti hai** aur smartly search space ko chhota kar ke **optimal solution fast dhoondhti hai**.

**🚀🛠️ Takneeki Rasta**

`Step 1` **Preprocessing: Build next occurrence lookup table nextPos**

- Initialize karo 2D array `nextPos[n + 2][26]`
- Har character `c = 0 to 25` ke liye:
    - Set karo `nextPos[n][c] = nextPos[n+1][c] = n`
- Loop `i = n - 1 to 0`:
    - Har `c = 0 to 25` ke liye:
        - Future position copy karo:
            - `nextPos[i][c] = nextPos[i + 1][c]`
    - Update karo current character position:
        - `nextPos[i][s.charAt(i) - 'a'] = i`

`Step 2` **Binary Search on Answer Length**

- Initialize karo:
    - `low = 1`
    - `high = n / K`
    - `res = ""`
- Jab tak `low ≤ high`:
    - Middle length nikaalo:
    - `mid = (low + high) / 2`
    - DFS se try karo **lexicographically largest** subsequence of length `mid` banana:
        - `found = dfsTry(mid)`
        - Agar `found != null`:
            - **Valid subsequence mil gaya**
            - Result save karo:
                -  `res = found`
            - Try karo aur bada subsequence:
                - `low = mid + 1`
        - Warna:
            - Length zyada ho gayi, chhota try karo: `high = mid - 1`

`Step 3` **DFS: Try to Build Lexicographically Largest Subsequence of Given Length**

- Agar `idx == len`:
    - Check karo kya `path` ko `K` baar **repeat karke subsequence bana** sakte ho using `canExtend()`
    - Agar valid hai:
        - return karo `new String(path)`
    - Warna:
        - return `null`
- Loop `c = 25 to 0` matlab `'z'` se `'a'` tak:
    - Current letter place karo: `path[idx] = (char)('a' + c)`
    - Agar ab tak ka prefix `idx + 1` tak `K` baar repeat ho sakta hai:
    - Recursively `DFS` call karo:
        - `dfsTry(len, K, idx + 1, path)`
    - Agar **recursive call valid subsequence return karta hai**:
        - Wahi **return karo**
- Agar **koi character nahi chala**:
    - return `null`

`Step 4` **canExtend(): Check if path\[0..d-1] \* K is a Subsequence of s**

- Start karo `pos = 0`
- Repeat karo `K` times:
    - For `i = 0 to d - 1`:
        - Character nikaalo: `c = path[i] - 'a'`
        - Agar `pos > n`:
            - return `false`
        - Next **occurrence pe** jump karo: `pos = nextPos[pos][c]`
        - Agar `pos == n`:
            - return `false`
        - Ek **step aage badho**:
        - `pos++`
- Agar sab `K` **repetitions match ho gaye**:
    - return `true`

`Step 5` **checkKtimes(): Fully Check if Final Built Sequence \* K is Valid**

- return karo: `canExtend(path, path.length, s, nextPos, K)`

**⏳📊 Complexity**

- **Time Complexity** : $$O(Log N * 26)$$
- **Space Complexity** : $$O(L)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/longest-subsequence-repeated-k-times/solutions/6890404/)_

```python
class Solution2014_LongestSubsequenceRepeatedKTimes_Approach2:
    def longestSubsequenceRepeatedK(self, s: str, K: int) -> str:
        n = len(s)

        # Step 1: Preprocessing - Build nextPos table
        #         nextPos[i][c] = next index ≥ i where char 'a'+c appears
        nextPos = [[n] * 26 for _ in range(n + 2)]

        # Step 1.1: Initialize final rows to sentinel n
        for c in range(26):
            nextPos[n][c] = nextPos[n + 1][c] = n

        # Step 1.2: Fill table from right to left
        for i in range(n - 1, -1, -1):
            for c in range(26):
                nextPos[i][c] = nextPos[i + 1][c]
            nextPos[i][ord(s[i]) - ord('a')] = i

        # Step 2: Binary Search on length of repeated subsequence
        low, high = 1, n // K
        res = ""

        while low <= high:
            mid = (low + high) // 2

            # Step 2.1: Try to build subsequence of length `mid` using DFS
            found = self.dfsTry(mid, K, 0, [''] * mid, s, nextPos)
            if found:
                res = found
                low = mid + 1
            else:
                high = mid - 1

        return res

    # Step 3: DFS - Build lexicographically largest subsequence of length `len`
    def dfsTry(self, length, K, idx, path, s, nextPos):
        if idx == length:
            return ''.join(path) if self.canExtend(path, length, s, nextPos, K) else None

        for c in reversed(range(26)):
            path[idx] = chr(ord('a') + c)

            if self.canExtend(path, idx + 1, s, nextPos, K):
                result = self.dfsTry(length, K, idx + 1, path, s, nextPos)
                if result:
                    return result

        return None

    # Step 4: Check if (prefix of length d) * K is a subsequence of s
    def canExtend(self, path, d, s, nextPos, K):
        pos = 0
        n = len(s)

        for _ in range(K):
            for i in range(d):
                c = ord(path[i]) - ord('a')
                if pos >= n:
                    return False
                pos = nextPos[pos][c]
                if pos == n:
                    return False
                pos += 1
        return True
```

### 🐍 Python 3: Very Simple and very Easy 313/313 test cases passed pls have a look  — [`Solution2014_LongestSubsequenceRepeatedKTimes_Approach3.py`](./Solution2014_LongestSubsequenceRepeatedKTimes_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/longest-subsequence-repeated-k-times/solutions/6890156/)_

```python
class Solution2014_LongestSubsequenceRepeatedKTimes_Approach3:
    def isKRepeatedSubsequence(self, s: str, pattern: str, k: int) -> bool:
        pos = matched = 0
        m = len(pattern)
        for ch in s:
            if ch == pattern[pos]:
                pos += 1
                if pos == m:
                    pos = 0
                    matched += 1
                    if matched == k:
                        return True
        return False

    def longestSubsequenceRepeatedK(self, s: str, k: int) -> str:
        freq = [0]*26
        for ch in s:
            freq[ord(ch)-97] += 1
        candidates = [chr(i+97) for i in range(25, -1, -1) if freq[i] >= k]

        q = deque(candidates)
        ans = ""

        while q:
            curr = q.popleft()
            if len(curr) > len(ans) or (len(curr) == len(ans) and curr > ans):
                if self.isKRepeatedSubsequence(s, curr, k):
                    ans = curr
            if len(curr) == 7:
                continue
            for ch in candidates:
                nxt = curr + ch
                if self.isKRepeatedSubsequence(s, nxt, k):
                    q.append(nxt)
        return ans
```
