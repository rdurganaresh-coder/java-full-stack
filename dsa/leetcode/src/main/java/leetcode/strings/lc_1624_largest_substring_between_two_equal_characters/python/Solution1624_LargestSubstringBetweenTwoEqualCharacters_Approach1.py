# Problem: Largest Substring Between Two Equal Characters
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/largest-substring-between-two-equal-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1:
    def maxLengthBetweenEqualCharacters(self, s: str) -> int:
        ans = -1

        for left in range(len(s)):
            for right in range(left + 1, len(s)):
                if s[left] == s[right]:
                    ans = max(ans, right - left - 1)

        return ans
