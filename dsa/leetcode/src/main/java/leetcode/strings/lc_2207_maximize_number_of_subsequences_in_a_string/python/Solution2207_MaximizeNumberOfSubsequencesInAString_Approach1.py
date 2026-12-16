# Problem: Maximize Number of Subsequences in a String
# Approach: python3 | greedy
# Source: https://leetcode.com/problems/maximize-number-of-subsequences-in-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2207_MaximizeNumberOfSubsequencesInAString_Approach1:
    def maximumSubsequenceCount(self, text: str, pattern: str) -> int:
        res=c1=c2=0
        for c in text:
            if c==pattern[1]:
                res+=c1
                c2+=1
            if c==pattern[0]:
                c1+=1
        return max(c1,c2)+res
