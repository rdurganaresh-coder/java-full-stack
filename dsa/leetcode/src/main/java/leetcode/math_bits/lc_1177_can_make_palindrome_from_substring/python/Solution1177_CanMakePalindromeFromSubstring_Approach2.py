# Problem: Can Make Palindrome from Substring
# Approach: Python 3 | Prefix Sum + Bit Manipulation + XOR | O(n) | 53 ms - Beats 87.56% | Detailed Explanation
# Source: https://leetcode.com/problems/can-make-palindrome-from-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1177_CanMakePalindromeFromSubstring_Approach2:
    def canMakePaliQueries(self, s: str, queries: List[List[int]]) -> List[bool]:
        bitmask = [0]*len(s)
        runningtotal = [0]*26
        a = ord('a')
        val = 0
        for ii in range(len(s)):
            i = s[ii]
            pos = ord(i) - a
            if runningtotal[pos] == 0:
                runningtotal[pos] = 1
                val += 2**pos
            else:
                runningtotal[pos] = 0
                val -= 2**pos
            bitmask[ii] = val
        return [(bitmask[q[1]] if q[0] == 0 else bitmask[q[1]] ^ bitmask[q[0]-1]).bit_count() - 2*q[2] <= 1 for q in queries]
