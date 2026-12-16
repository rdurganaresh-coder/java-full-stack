# Problem: Find Maximum Number of Non Intersecting Substrings
# Approach: [Python3/C++/Java/Go] DP + Greedy - Simple Solution
# Source: https://leetcode.com/problems/find-maximum-number-of-non-intersecting-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach3:
    def maxSubstrings(self, word: str) -> int:
        char = collections.defaultdict(list)
        n = len(word)
        dp = [0 for _ in range(n + 1)]
        for i, c in enumerate(word):
            dp[i + 1] = dp[i]
            j = len(char[c]) - 1
            while j >= 0 and j >= len(char[c]) - 4:
                if i - char[c][j] >= 3:
                    dp[i + 1] = max(dp[i + 1], dp[char[c][j]] + 1)
                j -= 1                
            char[c].append(i)
        return dp[-1]
