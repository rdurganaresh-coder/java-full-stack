# Problem: Find Longest Awesome Substring
# Approach: Prefix Parity Bitmask (Palindrome-Rearrangement Check)  
# Source: https://leetcode.com/problems/find-longest-awesome-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1542_FindLongestAwesomeSubstring_Approach3:
    def longestAwesome(self, s: str) -> int:
        first = {0: -1}   # mask -> earliest index
        mask = 0
        ans = 0

        for i, ch in enumerate(s):
            d = ord(ch) - ord('0')
            mask ^= (1 << d)

            # Case 1: all even counts
            if mask in first:
                ans = max(ans, i - first[mask])
            else:
                first[mask] = i

            # Case 2: exactly one odd count
            for b in range(10):
                m2 = mask ^ (1 << b)
                if m2 in first:
                    ans = max(ans, i - first[m2])

        return ans
