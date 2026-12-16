# Problem: Count Number of Bad Pairs
# Approach: 🚀 Beats 100% | 🔥 HashMap + Math Approach 💡| Easiest Solution Ever | Algorithm Explained  
# Source: https://leetcode.com/problems/count-number-of-bad-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2364_CountNumberOfBadPairs_Approach2:
    def countBadPairs(self, nums: List[int]) -> int:
        freq = {}
        good_pairs = 0

        for i, num in enumerate(nums):
            key = num - i
            good_pairs += freq.get(key, 0)
            freq[key] = freq.get(key, 0) + 1

        n = len(nums)
        return (n * (n - 1)) // 2 - good_pairs
