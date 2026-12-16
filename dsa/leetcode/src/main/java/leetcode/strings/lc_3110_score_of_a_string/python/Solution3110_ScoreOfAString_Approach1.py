# Problem: Score of a String
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/score-of-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3110_ScoreOfAString_Approach1:
    def scoreOfString(self, s: str) -> int:
        score = 0
        # Iterate over all indices from 0 to the second-to-last index
        # Calculate and accumulate the absolute difference of ASCII values
        # between adjacent characters
        for i in range(len(s) - 1):
            score += abs(ord(s[i]) - ord(s[i + 1]))
        return score
