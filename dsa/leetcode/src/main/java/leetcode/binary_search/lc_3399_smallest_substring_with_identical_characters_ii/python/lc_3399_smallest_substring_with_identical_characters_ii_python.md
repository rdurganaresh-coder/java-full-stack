[← Back to Binary Search](../../README.md)

# 🧩 #3399 — Smallest Substring With Identical Characters II (Python)

## 📖 Problem Statement

You are given a binary string `s` of length `n` and an integer `numOps`.

You are allowed to perform the following operation on `s` **at most** `numOps` times:

  * Select any index `i` (where `0 <= i < n`) and **flip** `s[i]`. If `s[i] == '1'`, change `s[i]` to `'0'` and vice versa.



You need to **minimize** the length of the **longest** substring of `s` such that all the characters in the substring are **identical**.

Return the **minimum** length after the operations.

**Example 1:**

**Input:** s = "000001", numOps = 1

**Output:** 2

**Explanation:**

By changing `s[2]` to `'1'`, `s` becomes `"001001"`. The longest substrings with identical characters are `s[0..1]` and `s[3..4]`.

**Example 2:**

**Input:** s = "0000", numOps = 2

**Output:** 1

**Explanation:**

By changing `s[0]` and `s[2]` to `'1'`, `s` becomes `"1010"`.

**Example 3:**

**Input:** s = "0101", numOps = 0

**Output:** 1

**Constraints:**

  * `1 <= n == s.length <= 10^5`
  * `s` consists only of `'0'` and `'1'`.
  * `0 <= numOps <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach1_test.py`](../../../../../../test/python/binary_search/lc_3399_smallest_substring_with_identical_characters_ii/Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach1_test.py) · [`Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach2_test.py`](../../../../../../test/python/binary_search/lc_3399_smallest_substring_with_identical_characters_ii/Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach2_test.py) · [`Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3_test.py`](../../../../../../test/python/binary_search/lc_3399_smallest_substring_with_identical_characters_ii/Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3_test.py)

### 🐍 Python 1: Python3 || 9 lines, binary search   — [`Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach1.py`](./Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach1.py)

#### 📝 Explanation

1. We construct `valid`, a boolean function that accepts an integer representing a *substring length* and returns whether if there are sufficient operations available to accomplish the task for that length.

2. In `valid`, we allow for the case in which the *substring length* is one.
3. We determine the length of each *substring* in `s`.
4. We employ `valid` to execute a binary search and find the answer

[https://leetcode.com/problems/smallest-substring-with-identical-characters-i/submissions/1486647825/](https://leetcode.com/problems/smallest-substring-with-identical-characters-i/submissions/1486647825/)

I could be wrong, but I think that time complexity is **O*(*N*log*N*) and space complexity is *O*(*N*), in which *N* ~ `len(s)`.

_Explanation source: [original post](https://leetcode.com/problems/smallest-substring-with-identical-characters-ii/solutions/6179241/)_

```python
class Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach1:
    def minLength(self, s: str, numOps: int) -> int:

        def valid(len_str: int)-> bool:
            if len_str == 1:
                sm = sum(map(lambda x: sum(x) % 2, enumerate(s)))
                return min(sm, n - sm) <= numOps

            return sum(g//(len_str + 1) for g in grp_len) <= numOps    


        n = len(s)
        s = list(map(int,s))

        grp_len = [len(list(grp)) for _, grp in groupby(s)]
        return bisect_left(range(1, n + 1), True, key = valid) + 1
```

### 🐍 Python 2: [Python] Binary Search — [`Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach2.py`](./Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach2.py)

#### 📝 Explanation

Write the RLE of `S`, eg. if `S = '001110000'` write `A = [2,3,4]`.  We can binary search for the answer.

Lets find the number of flips to make an answer of `L`.  We need `floor(A[i] / (L+1))` flips in order to make every group of this sequence have length `<= L`.  Additionally, when `A[i] > 2` representing some `S[j..k]`, the boundary values `S[j]` and `S[k]` can remain unchanged.  This shows that for `L > 2` this algorithm works.

We can test for `L = 1` separately by trying to match `S` to `01010101..` or `1010101...`, which means if neither of these are the case (`L != 1` and `L <= 2`), the answer must be 2.

_Explanation source: [original post](https://leetcode.com/problems/smallest-substring-with-identical-characters-ii/solutions/6172793/)_

```python
class Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach2:
    def minLength(self, S: str, K: int) -> int:
        N = len(S)
        alt = sum(int(c) ^ (i&1) for i, c in enumerate(S))
        if min(alt, N - alt) <= K:
            return 1

        A = [len(list(g)) for k, g in groupby(S)]
        def possible(length):
            return sum(w // (length + 1) for w in A) <= K
        return bisect_right(range(N + 1), 0, 2, N, key=possible)
```

### 🐍 Python 3: Using Greedy + Heap (no binary search) O(n + k * log(n)) Solution — [`Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3.py`](./Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3.py)

#### 📝 Explanation

**Intuition**

After computing the run length encoding e.g. '0001111011011' -> [3, 4, 1, 2, 1, 2]

We can then just greedily split the largest group into an additional segment. For example if the longest group is of length 10 and has been split into 2 parts already (because it started as a length 20 or 21 group), we can just split it into 3 parts instead. Similarly to the binary search solution, there is an edge case if all the individual runs can be broken up into having longest length of 1, so we check this separately at the begining (for example, '0110' cannot be made to have maximum run length of 1 with only 1 operation because breaking 11 into 10 or 01 still causes an intersection with the previous or next 0).
**Approach**

First, check if we can make the string s equal to 010101... or 101010..., if not, we can place the groups into a heap as a tuple (splitLength, originalLength, numParts)

splitLength - equal to -(originalLength // numParts)
originalLength - equal to the original run length of the grouping
numParts - how many pieces we have split it into, starts at 1

For each operation we pop from the heap (getting the longest segment) we divide it into an additional part. Therefore we put it back in the heap as (-(originalLength // (numParts + 1)), originalLength, numParts + 1)

The answer will be the max of 2 and the top of heap -splitLength, since we checked already that the answer is not 1.

**Complexity**

- Time complexity:
O(n + numOps * log(n))
- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/smallest-substring-with-identical-characters-ii/solutions/6175462/)_

```python
import heapq
class Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3:
    def minLength(self, s: str, numOps: int) -> int:
        one = sum(int(c) != (i % 2) for i, c in enumerate(s))
        if min(one, len(s) - one) <= numOps:
            return 1
        arr = [(n := -len(list(g)), -n, 1) for _, g in groupby(s)]
        heapq.heapify(arr)
        for _ in range(numOps):
            a, b, ops = heapq.heappop(arr)
            heapq.heappush(arr, (-(b // (ops + 1)), b, ops + 1))
        return max(2, -heapq.heappop(arr)[0])
```
