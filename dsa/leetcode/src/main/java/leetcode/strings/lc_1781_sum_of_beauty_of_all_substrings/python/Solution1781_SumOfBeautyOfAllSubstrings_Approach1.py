# Problem: Sum of Beauty of All Substrings
# Approach: 🟢[Beats 80% 🔥]🔴| Beginner-Friendly Explanation 🚀 | Python Only 🐍
# Source: https://leetcode.com/problems/sum-of-beauty-of-all-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter
class Solution1781_SumOfBeautyOfAllSubstrings_Approach1:
    def beautySum(self, s: str) -> int:
        total_beauty = 0
        for i in range(len(s)):
            freq = Counter()
            for j in range(i, len(s)):
                freq[s[j]] += 1
                total_beauty += max(freq.values()) - min(freq.values())
        return total_beauty
