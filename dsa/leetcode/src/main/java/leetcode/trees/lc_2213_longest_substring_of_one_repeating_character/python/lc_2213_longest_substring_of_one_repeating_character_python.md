[← Back to Trees & Tries](../../README.md)

# 🧩 #2213 — Longest Substring of One Repeating Character (Python)

## 📖 Problem Statement

You are given a **0-indexed** string `s`. You are also given a **0-indexed** string `queryCharacters` of length `k` and a **0-indexed** array of integer **indices** `queryIndices` of length `k`, both of which are used to describe `k` queries.

The `i^th` query updates the character in `s` at index `queryIndices[i]` to the character `queryCharacters[i]`.

Return _an array_ `lengths` _of length_`k` _where_ `lengths[i]` _is the**length** of the **longest substring** of _`s` _consisting of**only one repeating** character **after** the_ `i^th` _query_ _is performed._

**Example 1:**
    
    
    **Input:** s = "babacc", queryCharacters = "bcb", queryIndices = [1,3,3]
    **Output:** [3,3,4]
    **Explanation:** 
    - 1^st query updates s = "_b**b** b_acc". The longest substring consisting of one repeating character is "bbb" with length 3.
    - 2^nd query updates s = "bbb _**c** cc_". 
      The longest substring consisting of one repeating character can be "bbb" or "ccc" with length 3.
    - 3^rd query updates s = "_bbb**b**_ cc". The longest substring consisting of one repeating character is "bbbb" with length 4.
    Thus, we return [3,3,4].
    

**Example 2:**
    
    
    **Input:** s = "abyzz", queryCharacters = "aa", queryIndices = [2,1]
    **Output:** [2,3]
    **Explanation:**
    - 1^st query updates s = "ab**a** _zz_ ". The longest substring consisting of one repeating character is "zz" with length 2.
    - 2^nd query updates s = "_a**a** a_zz". The longest substring consisting of one repeating character is "aaa" with length 3.
    Thus, we return [2,3].
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.
  * `k == queryCharacters.length == queryIndices.length`
  * `1 <= k <= 10^5`
  * `queryCharacters` consists of lowercase English letters.
  * `0 <= queryIndices[i] < s.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach1_test.py`](../../../../../../test/python/trees/lc_2213_longest_substring_of_one_repeating_character/Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach1_test.py) · [`Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach2_test.py`](../../../../../../test/python/trees/lc_2213_longest_substring_of_one_repeating_character/Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach2_test.py) · [`Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach3_test.py`](../../../../../../test/python/trees/lc_2213_longest_substring_of_one_repeating_character/Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach1.py`](./Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach1.py)

```python
class Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach1:
    def longestRepeating(
        self, s: str, queryCharacters: str, queryIndices: List[int]
    ) -> List[int]:
        n = len(s)
        pre = [0] * (4 * n)
        suf = [0] * (4 * n)
        maxLen = [0] * (4 * n)
        leftChar = [""] * (4 * n)
        rightChar = [""] * (4 * n)

        def build(u: int, l: int, r: int) -> None:
            if l == r:
                pre[u] = 1
                suf[u] = 1
                maxLen[u] = 1
                leftChar[u] = s[l]
                rightChar[u] = s[l]
                return
            mid = (l + r) >> 1
            build(u << 1, l, mid)
            build(u << 1 | 1, mid + 1, r)
            pushUp(u, l, r)

        def pushUp(u: int, l: int, r: int) -> None:
            mid = (l + r) >> 1
            leftLen = mid - l + 1
            rightLen = r - mid
            left = u << 1
            right = u << 1 | 1
            leftChar[u] = leftChar[left]
            rightChar[u] = rightChar[right]
            pre[u] = pre[left]
            if pre[left] == leftLen and rightChar[left] == leftChar[right]:
                pre[u] = pre[left] + pre[right]
            suf[u] = suf[right]
            if suf[right] == rightLen and rightChar[left] == leftChar[right]:
                suf[u] = suf[right] + suf[left]
            maxLen[u] = max(maxLen[left], maxLen[right])
            if rightChar[left] == leftChar[right]:
                maxLen[u] = max(maxLen[u], suf[left] + pre[right])

        def update(u: int, l: int, r: int, pos: int, ch: str) -> None:
            if l == r:
                leftChar[u] = ch
                rightChar[u] = ch
                return
            mid = (l + r) >> 1
            if pos <= mid:
                update(u << 1, l, mid, pos, ch)
            else:
                update(u << 1 | 1, mid + 1, r, pos, ch)
            pushUp(u, l, r)

        build(1, 0, n - 1)
        k = len(queryIndices)
        ans = []
        for i in range(k):
            update(1, 0, n - 1, queryIndices[i], queryCharacters[i])
            ans.append(maxLen[1])
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach2.py`](./Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach2.py)

```python
class Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach2:
    def longestRepeating(
        self, s: str, queryCharacters: str, queryIndices: List[int]
    ) -> List[int]:
        n = len(s)
        s = list(s)
        segs = SortedList()
        lens = SortedList()

        i = 0
        while i < n:
            j = i
            while j < n and s[j] == s[i]:
                j += 1
            segs.add((i, j - 1))
            lens.add(j - i)
            i = j

        k = len(queryIndices)
        ans = []

        for q in range(k):
            pos = queryIndices[q]
            ch = queryCharacters[q]

            if s[pos] != ch:
                idx = segs.bisect_right((pos, n)) - 1
                L, R = segs[idx]
                segs.pop(idx)
                lens.remove(R - L + 1)

                if L <= pos - 1:
                    segs.add((L, pos - 1))
                    lens.add(pos - L)
                if pos + 1 <= R:
                    segs.add((pos + 1, R))
                    lens.add(R - pos)

                newL, newR = pos, pos

                if pos + 1 < n and s[pos + 1] == ch:
                    idx2 = segs.bisect_left((pos + 1, -1))
                    if idx2 < len(segs) and segs[idx2][0] == pos + 1:
                        rightL, rightR = segs[idx2]
                        lens.remove(rightR - rightL + 1)
                        newR = rightR
                        segs.pop(idx2)

                if pos > 0 and s[pos - 1] == ch:
                    idx3 = segs.bisect_right((pos - 1, n)) - 1
                    if idx3 >= 0 and segs[idx3][1] == pos - 1:
                        leftL, leftR = segs[idx3]
                        lens.remove(leftR - leftL + 1)
                        newL = leftL
                        segs.pop(idx3)

                segs.add((newL, newR))
                lens.add(newR - newL + 1)
                s[pos] = ch

            ans.append(lens[-1])

        return ans
```

### 🐍 Python 3: 100% - [Hard Problem with Easy Approach] 6 Languages | C++ | C | Python3 | Java | JS | TS  — [`Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach3.py`](./Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach3.py)

#### 📝 Explanation

**Intuition**

Each query changes only one character in the string, but after every update we need to know the length of the longest substring containing the same repeated character.

Recomputing the answer from scratch after every query would be too slow.

A segment tree is a good fit because each update affects only one position, and we can update the answer in `O(log n)` time.

For each segment, we store enough information to combine two neighboring segments:

- the leftmost character,
- the rightmost character,
- the segment length,
- the longest equal-character prefix,
- the longest equal-character suffix,
- the longest repeating substring inside the segment.

**Approach**

1. Build a segment tree over the string.

2. For each tree node, store:

3. For a leaf node representing one character:

4. To merge two child nodes, first combine their total lengths.

5. The merged prefix starts as the left child's prefix.

   If the left segment consists entirely of the same prefix character and the boundary characters match, extend the prefix into the right child.

6. The merged suffix starts as the right child's suffix.

   If the right segment consists entirely of the same suffix character and the boundary characters match, extend the suffix into the left child.

7. The merged `best` value is initially:

8. If the rightmost character of the left child equals the leftmost character of the right child, a repeating substring can cross the boundary.

   Its length is:

9. For every query, update one position in the segment tree.

10. After the update, the root node contains the answer for the whole string.

**Complexity**

- **Time complexity:** `O(n + q * log n)`

  Building the segment tree takes `O(n)`.

  Each of the `q` updates changes one leaf and recomputes only `O(log n)` nodes.

- **Space complexity:** `O(n)`

  The segment tree uses `O(n)` nodes.

_Explanation source: [original post](https://leetcode.com/problems/longest-substring-of-one-repeating-character/solutions/8457810/)_

```python
class Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach3:
    def longestRepeating(self, s: str, queryCharacters: str, queryIndices: List[int]) -> List[int]:
        n = len(s)
        tree = [None] * (4 * n)
        def merge(left, right):
            if left is None:
                return right
            if right is None:
                return left
            lc, lrc, llen, lp, ls, lb = left
            rlc, rc, rlen, rp, rs, rb = right
            length = llen + rlen

            prefix = lp

            if lrc == rlc and lp == llen:
                prefix = llen + rp

            suffix = rs

            if lrc == rlc and rs == rlen:
                suffix = rlen + ls

            best = max(lb, rb)

            if lrc == rlc:
                best = max(best, ls + rp)

            return [lc, rc, length, prefix, suffix, best]

        def build(node, start, end):
            if start == end:
                tree[node] = [s[start], s[start], 1, 1, 1, 1]
                return

            mid = (start + end) // 2

            build(node * 2, start, mid)
            build(node * 2 + 1, mid + 1, end)

            tree[node] = merge(tree[node * 2], tree[node * 2 + 1])

        def update(node, start, end, index, char):
            if start == end:
                tree[node] = [char, char, 1, 1, 1, 1]
                return

            mid = (start + end) // 2

            if index <= mid:
                update(node * 2, start, mid, index, char)
            else:
                update(node * 2 + 1, mid + 1, end, index, char)

            tree[node] = merge(tree[node * 2], tree[node * 2 + 1])

        build(1, 0, n - 1)

        answer = []

        for char, index in zip(queryCharacters, queryIndices):
            update(1, 0, n - 1, index, char)
            answer.append(tree[1][5])

        return answer
```
