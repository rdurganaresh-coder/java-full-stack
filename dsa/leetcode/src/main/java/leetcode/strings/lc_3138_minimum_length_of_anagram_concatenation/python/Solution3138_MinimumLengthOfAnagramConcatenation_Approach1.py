# Problem: Minimum Length of Anagram Concatenation
# Approach: ✅ Correct solution explained, no GCD
# Source: https://leetcode.com/problems/minimum-length-of-anagram-concatenation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import math
from collections import Counter


class Solution3138_MinimumLengthOfAnagramConcatenation_Approach1:
    def minAnagramLength(self, s: str) -> int:
        def is_anagrams(size):
            anacounts = Counter(s[:size])
            for start in range(size, len(s), size):
                if Counter(s[start:start + size]) != anacounts:
                    return False
            return True

        for anasize in range(1, len(s) // 2 + 1):
            if len(s) % anasize != 0:
                continue

            if is_anagrams(anasize):
                return anasize

        return len(s)
