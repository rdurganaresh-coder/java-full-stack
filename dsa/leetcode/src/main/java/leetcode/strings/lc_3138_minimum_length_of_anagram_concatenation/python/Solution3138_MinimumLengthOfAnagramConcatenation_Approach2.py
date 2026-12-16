# Problem: Minimum Length of Anagram Concatenation
# Approach: Python solution with explanation. Runtime: 92 ms. Beats 98.17%.
# Source: https://leetcode.com/problems/minimum-length-of-anagram-concatenation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter
from math import gcd

class Solution3138_MinimumLengthOfAnagramConcatenation_Approach2:
    def minAnagramLength(self, s: str) -> int:
        n = len(s)
        count = Counter(s)
        d = n // gcd(*count.values())
        for size in range(d, n // 2 + 1, d):
            if n % size != 0:
                continue
            for j in range(size, n, size):
                if sorted(s[:size]) != sorted(s[j:j+size]): break
            else:
                return size
        return n
