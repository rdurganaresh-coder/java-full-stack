# Problem: Count Pairs That Form a Complete Day I
# Approach: 😼 O(n) Complement Counting; Beginner Friendly; Beats 💯%; Brute Force, Combinatorics, Hashing
# Source: https://leetcode.com/problems/count-pairs-that-form-a-complete-day-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3184_CountPairsThatFormACompleteDayI_Approach2:
    def countCompleteDayPairs(self, hours):
        # Intuition: check every pair directly for divisibility by 24
        n = len(hours)
        result = 0
        for i in range(n):
            for j in range(i + 1, n):
                if (hours[i] + hours[j]) % 24 == 0:
                    result += 1
        return result
