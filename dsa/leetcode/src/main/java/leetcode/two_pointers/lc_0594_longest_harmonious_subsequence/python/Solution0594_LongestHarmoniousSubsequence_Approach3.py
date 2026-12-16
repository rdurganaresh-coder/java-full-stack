# Problem: Longest Harmonious Subsequence
# Approach: 🔥Solution After a long Break 💯 % 🎯 |✨EASY BEGINNERS👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART
# Source: https://leetcode.com/problems/longest-harmonious-subsequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0594_LongestHarmoniousSubsequence_Approach3:
    def findLHS(self, nums):
        from collections import Counter
        freq = Counter(nums)
        ans = 0
        for key in freq:
            if key + 1 in freq:
                ans = max(ans, freq[key] + freq[key + 1])
        return ans
