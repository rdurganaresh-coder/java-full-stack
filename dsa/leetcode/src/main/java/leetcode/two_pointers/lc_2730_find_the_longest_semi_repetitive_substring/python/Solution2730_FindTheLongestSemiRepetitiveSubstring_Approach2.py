# Problem: Find the Longest Semi-Repetitive Substring
# Approach: Sliding Window Template - Python
# Source: https://leetcode.com/problems/find-the-longest-semi-repetitive-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2730_FindTheLongestSemiRepetitiveSubstring_Approach2:
    def longestSemiRepetitiveSubstring(self, s: str) -> int:
        adjacentsSeen = False
        left = 0
        best = 0
        for right in range(len(s)):
            while adjacentsSeen and right > 0 and s[right] == s[right - 1]:
                left += 1
                if s[left] == s[left - 1]:
                    break

            if not adjacentsSeen: 
                adjacentsSeen = right > 0 and s[right] == s[right - 1]

            best = max(best, right - left + 1)

        return best
