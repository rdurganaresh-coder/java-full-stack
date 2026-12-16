# Problem: Find the Longest Balanced Substring of a Binary String
# Approach: ✅ Simple One Pass
# Source: https://leetcode.com/problems/find-the-longest-balanced-substring-of-a-binary-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2609_FindTheLongestBalancedSubstringOfABinaryString_Approach2:
    def findTheLongestBalancedSubstring(self, s: str) -> int:
        result = zeros = ones = 0
        for char in s:
            if char == "0":
                # We not interested in 1s before 0s therefore reset
                if ones > 0:
                    zeros = ones = 0
                zeros += 1
            else:
                ones += 1
            result = max(result, min(zeros, ones) * 2)

        return result
