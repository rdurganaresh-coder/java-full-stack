# Problem: Count Anagrams
# Approach: Best Solution for Arrays, DP, String 🚀 in C++, Python and Java || 100% working
# Source: https://leetcode.com/problems/count-anagrams/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


Code
class Solution2514_CountAnagrams(object):
    def countAnagrams(self, s):
        MOD = 10**9 + 7

        def mod_inv(x, mod=MOD):
            return pow(x, mod - 2, mod)

        arr = s.split()
        max_len = max(len(word) for word in arr)
        fact = [1] * (max_len + 1)
        for i in range(2, max_len + 1):
            fact[i] = fact[i - 1] * i % MOD

        ans = 1
        for word in arr:
            count = fact[len(word)]
            freq = {}
            for char in word:
                freq[char] = freq.get(char, 0) + 1
            for v in freq.values():
                count = count * mod_inv(fact[v]) % MOD
            ans = ans * count % MOD

        return ans
