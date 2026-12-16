[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1830 — Minimum Number of Operations to Make String Sorted (Python)

## 📖 Problem Statement

You are given a string `s` (**0-indexed**)​​​​​​. You are asked to perform the following operation on `s`​​​​​​ until you get a sorted string:

  1. Find **the largest index** `i` such that `1 <= i < s.length` and `s[i] < s[i - 1]`.
  2. Find **the largest index** `j` such that `i <= j < s.length` and `s[k] < s[i - 1]` for all the possible values of `k` in the range `[i, j]` inclusive.
  3. Swap the two characters at indices `i - 1`​​​​ and `j`​​​​​.
  4. Reverse the suffix starting at index `i`​​​​​​.



Return _the number of operations needed to make the string sorted._ Since the answer can be too large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** s = "cba"
    **Output:** 5
    **Explanation:** The simulation goes as follows:
    Operation 1: i=2, j=2. Swap s[1] and s[2] to get s="cab", then reverse the suffix starting at 2. Now, s="cab".
    Operation 2: i=1, j=2. Swap s[0] and s[2] to get s="bac", then reverse the suffix starting at 1. Now, s="bca".
    Operation 3: i=2, j=2. Swap s[1] and s[2] to get s="bac", then reverse the suffix starting at 2. Now, s="bac".
    Operation 4: i=1, j=1. Swap s[0] and s[1] to get s="abc", then reverse the suffix starting at 1. Now, s="acb".
    Operation 5: i=2, j=2. Swap s[1] and s[2] to get s="abc", then reverse the suffix starting at 2. Now, s="abc".
    

**Example 2:**
    
    
    **Input:** s = "aabaa"
    **Output:** 2
    **Explanation:** The simulation goes as follows:
    Operation 1: i=3, j=4. Swap s[2] and s[4] to get s="aaaab", then reverse the substring starting at 3. Now, s="aaaba".
    Operation 2: i=4, j=4. Swap s[3] and s[4] to get s="aaaab", then reverse the substring starting at 4. Now, s="aaaab".
    

**Constraints:**

  * `1 <= s.length <= 3000`
  * `s`​​​​​​ consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1830_MinimumNumberOfOperationsToMakeStringSorted_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1830_minimum_number_of_operations_to_make_string_sorted/Solution1830_MinimumNumberOfOperationsToMakeStringSorted_Approach1_test.py) · [`Solution1830_MinimumNumberOfOperationsToMakeStringSorted_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1830_minimum_number_of_operations_to_make_string_sorted/Solution1830_MinimumNumberOfOperationsToMakeStringSorted_Approach2_test.py)

### 🐍 Python 1: segment tree — [`Solution1830_MinimumNumberOfOperationsToMakeStringSorted_Approach1.py`](./Solution1830_MinimumNumberOfOperationsToMakeStringSorted_Approach1.py)

```python
class Solution1830_MinimumNumberOfOperationsToMakeStringSorted_Approach1:
    def makeStringSorted(self, s: str) -> int:
        # prev permutation
        # find the first suffix that is not mono-increasing, so there is some smaller digit to its right
        # find the largest number that is smaller than it s[i], and on the right
        # swap those 2
        # reverse the suffix which makes it mono-decreasing

        MOD = 10**9 + 7
        fact = [1]
        for i in range(1, len(s) + 2):
            fact.append((i * fact[-1]) % MOD)

        n = len(s)
        invFact = [1] * (n + 1)
        invFact[n] = pow(fact[n], MOD - 2, MOD)
        for i in range(n, 0, -1):
            invFact[i - 1] = invFact[i] * i % MOD

        inv = [0] * (n + 1)
        inv[1] = 1
        for i in range(2, n + 1):
            inv[i] = (MOD - (MOD // i) * inv[MOD % i] % MOD) % MOD

        # seg tree over the value range 0...25, how many times do values in a range tl...tr occur? stores counts (order stat. fenwick tree)
        arr = [ord(x) - ord('a') for x in s]
        frq = Counter(arr) # how many times does each raw value occur
        uniq = 26
        tree = [0] * (4 * uniq)

        def agg(a, b):
            return a + b

        def pull(nodeI):
            tree[nodeI] = agg(tree[2*nodeI],tree[2*nodeI+1])

        def build(nodeI, tl, tr):
            if tl == tr:
                tree[nodeI] = frq[tl]
                return
            tm = (tl + tr) // 2
            build(2 * nodeI, tl, tm)
            build(2 * nodeI + 1, tm + 1, tr)
            pull(nodeI)
        build(1, 0, 25)





        def sumQuery(ql, qr):
            if ql > qr:
                return 0
            return _sumQuery(1, 0, 25, ql, qr)

        def _sumQuery(nodeI, tl, tr, ql, qr):
            # no overlap
            if tr < ql or qr < tl:
                return 0
            # fully inside
            if ql <= tl and qr >= tr:
                return tree[nodeI]

            tm = (tl + tr) // 2
            left = _sumQuery(2*nodeI, tl, tm, ql, qr)
            right = _sumQuery(2*nodeI+1, tm + 1, tr, ql, qr)
            return agg(left, right)

        def removeOcc(letter):
            v = ord(letter) - ord('a')
            _pointRemove(1, 0, 25, v)

        def _pointRemove(nodeI, tl, tr, qval):
            if tl == tr:
                tree[nodeI] -= 1
                return
            tm = (tl + tr) // 2
            if qval <= tm:
                _pointRemove(2*nodeI,tl,tm,qval)
            else:
                _pointRemove(2*nodeI+1,tm+1,tr,qval)
            pull(nodeI)

        denom = 1 # denominator of everything like a! * b! * c!
        for k, v in frq.items():
            denom *= invFact[v]
            denom %= MOD


        res = 0
        for i, v in enumerate(s):
            terms = n - i # remaining including this letter
            uniqueArrangements = (fact[terms] * denom) % MOD
            cntBelow = sumQuery(0, ord(v) - ord('a') - 1)
            finalWays = (uniqueArrangements * cntBelow * inv[terms]) % MOD
            res += finalWays
            res %= MOD
            denom = denom * frq[ord(v) - ord('a')] % MOD # 1/k! -> 1/(k-1)!
            frq[ord(v) - ord('a')] -= 1
            removeOcc(v)

        return res
```

### 🐍 Python 2: 1830. Minimum Number of Operations to Make String Sorted — [`Solution1830_MinimumNumberOfOperationsToMakeStringSorted_Approach2.py`](./Solution1830_MinimumNumberOfOperationsToMakeStringSorted_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-make-string-sorted/solutions/6282994/)_

```python
from functools import lru_cache

class Solution1830_MinimumNumberOfOperationsToMakeStringSorted_Approach2:
    @lru_cache(None)
    def compute_factorial(self, num):
        if num <= 1:
            return 1
        return (num * self.compute_factorial(num - 1)) % (10**9 + 7)

    def makeStringSorted(self, s: str) -> int:
        mod_value = 10**9 + 7
        length = len(s)
        total_ops = 0
        char_count = [0] * 26

        for idx in range(length - 1, -1, -1):
            char_pos = ord(s[idx]) - ord('a')
            char_count[char_pos] += 1
            prefix_sum = sum(char_count[:char_pos]) * self.compute_factorial(length - idx - 1)

            for count in char_count:
                prefix_sum = (prefix_sum * pow(self.compute_factorial(count), mod_value - 2, mod_value)) % mod_value

            total_ops = (total_ops + prefix_sum) % mod_value

        return total_ops
```
