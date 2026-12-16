# Problem: Largest Substring Between Two Equal Characters
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/largest-substring-between-two-equal-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach2:
    def maxLengthBetweenEqualCharacters(self, s: str) -> int:
        first_index = {}
        ans = -1

        for i in range(len(s)):
            if s[i] in first_index:
                ans = max(ans, i - first_index[s[i]] - 1)
            else:
                first_index[s[i]] = i

        return ans
