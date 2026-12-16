# Problem: Sum of Beauty of All Substrings
# Approach: 🌟 Exploring Substring Beauty — A Clear & Intuitive Solution
# Source: https://leetcode.com/problems/sum-of-beauty-of-all-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1781_SumOfBeautyOfAllSubstrings_Approach2:
    def beautySum(self, s: str) -> int:
        n = len(s)
        total_beauty = 0
        for i in range(n):
            freq = {}
            for j in range(i,n):
                freq[s[j]] = freq.get(s[j], 0) + 1
                maxf = max(freq.values())
                minf = min(freq.values())
                total_beauty += maxf - minf
        return total_beauty
