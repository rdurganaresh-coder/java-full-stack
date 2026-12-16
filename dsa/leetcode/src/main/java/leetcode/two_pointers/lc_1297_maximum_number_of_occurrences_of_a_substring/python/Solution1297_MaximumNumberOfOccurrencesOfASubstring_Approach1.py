# Problem: Maximum Number of Occurrences of a Substring
# Approach: Python3 | Pure sliding window🔥
# Source: https://leetcode.com/problems/maximum-number-of-occurrences-of-a-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1297_MaximumNumberOfOccurrencesOfASubstring_Approach1:
    def maxFreq(self, s: str, maxLetters: int, minSize: int, maxSize: int) -> int:
        count = {}
        left = 0
        res = 0
        unique = {}
        for right in range(len(s)):
            unique[s[right]] = unique.get(s[right], 0) + 1

            while len(unique) > maxLetters or right-left+1 > minSize:
                unique[s[left]] -= 1
                if unique[s[left]] == 0:
                    del unique[s[left]]
                left += 1

            curr = s[left:right + 1]
            if right - left + 1 == minSize and len(unique) <= maxLetters:
                count[curr] = count.get(curr, 0) + 1

                res = max(res, count[curr])

        return res
